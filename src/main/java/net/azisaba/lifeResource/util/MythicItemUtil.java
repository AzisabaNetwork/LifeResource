package net.azisaba.lifeResource.util;

import io.lumine.mythic.bukkit.MythicBukkit;
import org.bukkit.inventory.ItemStack;

public class MythicItemUtil {

    public static String getMythicId(ItemStack item) {
        if (item == null || !item.hasItemMeta()) {
            return null;
        }
        try {
            MythicBukkit mm = MythicBukkit.inst();
            if (mm == null || mm.getItemManager() == null) return null;
            return mm.getItemManager().getMythicTypeFromItem(item);
        } catch (Exception e) {
            return null;
        }
    }

    public static boolean isMythicItem(ItemStack item) {
        return getMythicId(item) != null;
    }

}
