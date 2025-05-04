package fr.frenchopium.remakeshootcraft;

import fr.frenchopium.remakeshootcraft.enums.SState;
import fr.frenchopium.remakeshootcraft.listeners.SDamageListeners;
import fr.frenchopium.remakeshootcraft.listeners.SPlayerListeners;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.entity.Player;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;

public final class RemakeShootcraft extends JavaPlugin {

    private final List<Player> players = new ArrayList<>();
    List<Location> spawns = new ArrayList<>();
    private SState state;

    @Override
    public void onEnable() {
        // Plugin startup logic
        setState(SState.WAITING);

        // Monde map shootcraft
        World world = Bukkit.getWorld("shootcraft");
        spawns.add(new Location(world, 0, 0, 0));

        Bukkit.getLogger().log(Level.INFO, "Le plugin RemakeShootcraft a été chargé avec succès");
        PluginManager pm = getServer().getPluginManager();
        pm.registerEvents(new SPlayerListeners(this), this);
        pm.registerEvents(new SDamageListeners(this), this);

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

    public List<Location> getSpawns(){
        return spawns;
    }

    public void eliminate(Player player) {
        if(players.contains(player)) players.remove(player);
        player.setGameMode(GameMode.SPECTATOR);
        player.sendMessage("Vous avez perdu");
        checkWin();
    }

    public void checkWin() {
        if(players.size() == 0){
            Player winner = players.get(0);
            Bukkit.broadcastMessage(winner.getName() + "a gagné la partie");
            Bukkit.spigot().restart();
        }
    }
}
