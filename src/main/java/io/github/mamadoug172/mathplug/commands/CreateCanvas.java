package io.github.mamadoug172.mathplug.commands;

import io.github.mamadoug172.mathplug.canvas.Canvas;
import io.github.mamadoug172.mathplug.context.Context;

import org.bukkit.command.CommandSender;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;

import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import org.bukkit.entity.Player;

public final class CreateCanvas {
    public static LiteralArgumentBuilder<CommandSourceStack> canvasCmd(){

        //1st child of root
        LiteralArgumentBuilder<CommandSourceStack> create = Commands.literal("create");
        LiteralArgumentBuilder<CommandSourceStack> delete = Commands.literal("delete");

        // Root
        LiteralArgumentBuilder<CommandSourceStack> canvas = Commands.literal("canvas");

        // building create
        create.then(Commands.argument("name", StringArgumentType.word())
            .then(Commands.argument("x", IntegerArgumentType.integer())
            .then(Commands.argument("y", IntegerArgumentType.integer())
            .then(Commands.argument("z", IntegerArgumentType.integer())
            .then(Commands.argument("width", IntegerArgumentType.integer(1,100))
            .then(Commands.argument("height", IntegerArgumentType.integer(1,100))
            .then(Commands.argument("context", StringArgumentType.word())
            .executes(ctx -> {
                String name = ctx.getArgument("name", String.class);
                int x = ctx.getArgument("x", int.class);
                int y = ctx.getArgument("y", int.class);
                int z = ctx.getArgument("z", int.class);
                int width = ctx.getArgument("width", int.class);
                int height = ctx.getArgument("height", int.class);
                String context = ctx.getArgument("context", String.class);
                
                CommandSender sender = ctx.getSource().getSender();
                Player player;

                try {
                    if (y < 0){
                        sender.sendRichMessage("<red>Error : y >= 0 !");
                        throw new IllegalArgumentException("y >= 0");
                    }

                    player = ctx.getSource().getPlayerOrThrow();
                } catch (Exception e){
                    return 0;
                }

                sender.sendRichMessage("Vos options : x = <x>, y = <y>, z = <z>, width = <width>, height = <height>, context = <context>",
                Placeholder.unparsed("x", String.valueOf(x)),
                Placeholder.unparsed("y", String.valueOf(y)),
                Placeholder.unparsed("z", String.valueOf(z)),
                Placeholder.unparsed("width", String.valueOf(width)),
                Placeholder.unparsed("height", String.valueOf(height)),
                Placeholder.unparsed("context", context) 
                );

                new Canvas(name, x, y, z, width, height, player.getWorld());
                Context ans = Canvas.createContext(name, context);

                if (ans == null){
                    sender.sendRichMessage("<red>Error : mauvais context 2d/3d !");
                    return 0;
                }

                return 1; // succès de la commande
            })
            )))))));


        // building
        canvas.then(create);
        canvas.then(delete);

        return canvas;
    }
}
