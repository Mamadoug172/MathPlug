package io.github.mamadoug172.mathplug.context;

import java.util.HashMap;
import java.util.UUID;

public abstract class Context{

    private static HashMap<UUID, Context> useContext = new HashMap<>();
    private String type;

    public Context(String type){
        this.type = type;
    }

    public String getStr(){
        return this.type;
    }

    public static void addUseContext(UUID uuid, Context ctx){
        Context.useContext.put(uuid, ctx);
    }

    public static void removeUseContext(UUID uuid){
        if (!Context.inUseContext(uuid)){
            return;
        }

        Context.useContext.remove(uuid);
    }

    public static boolean inUseContext(UUID uuid){
        return Context.useContext.containsKey(uuid);
    }

    public static Context2D getContext(UUID uuid){
        return (Context2D) Context.useContext.get(uuid);
    }
}
