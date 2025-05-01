package fr.frenchopium.remakeshootcraft;

import fr.frenchopium.remakeshootcraft.enums.SState;
import fr.frenchopium.remakeshootcraft.listeners.SPlayerListeners;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;

public final class RemakeShootcraft extends JavaPlugin {

    private List<Player> players = new ArrayList<>();
    private SState state;

    @Override
    public void onEnable() {
        // Plugin startup logic
        setState(SState.WAITING);

        Bukkit.getLogger().log(Level.INFO, "Le plugin RemakeShootcraft a été chargé avec succès");
        PluginManager pm = getServer().getPluginManager();
        pm.registerEvents(new SPlayerListeners(this), this);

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

    public List<Player> getPlayers(){
        return players;
    }
}
