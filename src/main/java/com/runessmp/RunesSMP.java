package com.runessmp;

import com.runessmp.abilities.AbilityManager;
import com.runessmp.abilities.PassiveTask;
import com.runessmp.commands.RuneCommand;
import com.runessmp.gui.RuneMenu;
import com.runessmp.listeners.AbilityListener;
import com.runessmp.managers.*;
import org.bukkit.plugin.java.JavaPlugin;

public final class RunesSMP extends JavaPlugin {
    
    private ItemManager itemManager;
    private ForgeManager forgeManager;
    private TrustManager trustManager;
    private AbilityManager abilityManager;
    private PlayerDataManager playerDataManager;
    private RuneMenu runeMenu;

    @Override
    public void onEnable() {
        this.itemManager = new ItemManager(this);
        this.forgeManager = new ForgeManager(this);
        this.trustManager = new TrustManager(this);
        this.abilityManager = new AbilityManager(this);
        this.playerDataManager = new PlayerDataManager(this);
        this.runeMenu = new RuneMenu(this);

        getServer().getPluginManager().registerEvents(new AbilityListener(this), this);
        getServer().getPluginManager().registerEvents(this.forgeManager, this);
        getServer().getPluginManager().registerEvents(this.runeMenu, this);

        if (getCommand("runessmp") != null) {
            RuneCommand runeCmd = new RuneCommand(this, runeMenu);
            getCommand("runessmp").setExecutor(runeCmd);
            getCommand("runessmp").setTabCompleter(runeCmd);
        }

        new PassiveTask(this).runTaskTimer(this, 0L, 20L);

        getLogger().info("RunesSMP has been successfully enabled!");
    }

    @Override
    public void onDisable() {
        getLogger().info("RunesSMP has been disabled.");
    }

    public ItemManager getItemManager() { return itemManager; }
    public ForgeManager getForgeManager() { return forgeManager; }
    public TrustManager getTrustManager() { return trustManager; }
    public AbilityManager getAbilityManager() { return abilityManager; }
    public PlayerDataManager getPlayerDataManager() { return playerDataManager; }
    public RuneMenu getRuneMenu() { return runeMenu; }
}
