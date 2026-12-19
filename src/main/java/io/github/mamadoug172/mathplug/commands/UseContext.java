package io.github.mamadoug172.mathplug.commands;

import java.util.ArrayList;

import org.bukkit.entity.Player;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;

import io.github.mamadoug172.mathplug.context.Context;
import io.github.mamadoug172.mathplug.context.Context2D;
import io.github.mamadoug172.mathplug.path.PathCommand;
import io.github.mamadoug172.mathplug.path.PathType;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;

public class UseContext{
    public static LiteralArgumentBuilder<CommandSourceStack> contextCmd(){
        // Root
        LiteralArgumentBuilder<CommandSourceStack> context = Commands.literal("context");

        // building context
        context.then(UseContext.path());
        context.then(UseContext.pencil());
        context.then(UseContext.stroke());

        return context;
    }

    public static LiteralArgumentBuilder<CommandSourceStack> path(){
        LiteralArgumentBuilder<CommandSourceStack> path = Commands.literal("path");

        LiteralArgumentBuilder<CommandSourceStack> add = Commands.literal("add");
        LiteralArgumentBuilder<CommandSourceStack> clear = Commands.literal("clear");
        LiteralArgumentBuilder<CommandSourceStack> list = Commands.literal("list");

        clear.executes(ctx -> {
            
            if (!UseContext.sendErrorPlayerCtx(ctx)){
                return 0;
            }

            Player player = ctx.getSource().getPlayerOrThrow();
            Context2D ctx2d = Context.getContext(player.getUniqueId());
            ctx2d.clear();

            return 1;
        });

        list.executes(ctx -> {
            if (!UseContext.sendErrorPlayerCtx(ctx)){
                return 0;
            }

            Player player = ctx.getSource().getPlayerOrThrow();
            Context2D ctx2d = Context.getContext(player.getUniqueId());
            
            ArrayList<PathCommand> paths = ctx2d.getPathCommand();
            StringBuilder l = new StringBuilder();

            for (PathCommand cmd : paths){
                l.append(cmd.getType().toString());
                l.append(" -> {\n");
                l.append("  x = ");
                l.append(cmd.getToX());
                l.append('\n');
                l.append("  y = ");
                l.append(cmd.getToY());
                l.append("\n}\n");
            }

            player.sendRichMessage(l.toString());
            return 1;             
        });

        add.then(
            Commands.argument("type", StringArgumentType.word())
            .then(Commands.argument("x", IntegerArgumentType.integer())
            .then(Commands.argument("y", IntegerArgumentType.integer())
                .executes(ctx -> {
                    
                    
                    if (!UseContext.sendErrorPlayerCtx(ctx)){
                        return 0;
                    }

                    Player player = ctx.getSource().getPlayerOrThrow();
                    Context2D ctx2d = Context.getContext(player.getUniqueId());
                    
                    String type = ctx.getArgument("type", String.class);
                    int x = ctx.getArgument("x", int.class);
                    int y = ctx.getArgument("y", int.class);

                    if (type.equalsIgnoreCase("moveto")){
                        PathCommand pathCmd = new PathCommand(PathType.MOVE_TO, x, y); 
                        ctx2d.addPathCommand(pathCmd);
                    }else if (type.equalsIgnoreCase("lineto")){
                        PathCommand pathCmd = new PathCommand(PathType.LINE_TO, x, y); 
                        ctx2d.addPathCommand(pathCmd);
                    }else{
                        player.sendRichMessage("<red>type invalide !");
                        return 0;
                    }

                    return 1;
                })
            )));

        path.then(add);
        path.then(clear);
        path.then(list);

        return path;
    }

    public static LiteralArgumentBuilder<CommandSourceStack> stroke(){
        LiteralArgumentBuilder<CommandSourceStack> stroke = Commands.literal("stroke");

        stroke.executes(ctx -> {
            
            if (!UseContext.sendErrorPlayerCtx(ctx)){
                return 0;
            }

            Player player = ctx.getSource().getPlayerOrThrow();
            Context2D ctx2d = Context.getContext(player.getUniqueId());

            ctx2d.stroke();

            return 1;
        }); 
        
        return stroke;
    }

    public static LiteralArgumentBuilder<CommandSourceStack> pencil(){
        LiteralArgumentBuilder<CommandSourceStack> pencil = Commands.literal("pencil");

        return pencil;
    }

    public static boolean sendErrorPlayerCtx(CommandContext<CommandSourceStack> ctx){

        Player player;

        try{
            player = ctx.getSource().getPlayerOrThrow();
        } catch (Exception e){
            return false;
        }
        
        if (!Context.inUseContext(player.getUniqueId())){
            player.sendRichMessage("<red>Vous n'utilisez aucun context !");
            return false;
        }
        return true;
    }
}
