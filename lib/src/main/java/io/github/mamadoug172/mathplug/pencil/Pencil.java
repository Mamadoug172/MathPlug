package io.github.mamadoug172.mathplug.pencil;

import org.bukkit.block.BlockType.*;

public class Pencil{
    
    private int thickness;
    private BlockType block;

    public Pencil(BlockType block, int thickness){
        this.block = block;
        this.thickness = thickness;
    }

    public Pencil(int red, int green, int blue, int alpha, int thickness){
        this(findBestSuitableBlock(red, green, blue, alpha), thickness);
    }

    public Pencil(int red, int green, int blue){
        this(red, green, blue, 0);
    }
    
    public Pencil(){
        this(0, 0, 0, 0);
    }

    private static BlockType findBestSuitableBlock(int red, int green, int blue, int alpha){
        return BlockType.DIRT;
    }
}
