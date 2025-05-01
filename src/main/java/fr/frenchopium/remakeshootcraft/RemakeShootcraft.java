package fr.frenchopium.remakeshootcraft;

import org.bukkit.plugin.java.JavaPlugin;

public final class RemakeShootcraft extends JavaPlugin {

    private SState state;

    @Override
    public void onEnable() {
        // Plugin startup logic
        setState(SState.WAITING);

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
    }
}
