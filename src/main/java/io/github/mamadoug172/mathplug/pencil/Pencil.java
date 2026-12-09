package io.github.mamadoug172.mathplug.pencil;

import org.bukkit.block.*;

public class Pencil{
    
    private int thickness;
    private BlockType block;

    public Pencil(BlockType block, int thickness){
        this.block = block;
        this.thickness = thickness;
    }

    public Pencil(){
        this(BlockType.DIRT, 1);
    }

    public void setBlock(BlockType block){
        this.block = block;
    }

    public void setThickness(int thickness){
        this.thickness = thickness;
    }

    public BlockType getBlock(){
        return this.block;
    }

    public int getThickness(){
        return this.thickness;
    }
}
