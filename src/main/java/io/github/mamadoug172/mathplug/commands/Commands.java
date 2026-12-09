package io.github.mamadoug172.mathplug.commands;

import io.github.mamadoug172.mathplug.MathPlug;

public class Commands{
    
    private MathPlug plugin;

    public Commands(MathPlug plugin){
        this.plugin = plugin;
    }

    public void enable(){
        plugin.registerCommand("canvas", new CreateCanvas());        
    }
}
