package com.runessmp.managers;

import com.runessmp.RunesSMP;
import com.runessmp.models.MythicGearType;
import com.runessmp.models.RuneType;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

public class ItemManager {
    private final RunesSMP plugin;
    private final MiniMessage miniMessage = MiniMessage.miniMessage();
    private final NamespacedKey runeKey;
    private final NamespacedKey gearKey;
    private final NamespacedKey busterKillsKey;

    public ItemManager(RunesSMP plugin) {
        this.plugin = plugin;
        this.runeKey = new NamespacedKey(plugin, "rune_type");
        this.gearKey = new NamespacedKey(plugin, "gear_type");
        this.busterKillsKey = new NamespacedKey(plugin, "buster_kills");
    }

    public Component parse(String text) {
        return miniMessage.deserialize(text);
    }

    public ItemStack createRuneItem(RuneType rune) {
        Material mat = switch (rune) {
            case VITALITY -> Material.GLOW_BERRIES;
            case INFERNO -> Material.MAGMA_CREAM;
            case SWIFTNESS -> Material.SUGAR;
            case THUNDER -> Material.LIGHTNING_ROD;
            case VOID_MYTHIC -> Material.NETHER_STAR;
            default -> Material.ECHO_SHARD;
        };

        ItemStack item = new ItemStack(mat);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.displayName(parse(rune.getDisplayName()));
            meta.lore(rune.getLore().stream().map(this::parse).toList());
            meta.getPersistentDataContainer().set(runeKey, PersistentDataType.STRING, rune.name());
            item.setItemMeta(meta);
        }
        return item;
    }

    public ItemStack createMythicGear(MythicGearType gear) {
        ItemStack item = new ItemStack(gear.getMaterial());
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.displayName(parse(gear.getDisplayName()));
            meta.lore(gear.getLore().stream().map(this::parse).toList());
            meta.getPersistentDataContainer().set(gearKey, PersistentDataType.STRING, gear.name());

            if (gear.isUnbreakable()) {
                meta.setUnbreakable(true);
            }

            if (gear == MythicGearType.RUNE_SLAYER) {
                meta.addEnchant(Enchantment.SHARPNESS, 6, true);
            } else if (gear == MythicGearType.RUNE_SPLITTER) {
                meta.addEnchant(Enchantment.SHARPNESS, 6, true);
                Enchantment lunge = Registry.ENCHANTMENT.get(NamespacedKey.minecraft("lunge"));
                if (lunge != null) {
                    meta.addEnchant(lunge, 3, true);
                }
            } else if (gear == MythicGearType.RUNE_BUSTER) {
                meta.getPersistentDataContainer().set(busterKillsKey, PersistentDataType.INTEGER, 0);
            }

            item.setItemMeta(meta);
        }
        return item;
    }

    public int getBusterKills(ItemStack item) {
        if (item == null || !item.hasItemMeta()) return 0;
        return item.getItemMeta().getPersistentDataContainer().getOrDefault(busterKillsKey, PersistentDataType.INTEGER, 0);
    }

    public void setBusterKills(ItemStack item, int kills) {
        if (item == null || !item.hasItemMeta()) return;
        ItemMeta meta = item.getItemMeta();
        meta.getPersistentDataContainer().set(busterKillsKey, PersistentDataType.INTEGER, kills);
        item.setItemMeta(meta);
    }

    public RuneType getRuneType(ItemStack item) {
        if (item == null || !item.hasItemMeta()) return null;
        String val = item.getItemMeta().getPersistentDataContainer().get(runeKey, PersistentDataType.STRING);
        return val != null ? RuneType.fromString(val) : null;
    }

    public MythicGearType getMythicGearType(ItemStack item) {
        if (item == null || !item.hasItemMeta()) return null;
        String val = item.getItemMeta().getPersistentDataContainer().get(gearKey, PersistentDataType.STRING);
        return val != null ? MythicGearType.fromString(val) : null;
    }
}
