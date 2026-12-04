package com.runessmp.models;

import java.util.UUID;

public class PlayerData {
    private final UUID uuid;
    private RuneType slot1;
    private RuneType slot2;

    public PlayerData(UUID uuid) {
        this.uuid = uuid;
    }

    public UUID getUuid() { return uuid; }
    public RuneType getSlot1() { return slot1; }
    public void setSlot1(RuneType slot1) { this.slot1 = slot1; }
    public RuneType getSlot2() { return slot2; }
    public void setSlot2(RuneType slot2) { this.slot2 = slot2; }
}
