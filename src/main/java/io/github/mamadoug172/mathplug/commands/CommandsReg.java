package io.github.mamadoug172.mathplug.commands;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;

import io.github.mamadoug172.mathplug.MathPlug;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.plugin.lifecycle.event.LifecycleEventManager;
import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import org.bukkit.plugin.Plugin;

public class CommandsReg{
    
    private MathPlug plugin;

    public CommandsReg(MathPlug plugin){
        this.plugin = plugin;
    }

    public void enable(){
        final LifecycleEventManager<Plugin> lifecycleManager = plugin.getLifecycleManager();
        
        LiteralArgumentBuilder<CommandSourceStack> canvas = CreateCanvas.canvasCmd(); 
        LiteralArgumentBuilder<CommandSourceStack> context = UseContext.contextCmd(); 

        lifecycleManager.registerEventHandler(LifecycleEvents.COMMANDS, event -> {
            event.registrar().register(canvas.build());
            event.registrar().register(context.build());
        });
    }
}
