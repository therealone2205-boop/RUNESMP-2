package com.runessmp.abilities;

import com.runessmp.RunesSMP;
import com.runessmp.models.MythicGearType;
import org.bukkit.Sound;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class AbilityManager {
    private final RunesSMP plugin;
    private final Map<UUID, Long> cooldowns = new HashMap<>();

    public AbilityManager(RunesSMP plugin) {
        this.plugin = plugin;
    }

    public boolean checkCooldown(Player player, String abilityKey, int defaultSeconds) {
        UUID uuid = player.getUniqueId();
        long now = System.currentTimeMillis();
        
        boolean fullSet = hasSovereignArmor(player);
        int cooldownSecs = fullSet ? defaultSeconds / 2 : defaultSeconds;

        String key = uuid.toString() + "_" + abilityKey;
        if (cooldowns.containsKey(key)) {
            long expiresAt = cooldowns.get(key);
            if (now < expiresAt) {
                long secondsLeft = (expiresAt - now) / 1000;
                player.sendMessage(plugin.getItemManager().parse("<red>Ability on cooldown! Wait <b>" + secondsLeft + "s</b>.</red>"));
                return false;
            }
        }

        cooldowns.put(key, now + (cooldownSecs * 1000L));
        return true;
    }

    private boolean hasSovereignArmor(Player player) {
        var im = plugin.getItemManager();
        ItemStack helm = player.getInventory().getHelmet();
        ItemStack chest = player.getInventory().getChestplate();
        ItemStack legs = player.getInventory().getLeggings();
        ItemStack boots = player.getInventory().getBoots();

        return im.getMythicGearType(helm) == MythicGearType.SOVEREIGN_HELMET &&
               im.getMythicGearType(chest) == MythicGearType.SOVEREIGN_CHESTPLATE &&
               im.getMythicGearType(legs) == MythicGearType.SOVEREIGN_LEGGINGS &&
               im.getMythicGearType(boots) == MythicGearType.SOVEREIGN_BOOTS;
    }

    public void handleRuneSlayerAbility(Player player) {
        if (!checkCooldown(player, "rune_slayer", 10)) return;
        player.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 120, 2, true, true));
        player.playSound(player.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 1.0f, 1.5f);
        player.sendMessage(plugin.getItemManager().parse("<gold><b>The Rune Slayer:</b> Speed III activated!</gold>"));
    }

    public void handleRuneBusterAbility(Player player, ItemStack item) {
        int kills = plugin.getItemManager().getBusterKills(item);
        if (kills < 2) {
            player.sendMessage(plugin.getItemManager().parse("<red>The Rune Buster requires at least 2 kills to use its active ability! (Current: " + kills + "/5)</red>"));
            return;
        }

        if (!checkCooldown(player, "rune_buster", 15)) return;

        player.playSound(player.getLocation(), Sound.ENTITY_WARDEN_HEARTBEAT, 1.0f, 0.8f);
        player.sendMessage(plugin.getItemManager().parse("<yellow><b>The Rune Buster:</b> Disabling nearby enemy runes!</yellow>"));

        for (org.bukkit.entity.Entity entity : player.getNearbyEntities(6.0, 6.0, 6.0)) {
            if (entity instanceof Player target && !target.equals(player)) {
                target.addPotionEffect(new PotionEffect(PotionEffectType.SLOWNESS, 100, 1, true, true));
                target.sendMessage(plugin.getItemManager().parse("<red>Your runes have been temporarily disrupted by The Rune Buster!</red>"));
            }
        }
    }

    public void handleRuneWasterAbility(Player player) {
        if (!checkCooldown(player, "rune_waster", 12)) return;

        player.playSound(player.getLocation(), Sound.ENTITY_ZOMBIE_ATTACK_WOODEN_DOOR, 1.0f, 0.5f);
        player.sendMessage(plugin.getItemManager().parse("<dark_red><b>The Rune Waster:</b> AOE Shield Stun Swung!</dark_red>"));

        for (org.bukkit.entity.Entity entity : player.getNearbyEntities(4.0, 2.0, 4.0)) {
            if (entity instanceof LivingEntity target && !target.equals(player)) {
                target.damage(8.0, player);
                if (target instanceof Player targetPlayer && targetPlayer.isBlocking()) {
                    targetPlayer.getActiveItem().setAmount(0);
                    targetPlayer.playSound(targetPlayer.getLocation(), Sound.ITEM_SHIELD_BREAK, 1.0f, 1.0f);
                    targetPlayer.sendMessage(plugin.getItemManager().parse("<red>Your shield was shattered by The Rune Waster!</red>"));
                }
            }
        }
    }
}
