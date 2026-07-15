package net.azisaba.lifeResource;

import net.azisaba.lifeResource.util.CommandUtil;
import org.bukkit.Material;
import org.bukkit.entity.Player;

import java.util.Random;

public class Yrandombox {

    public static void get(Player player) {
        Random random = new Random();
        int get = random.nextInt(17) + 1;
        if (get <= 4) CommandUtil.sendMlgCommand(player, "netherkaihou", 1);
        if (get > 4 && get <= 8) CommandUtil.sendGiveCommand(player, Material.IRON_INGOT, 60);
        if (get > 8 && get <= 12) {
            CommandUtil.sendMlgCommand(player, "sigenticket", 15);
            CommandUtil.sendMlgCommand(player, "kenmazai1", 15);
        }
        if (get > 12 && get <= 16) CommandUtil.sendMlgCommand(player, "Yunknownbox", 1);
        if (get == 17) CommandUtil.sendGiveCommand(player, Material.SHULKER_SHELL, 1);
    }

    public static void get16(Player player) {
        Random random = new Random();
        int get = random.nextInt(17) + 1;
        if (get <= 4) CommandUtil.sendMlgCommand(player, "netherkaihou", 1);
        if (get > 4 && get <= 8) CommandUtil.sendMlgCommand(player, "iron_60setTicket", 1);
        if (get > 8 && get <= 12) {
            CommandUtil.sendMlgCommand(player, "sigenticket", 15);
            CommandUtil.sendMlgCommand(player, "kenmazai1_15setTicket", 1);
        }
        if (get > 12 && get <= 16) CommandUtil.sendMlgCommand(player, "Yunknownbox", 1);
        if (get == 17) CommandUtil.sendGiveCommand(player, Material.SHULKER_SHELL, 1);
    }

}
