package io.github.mamadoug172.mathplug.commands;

import io.papermc.paper.command.brigadier.*;
import org.bukkit.command.CommandSender;

public final class CreateCanvas implements BasicCommand {
    
    @Override
    public void execute(final CommandSourceStack source, final String[] args){
        CommandSender sender = source.getSender();
        
        sender.sendPlainMessage("Only players !");
    }
}
