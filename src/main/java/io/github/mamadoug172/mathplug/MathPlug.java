package io.github.mamadoug172.mathplug;

import io.github.mamadoug172.mathplug.commands.Commands;

import org.bukkit.plugin.java.JavaPlugin;


public final class MathPlug extends JavaPlugin{
    @Override
    public void onEnable(){
        activateCommands();
    }

    @Override
    public void onDisable(){

    }

    public void activateCommands(){
        Commands cmds = new Commands(this);
        cmds.enable();
    }
}
