package net.azisaba.lifeResource;

import net.azisaba.lifeResource.util.CommandUtil;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.Random;

public class unknownopenbox {

    public static void get(Player player) {
        Random random = new Random();
        int get = random.nextInt(54) + 1;
        if (get <= 11) CommandUtil.sendMlgCommand(player, "diarod", 1);
        if (get > 11 && get <= 22) CommandUtil.sendMlgCommand(player, "emrod", 1);
        if (get > 22 && get <= 33) CommandUtil.sendMlgCommand(player, "goldrod", 1);
        if (get > 33 & get <= 44) CommandUtil.sendMlgCommand(player, "ironrod", 1);
        if (get > 44 && get <= 53) CommandUtil.sendMlgCommand(player, "nether_star", 1);
        if (get == 54) CommandUtil.sendMlgCommand(player, "weaponbox", 1);
    }

    public static void get16(Player player) {
        Random random = new Random();
        int get = random.nextInt(54) + 1;
        if (get <= 11) CommandUtil.sendMlgCommand(player, "diarodticket", 1);
        if (get > 11 && get <= 22) CommandUtil.sendMlgCommand(player, "emerodticket", 1);
        if (get > 22 && get <= 33) CommandUtil.sendMlgCommand(player, "goldrodticket", 1);
        if (get > 33 & get <= 44) CommandUtil.sendMlgCommand(player, "ironrodticket", 1);
        if (get > 44 && get <= 53) CommandUtil.sendMlgCommand(player, "nether_star", 1);
        if (get == 54) CommandUtil.sendMlgCommand(player, "weaponbox", 1);
    }

}
