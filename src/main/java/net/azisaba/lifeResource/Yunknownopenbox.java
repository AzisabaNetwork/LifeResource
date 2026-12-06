package net.azisaba.lifeResource;

import net.azisaba.lifeResource.util.CommandUtil;
import org.bukkit.Material;
import org.bukkit.configuration.Configuration;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

public class Yunknownopenbox {

    private static List<Reward> rewards;
    private static long totalWeight;

    static void load(Configuration config) {
        String path = "boxes.Yunknownopenbox.rewards";
        List<?> entries = config.getList(path);
        if (entries == null || entries.isEmpty()) {
            throw new IllegalArgumentException(path + " must contain at least one reward");
        }

        List<Reward> loadedRewards = new ArrayList<>();
        long loadedWeight = 0;
        for (Object entry : entries) {
            String location = path + "[" + loadedRewards.size() + "]";
            if (!(entry instanceof Map<?, ?> values)
                    || !(values.get("item") instanceof String item) || item.isBlank()
                    || !(values.get("amount") instanceof Integer amount) || amount <= 0
                    || !(values.get("weight") instanceof Integer weight) || weight <= 0) {
                throw new IllegalArgumentException(location + " requires an item ID, positive integer amount and weight");
            }

            Material material = null;
            Object type = values.get("type");
            if ("vanilla".equals(type)) {
                material = Material.matchMaterial(item);
                if (material == null || !material.isItem() || material.isAir()) {
                    throw new IllegalArgumentException(location + " has an invalid Minecraft item: " + item);
                }
            } else if (!"mythic".equals(type)) {
                throw new IllegalArgumentException(location + " type must be mythic or vanilla");
            }

            loadedRewards.add(new Reward(item, material, amount, weight));
            loadedWeight += weight;
        }
        rewards = List.copyOf(loadedRewards);
        totalWeight = loadedWeight;
    }

    public static void get(Player player) {
        long roll = ThreadLocalRandom.current().nextLong(totalWeight);
        for (Reward reward : rewards) {
            roll -= reward.weight();
            if (roll < 0) {
                reward.give(player);
                return;
            }
        }
    }

    private record Reward(String item, Material material, int amount, int weight) {
        void give(Player player) {
            if (material == null) {
                CommandUtil.sendMlgCommand(player, item, amount);
            } else {
                CommandUtil.sendGiveCommand(player, material, amount);
            }
        }
    }
}
