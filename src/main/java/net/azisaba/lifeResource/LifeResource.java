package net.azisaba.lifeResource;

import net.azisaba.lifeResource.listener.ItemListener;
import org.bukkit.plugin.java.JavaPlugin;

public final class LifeResource extends JavaPlugin {

    private static LifeResource instance;

    public LifeResource() {
        instance = this;
    }

    public static LifeResource getInstance() {
        return instance;
    }



    @Override
    public void onEnable() {
        saveDefaultConfig();
        Yunknownopenbox.load(getConfig());
        this.getLogger().info("LifeResource has been enabled.");
        this.getServer().getPluginManager().registerEvents(new ItemListener(), this);
    }

    @Override
    public void onDisable() {
        this.getLogger().info("LifeResource has been disabled.");
    }

}
