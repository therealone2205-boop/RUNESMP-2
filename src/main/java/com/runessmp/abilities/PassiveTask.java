package com.runessmp.abilities;

import com.runessmp.RunesSMP;
import com.runessmp.models.MythicGearType;
import com.runessmp.models.RuneType;
import org.bukkit.Bukkit;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scheduler.BukkitRunnable;

public class PassiveTask extends BukkitRunnable {
    private final RunesSMP plugin;

    public PassiveTask(RunesSMP plugin) {
        this.plugin = plugin;
    }

    @Override
    public void run() {
        for (Player player : Bukkit.getOnlinePlayers()) {
            var data = plugin.getPlayerDataManager().getData(player);
            if (data == null) continue;

            RuneType s1 = data.getSlot1();
            RuneType s2 = data.getSlot2();

            if (s1 == RuneType.SWIFTNESS || s2 == RuneType.SWIFTNESS) {
                player.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 60, 0, true, false, false));
            }

            if (s1 == RuneType.INFERNO || s2 == RuneType.INFERNO) {
                player.addPotionEffect(new PotionEffect(PotionEffectType.FIRE_RESISTANCE, 60, 0, true, false, false));
            }

            if ((s1 == RuneType.TIDES || s2 == RuneType.TIDES) && player.isInWater()) {
                player.addPotionEffect(new PotionEffect(PotionEffectType.WATER_BREATHING, 60, 0, true, false, false));
                player.addPotionEffect(new PotionEffect(PotionEffectType.DOLPHINS_GRACE, 60, 0, true, false, false));
            }

            if (s1 == RuneType.SHADOWS || s2 == RuneType.SHADOWS) {
                player.addPotionEffect(new PotionEffect(PotionEffectType.NIGHT_VISION, 220, 0, true, false, false));
            }

            AttributeInstance maxHealthAttr = player.getAttribute(Attribute.MAX_HEALTH);
            if (maxHealthAttr != null) {
                boolean hasVitality = (s1 == RuneType.VITALITY || s2 == RuneType.VITALITY || s1 == RuneType.VOID_MYTHIC || s2 == RuneType.VOID_MYTHIC);
                double targetMax = hasVitality ? 24.0 : 20.0;
                if (maxHealthAttr.getBaseValue() != targetMax) {
                    maxHealthAttr.setBaseValue(targetMax);
                }
            }

            var im = plugin.getItemManager();
            if (im.getMythicGearType(player.getInventory().getItemInMainHand()) == MythicGearType.RUNES_PROTECTOR ||
                im.getMythicGearType(player.getInventory().getItemInOffHand()) == MythicGearType.RUNES_PROTECTOR) {
                player.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, 60, 0, true, false, false));
            }

            if ((s1 == RuneType.WARDEN || s2 == RuneType.WARDEN) && (plugin.getServer().getCurrentTick() % 200 == 0)) {
                for (Player nearby : player.getWorld().getPlayers()) {
                    if (!nearby.equals(player) && nearby.getLocation().distanceSquared(player.getLocation()) <= 100) {
                        if (!plugin.getTrustManager().isTrusted(player.getUniqueId(), nearby.getUniqueId())) {
                            nearby.addPotionEffect(new PotionEffect(PotionEffectType.GLOWING, 60, 0, false, false));
                        }
                    }
                }
            }
        }
    }
}
