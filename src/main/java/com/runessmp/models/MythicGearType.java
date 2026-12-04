package com.runessmp.models;

import org.bukkit.Material;
import java.util.List;

public enum MythicGearType {
    RUNE_SLAYER(
        Material.NETHERITE_SWORD,
        "<gold><b>The Rune Slayer</b></gold>",
        List.of("<gray>Auto-enchanted with Sharpness VI.</gray>", "<yellow>Right-Click Ability:</yellow> <gray>Grants Speed III for 6s.</gray>"),
        "gold",
        false
    ),
    RUNE_BUSTER(
        Material.MACE,
        "<yellow><b>The Rune Buster</b></yellow>",
        List.of("<gray>Grows stronger with kills (0/5 Kills).</gray>", "<yellow>Right-Click Ability (2+ Kills):</yellow> <gray>Disables nearby enemy runes for 5s.</gray>"),
        "yellow",
        false
    ),
    RUNE_WASTER(
        Material.NETHERITE_AXE,
        "<dark_red><b>The Rune Waster</b></dark_red>",
        List.of("<yellow>Right-Click Ability:</yellow> <gray>Wide AOE swing that damages and stuns enemy shields.</gray>"),
        "dark_red",
        false
    ),
    RUNE_SPLITTER(
        Material.TRIDENT,
        "<aqua><b>The Rune Splitter</b></aqua>",
        List.of("<gray>Permanently forged with Lunge III and Sharpness VI.</gray>"),
        "aqua",
        false
    ),
    RUNES_PROTECTOR(
        Material.SHIELD,
        "<blue><b>The Runes Protector</b></blue>",
        List.of("<gray>Unbreakable shield.</gray>", "<gray>Grants permanent Resistance while held in hand.</gray>"),
        "blue",
        true
    ),
    SOVEREIGN_HELMET(
        Material.NETHERITE_HELMET,
        "<light_purple><b>Sovereign Helmet</b></light_purple>",
        List.of("<gray>Unbreakable Netherite armor piece.</gray>", "<light_purple>Full Set Bonus:</light_purple> <gray>Reduces all cooldowns by 50%.</gray>"),
        "light_purple",
        true
    ),
    SOVEREIGN_CHESTPLATE(
        Material.NETHERITE_CHESTPLATE,
        "<light_purple><b>Sovereign Chestplate</b></light_purple>",
        List.of("<gray>Unbreakable Netherite armor piece.</gray>", "<light_purple>Full Set Bonus:</light_purple> <gray>Reduces all cooldowns by 50%.</gray>"),
        "light_purple",
        true
    ),
    SOVEREIGN_LEGGINGS(
        Material.NETHERITE_LEGGINGS,
        "<light_purple><b>Sovereign Leggings</b></light_purple>",
        List.of("<gray>Unbreakable Netherite armor piece.</gray>", "<light_purple>Full Set Bonus:</light_purple> <gray>Reduces all cooldowns by 50%.</gray>"),
        "light_purple",
        true
    ),
    SOVEREIGN_BOOTS(
        Material.NETHERITE_BOOTS,
        "<light_purple><b>Sovereign Boots</b></light_purple>",
        List.of("<gray>Unbreakable Netherite armor piece.</gray>", "<light_purple>Full Set Bonus:</light_purple> <gray>Reduces all cooldowns by 50%.</gray>"),
        "light_purple",
        true
    );

    private final Material material;
    private final String displayName;
    private final List<String> lore;
    private final String gradient;
    private final boolean unbreakable;

    MythicGearType(Material material, String displayName, List<String> lore, String gradient, boolean unbreakable) {
        this.material = material;
        this.displayName = displayName;
        this.lore = lore;
        this.gradient = gradient;
        this.unbreakable = unbreakable;
    }

    public Material getMaterial() { return material; }
    public String getDisplayName() { return displayName; }
    public List<String> getLore() { return lore; }
    public String getGradient() { return gradient; }
    public boolean isUnbreakable() { return unbreakable; }

    public static MythicGearType fromString(String name) {
        try {
            return valueOf(name.toUpperCase());
        } catch (Exception e) {
            return null;
        }
    }
}
