package net.azisaba.lifeResource;

import net.azisaba.lifeResource.util.CommandUtil;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;

import java.util.Random;

public class Xrandombox {

    public static void get(Player player) {
        Random random = new Random();
        int get = random.nextInt(17) + 1;
        if (get <= 4) {
            CommandUtil.sendMlgCommand(player, "kenmazai1", 30);
            CommandUtil.sendGiveCommand(player, Material.ENDER_PEARL, 32);
        }
        if (get > 4 && get <= 8) CommandUtil.sendMlgCommand(player, "endevidence", 1);
        if (get > 8 && get <= 12) {
            CommandUtil.sendGiveCommand(player, Material.DIAMOND, 30);
            CommandUtil.sendGiveCommand(player, Material.ENDER_PEARL, 32);
        }
        if (get > 12 && get <= 16) {
            CommandUtil.sendMlgCommand(player, "unknownbox", 1);
            CommandUtil.sendGiveCommand(player, Material.ENDER_PEARL, 32);
        }
        if (get == 17) CommandUtil.sendGiveCommand(player, Material.SHULKER_SHELL, 1);
    }

    public static void get16(Player player) {
        Random random = new Random();
        int get = random.nextInt(17) + 1;
        if (get <= 4) {
            CommandUtil.sendMlgCommand(player, "kenmazai1_15setTicket", 2);
            CommandUtil.sendMlgCommand(player, "enderpearl_16setTicket", 2);
        }
        if (get > 4 && get <= 8) CommandUtil.sendMlgCommand(player, "endevidence", 1);
        if (get > 8 && get <= 12) {
            CommandUtil.sendMlgCommand(player, "diamond_30setTicket", 1);
            CommandUtil.sendMlgCommand(player, "enderpearl_16setTicket", 2);
        }
        if (get > 12 && get <= 16) {
            CommandUtil.sendMlgCommand(player, "unknownbox", 1);
            CommandUtil.sendMlgCommand(player, "enderpearl_16setTicket", 2);
        }
        if (get == 17) {
            CommandUtil.sendGiveCommand(player, Material.SHULKER_SHELL, 1);
        }
    }

}
