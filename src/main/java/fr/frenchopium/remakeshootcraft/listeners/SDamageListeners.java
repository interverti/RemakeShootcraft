package fr.frenchopium.remakeshootcraft.listeners;

import fr.frenchopium.remakeshootcraft.RemakeShootcraft;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;

public class SDamageListeners implements Listener {

    private final RemakeShootcraft main;

    public SDamageListeners(RemakeShootcraft main) {
        this.main = main;
    }

    @EventHandler
    public void onPvp(EntityDamageByEntityEvent event) {
        Entity victim = event.getEntity();
        Player player = null;
        Player killer = null;

        if (victim instanceof Player) {
            player = (Player) victim;
            Entity damager = event.getDamager();

            if (player.getHealth() <= event.getDamage()) {
                if (damager instanceof Player) {
                    killer = (Player) damager;
                } else if (damager instanceof Arrow) {
                    Arrow arrow = (Arrow) damager;
                    if (arrow.getShooter() instanceof Player) {
                        killer = (Player) arrow.getShooter();
                    }
                }
            }
        }
    }

    @EventHandler
    public void onDamage(EntityDamageEvent event){

        Entity victim = event.getEntity();
        if(victim instanceof Player){
            Player player = (Player)victim;
            if(player.getHealth() < event.getDamage()){
                event.setDamage(0);
                main.eliminate(player);
            }
        }
    }
}
