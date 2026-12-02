package io.github.mamadoug172.mathplug.context;

import io.github.mamadoug172.mamadoug172.pencil.Pencil;

public abstract class Context{

    private int x;
    private int y;
    private int width;
    private int height;
    private Pencil pencil;

    public Context(int x, int y, int width, int height, Pencil pencil){
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.pencil = pencil;
    }

    public abstract String getStr();
}
