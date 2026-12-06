package net.azisaba.lifeResource;

import net.azisaba.lifeResource.util.CommandUtil;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;

import java.util.Random;

public class Yunknownopenbox {

    public static void get(Player player) {
        Random random = new Random();
        int get = random.nextInt(49) + 1;
        if (get <= 11) CommandUtil.sendMlgCommand(player, "sigencustomticketA", 1);
        if (get > 11 && get <= 22) CommandUtil.sendMlgCommand(player, "sigencustomticketB", 1);
        if (get > 22 && get <= 33) CommandUtil.sendMlgCommand(player, "sigencustomticketC", 1);
        if (get > 33 && get <= 44) CommandUtil.sendMlgCommand(player, "sigencustomticketD", 1);
        if (get == 49) CommandUtil.sendMlgCommand(player, "weaponboxaxe", 1);
        if (get > 44 && get <= 48) CommandUtil.sendGiveCommand(player, Material.NETHER_STAR, 1);
    }

}
