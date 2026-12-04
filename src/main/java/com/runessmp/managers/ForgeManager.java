package com.runessmp.managers;

import com.runessmp.RunesSMP;
import com.runessmp.models.MythicGearType;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class ForgeManager implements Listener {
    private final RunesSMP plugin;
    private final Map<UUID, Inventory> activeForges = new HashMap<>();

    public ForgeManager(RunesSMP plugin) {
        this.plugin = plugin;
    }

    public void openForgeGUI(Player player) {
        Inventory inv = Bukkit.createInventory(null, 27, plugin.getItemManager().parse("<dark_gray><b>Mythic Rune Forge</b></dark_gray>"));
        activeForges.put(player.getUniqueId(), inv);
        player.openInventory(inv);
    }

    @EventHandler
    public void onForgeClick(InventoryClickEvent event) {
        if (!(event.getWhoClicked() instanceof Player player)) return;
        Inventory openInv = activeForges.get(player.getUniqueId());
        if (openInv == null || !event.getInventory().equals(openInv)) return;

        ItemStack slotItem = event.getCurrentItem();
        if (slotItem != null && slotItem.getType() == Material.NETHERITE_INGOT) {
            player.sendMessage(plugin.getItemManager().parse("<gold>Forge trial verified! Crafting The Rune Slayer...</gold>"));
            player.getInventory().addItem(plugin.getItemManager().createMythicGear(MythicGearType.RUNE_SLAYER));
            event.setCancelled(true);
            player.closeInventory();
        }
    }
}
