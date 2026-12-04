package com.runessmp.listeners;

import com.runessmp.RunesSMP;
import com.runessmp.models.MythicGearType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;

public class AbilityListener implements Listener {
    private final RunesSMP plugin;

    public AbilityListener(RunesSMP plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onInteract(PlayerInteractEvent event) {
        Action action = event.getAction();
        if (action != Action.RIGHT_CLICK_AIR && action != Action.RIGHT_CLICK_BLOCK) return;

        Player player = event.getPlayer();
        ItemStack item = event.getItem();
        if (item == null) return;

        MythicGearType gearType = plugin.getItemManager().getMythicGearType(item);
        if (gearType == null) return;

        if (gearType == MythicGearType.RUNE_SLAYER) {
            event.setCancelled(true);
            plugin.getAbilityManager().handleRuneSlayerAbility(player);
        } else if (gearType == MythicGearType.RUNE_BUSTER) {
            event.setCancelled(true);
            plugin.getAbilityManager().handleRuneBusterAbility(player, item);
        } else if (gearType == MythicGearType.RUNE_WASTER) {
            event.setCancelled(true);
            plugin.getAbilityManager().handleRuneWasterAbility(player);
        }
    }

    @EventHandler
    public void onEntityDeath(EntityDeathEvent event) {
        if (event.getEntity().getKiller() instanceof Player killer) {
            ItemStack weapon = killer.getInventory().getItemInMainHand();
            if (plugin.getItemManager().getMythicGearType(weapon) == MythicGearType.RUNE_BUSTER) {
                int kills = plugin.getItemManager().getBusterKills(weapon);
                if (kills < 5) {
                    kills++;
                    plugin.getItemManager().setBusterKills(weapon, kills);
                    killer.sendMessage(plugin.getItemManager().parse("<yellow><b>The Rune Buster</b> absorbed power! Kills: " + kills + "/5</yellow>"));
                }
            }
        }
    }
}
