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

    private Point2D currentPos;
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

        this.currentPos = new Point2D(this, 0, 0); // relative position (0, 0) correspond to the bottom left corner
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

    public Point2D getCurrentPos(){
        return this.currentPos;
    }

    public void removeLastPathCmd(){
        this.path.pop();
    }

    public int getLocalX(int x){ // par défaut on met la limite
        int localX = x - this.x;

        if (localX < 0 || localX >= this.height){
            return -1;
        }

        return localX;
    }

    public int getLocalX(int x, boolean limit){
        int localX = x - this.x;

        if (limit){
            if (localX < 0 || localX >= this.width){
                return -1;
            }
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

    public int getLocalY(int y, boolean limit){
        int localY = y - this.y;

        if (limit){
            if (localY < 0 || localY >= this.width){
                return -1;
            }
        }
        return localY;
    }

    public int getGlobalX(int x){
        return this.x + x;
    }

    public int getGlobalY(int y){
        return this.y + y;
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
        this.currentPos.setLocalCoord(x, y);
    }

    private void lineTo(int x, int y){
        
        x = this.getGlobalX(x);
        y = this.getGlobalY(y);

        int currentX = this.currentPos.getGlobalX();
        int currentY = this.currentPos.getGlobalY();

        float variation = (y-currentY)/(float) (x-currentX);
        float b = (float) y - variation*x;
        
        while (currentY != y || currentX != x){
            currentY = Math.round((float) currentX*variation + b);
            paint(currentX, currentY);
            currentX += 1; 
        }

        paint(currentX, currentY);
        this.currentPos.setGlobalX(currentX);
        this.currentPos.setGlobalY(currentY);
        
        // debug : System.out.printf("currentX = %d, currentY = %d, z == %d\n", this.currentX, this.currentY, this.z);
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
