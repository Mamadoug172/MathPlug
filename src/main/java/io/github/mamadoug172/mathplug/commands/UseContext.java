package io.github.mamadoug172.mathplug.commands;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;

import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;

public class UseContext{
    public static LiteralArgumentBuilder<CommandSourceStack> contextCmd(){
        // Root
        LiteralArgumentBuilder<CommandSourceStack> context = Commands.literal("context");

        // building context
        //context.then();

        return context;

    }
}
