package net.azisaba.lifeResource;

import net.azisaba.lifeResource.util.CommandUtil;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class afterweaponboxaxe {

    public static void get(Player player) {
        List<String> s = new ArrayList<>();
        s.add("m");
        s.add("n");
        s.add("p");
        s.add("l");
        s.add("j");
        s.add("t");
        Random random = new Random();
        int i = random.nextInt(6);
        int count = random.nextInt(40) + 1;
        if (s.get(i).equals("m")) CommandUtil.sendWeaponCommand(player, "seira", count);
        if (s.get(i).equals("n")) CommandUtil.sendWeaponCommand(player, "agito", count);
        if (s.get(i).equals("p")) CommandUtil.sendWeaponCommand(player, "rairai", count);
        if (s.get(i).equals("l")) CommandUtil.sendWeaponCommand(player, "tamahagane", count);
        if (s.get(i).equals("j")) CommandUtil.sendWeaponCommand(player, "ganzanzan", count);
        if (s.get(i).equals("t")) CommandUtil.sendWeaponCommand(player, "danzetuha", count);
    }

}
