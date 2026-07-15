package net.azisaba.lifeResource.util;

import net.azisaba.lifeResource.LifeResource;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;

public class CommandUtil {

    public static void sendWeaponCommand(Player player, String item, int num) {
        Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "mlg " + player.getName() + " " + item + num + " 1 1");
        LifeResource.getInstance().getLogger().info("[ResourceDrop] " + player.getName() + "に" + item + num + "を1個付与しました");
    }

    public static void sendMlgCommand(Player player, String item, int amount) {
        Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "mlg " + player.getName() + " " + item + " " + amount + " 1");
        LifeResource.getInstance().getLogger().info("[ResourceDrop] " + player.getName() + "に" + item + "を" + amount + "個付与しました");
    }

    public static void sendGiveCommand(Player player, Material material, int amount) {
        Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "give " + player.getName() + " " + material + " " + amount);
        LifeResource.getInstance().getLogger().info("[ResourceDrop] " + player.getName() + "に" + material.name() + "を" + amount + "個付与しました");
    }

}
