package com.runessmp.gui;

import com.runessmp.RunesSMP;
import com.runessmp.models.RuneType;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

public class RuneMenu implements Listener {
    private final RunesSMP plugin;

    public RuneMenu(RunesSMP plugin) {
        this.plugin = plugin;
    }

    public void openMenu(Player player) {
        Inventory inv = Bukkit.createInventory(null, 27, plugin.getItemManager().parse("<dark_gray><b>Equip Runes</b></dark_gray>"));
        
        int slot = 0;
        for (RuneType rune : RuneType.values()) {
            if (slot < 27) {
                inv.setItem(slot, plugin.getItemManager().createRuneItem(rune));
                slot++;
            }
        }

        player.openInventory(inv);
    }

    @EventHandler
    public void onMenuClick(InventoryClickEvent event) {
        if (!(event.getWhoClicked() instanceof Player player)) return;
        if (event.getView().title().equals(plugin.getItemManager().parse("<dark_gray><b>Equip Runes</b></dark_gray>"))) {
            event.setCancelled(true);
            ItemStack clicked = event.getCurrentItem();
            if (clicked == null) return;

            RuneType rune = plugin.getItemManager().getRuneType(clicked);
            if (rune != null) {
                var data = plugin.getPlayerDataManager().getData(player);
                if (event.isLeftClick()) {
                    data.setSlot1(rune);
                    player.sendMessage(plugin.getItemManager().parse("<green>Equipped <b>" + rune.name() + "</b> to Slot 1 (Press F)</green>"));
                } else if (event.isRightClick()) {
                    data.setSlot2(rune);
                    player.sendMessage(plugin.getItemManager().parse("<green>Equipped <b>" + rune.name() + "</b> to Slot 2 (Shift + F)</green>"));
                }
                player.closeInventory();
            }
        }
    }
}
