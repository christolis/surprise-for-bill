package com.billpapat;

import org.bukkit.plugin.java.JavaPlugin;

public class BillPapatPlugin extends JavaPlugin {
    @Override
    public void onEnable() {
        getLogger().info("BillPapatPlugin enabled");
    }

    @Override
    public void onDisable() {
        getLogger().info("BillPapatPlugin disabled");
    }
}


