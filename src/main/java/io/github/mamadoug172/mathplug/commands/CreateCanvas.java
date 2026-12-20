package io.github.mamadoug172.mathplug.commands;

import java.util.Locale;
import java.util.Set;

import org.bukkit.block.Block;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;

import io.github.mamadoug172.mathplug.canvas.Canvas;
import io.github.mamadoug172.mathplug.context.Context;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;

public final class CreateCanvas {
    public static LiteralArgumentBuilder<CommandSourceStack> canvasCmd(){

        // Root
        LiteralArgumentBuilder<CommandSourceStack> canvas = Commands.literal("canvas");

        // building canvas
        canvas.then(CreateCanvas.createCanvas());
        canvas.then(CreateCanvas.deleteCanvas());
        canvas.then(CreateCanvas.listCanvas());
        
        // building context
        canvas.then(CreateCanvas.context());

        return canvas;
    }

    public static LiteralArgumentBuilder<CommandSourceStack> createCanvas(){
        LiteralArgumentBuilder<CommandSourceStack> create = Commands.literal("create");

        create.then(Commands.argument("name", StringArgumentType.word())
            .then(Commands.argument("x", IntegerArgumentType.integer())
            .suggests((ctx, builder) -> {
                try {
                    Player player = ctx.getSource().getPlayerOrThrow();
                    Block block = player.getTargetBlockExact(10);
                    builder.suggest(block.getX());
                }catch (Exception e){
                    return builder.buildFuture();
                }
                return builder.buildFuture(); 
            })
            .then(Commands.argument("y", IntegerArgumentType.integer())
            .suggests((ctx, builder) -> {
                try {
                    Player player = ctx.getSource().getPlayerOrThrow();
                    Block block = player.getTargetBlockExact(10);
                    builder.suggest(block.getY());
                }catch (Exception e){
                    return builder.buildFuture();
                }
                return builder.buildFuture(); 
            })
            
            .then(Commands.argument("z", IntegerArgumentType.integer())
            .suggests((ctx, builder) -> {
                try {
                    Player player = ctx.getSource().getPlayerOrThrow();
                    Block block = player.getTargetBlockExact(10);
                    builder.suggest(block.getZ());
                }catch (Exception e){
                    return builder.buildFuture();
                }
                return builder.buildFuture(); 
            })
            .then(Commands.argument("width", IntegerArgumentType.integer(1,100))
            .then(Commands.argument("height", IntegerArgumentType.integer(1,100))
            .then(Commands.argument("context", StringArgumentType.word())
            .suggests((ctx, builder) -> {
                builder.suggest("2d");
                return builder.buildFuture(); 
            })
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

        return create;
    }

    public static LiteralArgumentBuilder<CommandSourceStack> deleteCanvas(){
        LiteralArgumentBuilder<CommandSourceStack> delete = Commands.literal("delete");

        delete.then(
            Commands.argument("name", StringArgumentType.word())
                .suggests((ctx, builder) -> {

                    Set<String> names = Canvas.getNames();

                    names.stream()
                        .filter(entry -> entry.toLowerCase(Locale.ROOT).startsWith(builder.getRemainingLowerCase()))
                        .forEach((left) -> builder.suggest(left));

                    return builder.buildFuture(); 
                })
                .executes(ctx -> {
                    String name = ctx.getArgument("name", String.class);

                    if (Canvas.isContaining(name)){
                        Canvas.destroyCanvas(name);
                    }

                    return 1;
            })
        );

        return delete;
    }

    public static LiteralArgumentBuilder<CommandSourceStack> listCanvas(){
        LiteralArgumentBuilder<CommandSourceStack> list = Commands.literal("list");

        list.executes(ctx -> {
            CommandSender sender = ctx.getSource().getSender();

            String lCvs = Canvas.listCanvas();
            
            if (lCvs.isEmpty()){
                sender.sendRichMessage("<red>Aucun canvas !");
            }else{
                sender.sendRichMessage(lCvs);
            }
            return 1;
        });

        list.then(
            Commands.argument("name", StringArgumentType.word())
                .suggests((ctx, builder) -> {

                    Set<String> names = Canvas.getNames();

                    names.stream()
                        .filter(entry -> entry.toLowerCase(Locale.ROOT).startsWith(builder.getRemainingLowerCase()))
                        .forEach((left) -> builder.suggest(left));

                    return builder.buildFuture(); 
                })
                .executes(ctx -> {
                    String name = ctx.getArgument("name" , String.class);
                    CommandSender sender = ctx.getSource().getSender();

                    String lCvs = Canvas.listCanvas(name);

                    if (lCvs.isEmpty()){
                        sender.sendRichMessage("<red>Aucun canvas !");
                    }else{
                        sender.sendRichMessage(lCvs);
                    }
                    return 1;
                }));

        return list;
    }

    public static LiteralArgumentBuilder<CommandSourceStack> context(){
        LiteralArgumentBuilder<CommandSourceStack> context = Commands.literal("context");
        
        LiteralArgumentBuilder<CommandSourceStack> use = Commands.literal("use");
        LiteralArgumentBuilder<CommandSourceStack> unuse = Commands.literal("unuse");


        use.then(Commands.argument("name", StringArgumentType.word())
                .suggests((ctx, builder) -> {

                    Set<String> names = Canvas.getNames();

                    names.stream()
                        .filter(entry -> entry.toLowerCase(Locale.ROOT).startsWith(builder.getRemainingLowerCase()))
                        .forEach((left) -> builder.suggest(left));

                    return builder.buildFuture(); 
                })
            .executes(ctx -> {
                String name = ctx.getArgument("name" , String.class);
                CommandSender sender = ctx.getSource().getSender();

                if (!Canvas.isContaining(name)){
                    sender.sendRichMessage("<red>Canvas non existant !");
                    return 0;
                }

                Player player; 

                try {
                    player = ctx.getSource().getPlayerOrThrow(); 
                } catch (Exception e){
                    return 0;
                }
               
                if (!Context.inUseContext(player.getUniqueId())){
                    Context.addUseContext(player.getUniqueId(), Canvas.getContext(name));
                    sender.sendRichMessage("<green>Vous utilisez le context du canvas <name> !", Placeholder.unparsed("name", name));
                }else {
                    sender.sendRichMessage("<yellow>Vous utilisez déjà un context !");
                }

                return 1;

            }));

        unuse.executes(ctx -> {
                CommandSender sender = ctx.getSource().getSender();
                Player player; 

                try {
                    player = ctx.getSource().getPlayerOrThrow(); 
                } catch (Exception e){
                    return 0;
                }

                if (Context.inUseContext(player.getUniqueId())){
                    Context.removeUseContext(player.getUniqueId());
                    sender.sendRichMessage("<green>Vous arrêtez d'utiliser le context du canvas !");
                }else{
                    sender.sendRichMessage("<yellow>Vous utilisez déjà aucun context !");
                }

                return 1;

            });


        context.then(use);
        context.then(unuse);

        return context;
    }
}
