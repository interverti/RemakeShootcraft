package fr.frenchopium.remakeshootcraft.tasks;

import fr.frenchopium.remakeshootcraft.RemakeShootcraft;
import fr.frenchopium.remakeshootcraft.enums.SState;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

public class SAutoStart extends BukkitRunnable {

    private int timer = 10;
    private RemakeShootcraft main;

    public SAutoStart(RemakeShootcraft main){
        this.main = main;
    }

    @Override
    public void run(){

        for(Player pls : main.getPlayers()){
            pls.setLevel(timer);
        }

        if(timer == 10 || timer == 5 || timer == 4 || timer == 3 || timer == 2 || timer == 1){
            Bukkit.broadcastMessage("Lancement du jeu dans :" + timer +"s");
        }

        if (timer == 0){
            Bukkit.broadcastMessage("Lancement du jeu");
            main.setState(SState.PLAYING);
            cancel();
        }

        timer--;

    }
}
