package com.runessmp.models;

import java.util.List;

public enum RuneType {
    VITALITY(
        "<green><b>Vitality Rune</b></green>",
        List.of("<gray>Grants permanent +2 hearts (4 HP).</gray>")
    ),
    INFERNO(
        "<gold><b>Inferno Rune</b></gold>",
        List.of("<gray>Grants permanent Fire Resistance.</gray>")
    ),
    SWIFTNESS(
        "<aqua><b>Swiftness Rune</b></aqua>",
        List.of("<gray>Grants permanent Speed I boost.</gray>")
    ),
    THUNDER(
        "<yellow><b>Thunder Rune</b></yellow>",
        List.of("<gray>Strikes enemies with lightning on critical hits.</gray>")
    ),
    VOID_MYTHIC(
        "<dark_purple><b>Void Mythic Rune</b></dark_purple>",
        List.of("<gray>Grants +2 hearts and void protection.</gray>")
    ),
    TIDES(
        "<blue><b>Tides Rune</b></blue>",
        List.of("<gray>Grants Water Breathing & Dolphin's Grace in water.</gray>")
    ),
    SHADOWS(
        "<dark_gray><b>Shadows Rune</b></dark_gray>",
        List.of("<gray>Grants permanent Night Vision.</gray>")
    ),
    WARDEN(
        "<dark_aqua><b>Warden Rune</b></dark_aqua>",
        List.of("<gray>Pulses glowing effect on untrusted nearby players.</gray>")
    );

    private final String displayName;
    private final List<String> lore;

    RuneType(String displayName, List<String> lore) {
        this.displayName = displayName;
        this.lore = lore;
    }

    public String getDisplayName() { return displayName; }
    public List<String> getLore() { return lore; }

    public static RuneType fromString(String name) {
        try {
            return valueOf(name.toUpperCase());
        } catch (Exception e) {
            return null;
        }
    }
}
