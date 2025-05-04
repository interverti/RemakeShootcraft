package fr.frenchopium.remakeshootcraft.listeners;

import fr.frenchopium.remakeshootcraft.RemakeShootcraft;
import fr.frenchopium.remakeshootcraft.enums.SState;
import fr.frenchopium.remakeshootcraft.tasks.SAutoStart;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class SPlayerListeners implements Listener {

    private final RemakeShootcraft main;

    public SPlayerListeners(RemakeShootcraft main) {
        this.main = main;
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event){

        Player player = event.getPlayer();
        //TODO: Cordonnées
        Location spawn = new Location(Bukkit.getWorld("world"), 0, 0, 0);
        player.teleport(spawn);
        player.getInventory().clear();

        if(!main.isState(SState.WAITING)){
            player.setGameMode(GameMode.SPECTATOR);
            player.sendMessage("Partie deja en cours, mode spectateur activé.");
            event.setJoinMessage(null);
            return;
        }

        if(!main.getPlayers().contains(player)) main.getPlayers().add(player);
        player.setGameMode(GameMode.ADVENTURE);
        event.setJoinMessage("§6[Shootcraft] " + player.getName() + "§7a rejoint la partie " + " " + main.getPlayers().size()+"/"+Bukkit.getMaxPlayers());

        if(main.isState(SState.WAITING) && main.getPlayers().size() == 2){
            SAutoStart start = new SAutoStart(main);
            start.runTaskTimer(main, 0, 20);
            main.setState(SState.STARTING);
        }

    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event){

        Player player = event.getPlayer();
        if(main.getPlayers().contains(player)){
            main.getPlayers().remove(player);
        }

        event.setQuitMessage("-" + player.getName());
        main.checkWin();

    }
}
