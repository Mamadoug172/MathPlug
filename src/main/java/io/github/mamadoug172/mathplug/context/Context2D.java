package io.github.mamadoug172.mathplug.context;

import java.util.ArrayList;

import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.BlockType;

import io.github.mamadoug172.mathplug.path.Path;
import io.github.mamadoug172.mathplug.path.PathCommand;
import io.github.mamadoug172.mathplug.path.PathType;
import io.github.mamadoug172.mathplug.pencil.Pencil;

public class Context2D extends Context{

    private int x;
    private int y;
    private int z;
    private int width;
    private int height;
    private Pencil pencil;
    private Path path;

    private int currentX;
    private int currentY;
    private World world;

    public Context2D(int x, int y, int z, int width, int height, Pencil pencil, World world){
        super("2D");
        this.x = x;
        this.y = y;
        this.z = z;
        this.width = width;
        this.height = height;
        this.pencil = pencil;
        this.path = new Path();
        this.world = world;

        this.currentX = x; // relative position (0, 0) correspond to the bottom left corner
        this.currentY = y;
    }

    public int getLocalX(int x){
        int localX = x - this.x;
        if (localX < 0 || localX >= this.width){
            return -1;
        }
        return localX;
    }

    public int getLocalY(int y){
        int localY = y - this.y;
        if (localY < 0 || localY >= this.height){
            return -1;
        }
        return localY;
    }
    
    public void addPathCommand(PathCommand path){
        this.path.addPathCommand(path);
    }
    
    public ArrayList<PathCommand> getPathCommand(){
        return this.path.getPathCommand();
    }

    public void clear(){
        this.path.clear();
    }

    public void setBlock(BlockType block){
        this.pencil.setBlock(block);
    }

    public void setThickness(int thickness){
        this.pencil.setThickness(thickness);
    }

    public void stroke(){
        stroke(this.path);
    }

    public void stroke(Path path){
        for (int i = 0;i<path.len();i++){
            PathCommand p = path.get(i);

            switch (p.getType()){
                case PathType.MOVE_TO:
                    moveTo(p.getToX(), p.getToY());
                    break;
                case PathType.LINE_TO:
                    lineTo(p.getToX(), p.getToY());
                    break;
                default:
                    break;
            }
        }
    }

    private void moveTo(int x, int y){
        this.currentX = x;
        this.currentY = y;
    }

    private void lineTo(int x, int y){
        /*
        float variation = (y-this.currentY)/(float) (x-this.currentX);
        float b = (float) y - variation*x;
        
        // int l = Math.sqrt(Math.power(Math.abs(y-this.currentY),2)+Math.power(Math.abs(x-this.currentX),2));
        
        while (this.currentY != y){
            this.currentY = Math.round((float) this.currentX*variation + b);
            paint(this.currentX, this.currentY);
            this.currentX += 1;
        }
        */

        paint(this.currentX, this.currentY);
        System.out.printf("currentX = %d, currentY = %d, z == %d\n", this.currentX, this.currentY, this.z);
    }

    private void paint(int x, int y){
        if (world != null){
            Block block = this.world.getBlockAt(x, y, this.z);
            block.setType(pencil.getBlock().asMaterial());

            // voire plus tard pour les limites avec le thickness
        }
    }


    public String getStr(){
        return "{Context2D}";
    }
}
