package  io.github.mamadoug172.mathplug.canvas;

import org.bukkit.World;

import io.github.mamadoug172.mathplug.context.*;
import io.github.mamadoug172.mathplug.pencil.Pencil;
import java.util.HashMap;
import java.util.Set;

public class Canvas{
    
    private static HashMap<String, Canvas> AllCanvas = new HashMap();

    private String name;

    private int x;
    private int y;
    private int z;

    private World world;

    private int width;
    private int height;
    
    private Context context;

    public Canvas(String name, int x, int y, int z, int width, int height, World world){
        this.name = name;
        this.x = x;
        this.y = y;
        this.z = z;
        this.width = width;
        this.height = height;
        this.world = world;

        if (Canvas.isContaining(name)){
            Canvas.destroyCanvas(name);
        }

        Canvas.AllCanvas.put(name, this);
    }

    public String getName(){
        return this.name;
    }

    public int getX(){
        return this.x;
    }

    public int getY(){
        return this.y;
    }

    public int getZ(){
        return this.z;
    }

    public int getWidth(){
        return this.width;
    }

    public int getHeight(){
        return this.height;
    }

    public World getWorld(){
        return this.world;
    }

    public Context getContext(){
        return this.context;
    }

    public void setContext(Context ctx){
        this.context = ctx;
    }

    public static Context getContext(String name){
        if (Canvas.isContaining(name)){
            return Canvas.AllCanvas.get(name).getContext();
        }
        return null;
    }
    
    public static Context createContext(String name, String ctx){

        if (!Canvas.isContaining(name)){
            return null;
        }
        
        Canvas cvs = Canvas.AllCanvas.get(name);

        if (ctx.equalsIgnoreCase("2d")){
            cvs.setContext(new Context2D(cvs.getX(), cvs.getY(), cvs.getZ(), cvs.getWidth(), cvs.getHeight(), new Pencil(), cvs.getWorld()));
            return cvs.getContext();
        }else if (ctx.equalsIgnoreCase("3d"))
            return null;
        return null;
    }

    public static void destroyCanvas(String name){
        Canvas.AllCanvas.remove(name);
    }

    public static boolean isContaining(String name){
        return Canvas.AllCanvas.containsKey(name);
    }
    
    public static String listCanvas(){
        StringBuilder list = new StringBuilder();
        
        for (Canvas cvs : Canvas.AllCanvas.values()){
            list.append(cvs.getName());
            list.append(" -> {\n");

            list.append("   X = ");
            list.append(cvs.getX());
            list.append('\n');

            list.append("   Y = ");
            list.append(cvs.getY());
            list.append('\n');

            list.append("   Z = ");
            list.append(cvs.getZ());
            list.append('\n');

            list.append("   Width = ");
            list.append(cvs.getWidth());
            list.append('\n');

            list.append("   Height = ");
            list.append(cvs.getHeight());
            list.append('\n');

            list.append("   Context = ");
            list.append(cvs.getContext());
            list.append("\n}\n");
        }

        return list.toString();
    }

    public static String listCanvas(String name){

        if (!Canvas.isContaining(name)){
            return "";
        }

        StringBuilder list = new StringBuilder();

        Canvas cvs = Canvas.AllCanvas.get(name);

        list.append(cvs.getName());
        list.append(" -> {\n");

        list.append("   X = ");
        list.append(cvs.getX());
        list.append('\n');

        list.append("   Y = ");
        list.append(cvs.getY());
        list.append('\n');

        list.append("   Z = ");
        list.append(cvs.getZ());
        list.append('\n');

        list.append("   Width = ");
        list.append(cvs.getWidth());
        list.append('\n');

        list.append("   Height = ");
        list.append(cvs.getHeight());
        list.append('\n');

        list.append("   Context = ");
        list.append(cvs.getContext());
        list.append("\n}\n");

        return list.toString();
    }

    public static Set<String> getNames(){
        return Canvas.AllCanvas.keySet();
    }

    /*
    public void addEventListener(Event ev){
        // TODO
    }
    */
}
