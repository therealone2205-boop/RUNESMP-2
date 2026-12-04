package com.runessmp.managers;

import com.runessmp.RunesSMP;
import com.runessmp.models.PlayerData;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class PlayerDataManager {
    private final RunesSMP plugin;
    private final Map<UUID, PlayerData> dataMap = new HashMap<>();

    public PlayerDataManager(RunesSMP plugin) {
        this.plugin = plugin;
    }

    public PlayerData getData(Player player) {
        return dataMap.computeIfAbsent(player.getUniqueId(), PlayerData::new);
    }
}
