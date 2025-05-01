package fr.frenchopium.remakeshootcraft;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.logging.Level;

public final class RemakeShootcraft extends JavaPlugin {

    private SState state;

    @Override
    public void onEnable() {
        // Plugin startup logic
        setState(SState.WAITING);

        Bukkit.getLogger().log(Level.INFO, "Le plugin RemakeShootcraft a été chargé avec succès");

    }

    public void setState(SState state){
        this.state = state;
    }

    public boolean isState(SState state){
        return this.state == state;
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
        Bukkit.getLogger().log(Level.INFO, "Le plugin RemakeShootcraft a été déchargé avec succès");
    }
}
