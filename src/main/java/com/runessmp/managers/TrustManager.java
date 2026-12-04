package com.runessmp.managers;

import com.runessmp.RunesSMP;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

public class TrustManager {
    private final RunesSMP plugin;
    private final Map<UUID, Set<UUID>> trustedPlayers = new HashMap<>();

    public TrustManager(RunesSMP plugin) {
        this.plugin = plugin;
    }

    public boolean isTrusted(UUID owner, UUID target) {
        Set<UUID> trusted = trustedPlayers.get(owner);
        return trusted != null && trusted.contains(target);
    }

    public void trust(UUID owner, UUID target) {
        trustedPlayers.computeIfAbsent(owner, k -> new HashSet<>()).add(target);
    }
}
