package com.runessmp.commands;

import com.runessmp.RunesSMP;
import com.runessmp.gui.RuneMenu;
import com.runessmp.models.MythicGearType;
import com.runessmp.models.RuneType;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public class RuneCommand implements CommandExecutor, TabCompleter {
    private final RunesSMP plugin;
    private final RuneMenu runeMenu;

    public RuneCommand(RunesSMP plugin, RuneMenu runeMenu) {
        this.plugin = plugin;
        this.runeMenu = runeMenu;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (!sender.hasPermission("runessmp.admin")) {
            sender.sendMessage(plugin.getItemManager().parse("<red>You do not have permission to use this command.</red>"));
            return true;
        }

        if (args.length < 1) {
            sender.sendMessage(plugin.getItemManager().parse("<yellow>Usage: /runessmp <give|menu|forge|reload></yellow>"));
            return true;
        }

        String sub = args[0].toLowerCase();

        if (sub.equals("give")) {
            if (args.length < 3) {
                sender.sendMessage(plugin.getItemManager().parse("<red>Usage: /runessmp give <player> <rune_name|gear_name></red>"));
                return true;
            }

            Player target = Bukkit.getPlayer(args[1]);
            if (target == null) {
                sender.sendMessage(plugin.getItemManager().parse("<red>Player not found online.</red>"));
                return true;
            }

            String itemName = args[2].toUpperCase();
            ItemStack itemToGive = null;

            RuneType rune = RuneType.fromString(itemName);
            if (rune != null) {
                itemToGive = plugin.getItemManager().createRuneItem(rune);
            } else {
                MythicGearType gear = MythicGearType.fromString(itemName);
                if (gear != null) {
                    itemToGive = plugin.getItemManager().createMythicGear(gear);
                }
            }

            if (itemToGive == null) {
                sender.sendMessage(plugin.getItemManager().parse("<red>Unknown item name: <b>" + args[2] + "</b></red>"));
                return true;
            }

            target.getInventory().addItem(itemToGive);
            sender.sendMessage(plugin.getItemManager().parse("<green>Successfully gave " + args[2] + " to " + target.getName() + ".</green>"));
            return true;
        }

        if (sub.equals("menu")) {
            if (sender instanceof Player player) {
                runeMenu.openMenu(player);
            } else {
                sender.sendMessage("Only players can open the rune menu.");
            }
            return true;
        }

        if (sub.equals("forge")) {
            if (sender instanceof Player player) {
                plugin.getForgeManager().openForgeGUI(player);
            } else {
                sender.sendMessage("Only players can open the forge.");
            }
            return true;
        }

        if (sub.equals("reload")) {
            sender.sendMessage(plugin.getItemManager().parse("<green>RunesSMP configuration reloaded successfully.</green>"));
            return true;
        }

        sender.sendMessage(plugin.getItemManager().parse("<red>Unknown subcommand. Use /runessmp give, menu, forge, or reload.</red>"));
        return true;
    }

    @Override
    public List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command command, @NotNull String alias, @NotNull String[] args) {
        List<String> completions = new ArrayList<>();
        if (args.length == 1) {
            completions.add("give");
            completions.add("menu");
            completions.add("forge");
            completions.add("reload");
        } else if (args.length == 2 && args[0].equalsIgnoreCase("give")) {
            for (Player p : Bukkit.getOnlinePlayers()) completions.add(p.getName());
        } else if (args.length == 3 && args[0].equalsIgnoreCase("give")) {
            for (RuneType r : RuneType.values()) completions.add(r.name());
            for (MythicGearType g : MythicGearType.values()) completions.add(g.name());
        }
        return completions;
    }
}
