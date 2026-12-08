package  io.github.mamadoug172.mathplug.canvas;

import org.bukkit.World;

import io.github.mamadoug172.mathplug.context.*;
import io.github.mamadoug172.mathplug.pencil.Pencil;

public class Canvas{

    private int x;
    private int y;
    private int z;

    private World world;

    private int width;
    private int height;
    
    private Context context;

    public Canvas(int x, int y, int z, int width, int height, World world){
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.world = world;
    }

    public Context getContext(){
        return this.context;
    }
    
    public Context createContext(String ctx){
        if (ctx.equalsIgnoreCase("2d")){
            this.context = new Context2D(this.x, this.y, this.z, this.width, this.height, new Pencil(), this.world);
            return this.context;
        }else if (ctx.equalsIgnoreCase("3d"))
            return null;
        return null;
    }
    /*
    public void addEventListener(Event ev){
        // TODO
    }
    */
}
