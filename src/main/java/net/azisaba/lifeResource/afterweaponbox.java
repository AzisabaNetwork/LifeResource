package net.azisaba.lifeResource;

import net.azisaba.lifeResource.util.CommandUtil;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class afterweaponbox {

    public static void get(Player player) {
        List<String> s = new ArrayList<>();
        s.add("a");
        s.add("h");
        s.add("e");
        s.add("s");
        s.add("k");
        s.add("t");
        Random random = new Random();
        int i = random.nextInt(6);
        int count = random.nextInt(40) + 1;
        if (s.get(i).equals("a")) CommandUtil.sendWeaponCommand(player, "akuaria", count);
        if (s.get(i).equals("h")) CommandUtil.sendWeaponCommand(player, "hebunria", count);
        if (s.get(i).equals("e")) CommandUtil.sendWeaponCommand(player, "enpire", count);
        if (s.get(i).equals("s")) CommandUtil.sendWeaponCommand(player, "sion", count);
        if (s.get(i).equals("k")) CommandUtil.sendWeaponCommand(player, "ryuunokiba", count);
        if (s.get(i).equals("t")) CommandUtil.sendWeaponCommand(player, "ryuunotugai", count);
    }

}
