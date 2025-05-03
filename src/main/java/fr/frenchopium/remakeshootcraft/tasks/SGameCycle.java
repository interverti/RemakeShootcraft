package fr.frenchopium.remakeshootcraft.tasks;

import fr.frenchopium.remakeshootcraft.RemakeShootcraft;
import org.bukkit.Bukkit;
import org.bukkit.scheduler.BukkitRunnable;

public class SGameCycle extends BukkitRunnable {

    private RemakeShootcraft main;
    private int timer = 15;

    public SGameCycle(RemakeShootcraft main){
        this.main = main;
    }

    @Override
    public void run() {

        if(timer == 0){
            cancel();
            Bukkit.broadcastMessage("Super jump désormais actif!");
        }

        // TODO SUPER JUMP
        timer --;
    }
}
