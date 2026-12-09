package io.github.mamadoug172.mathplug.path;

public class PathCommand{

    private PathType type;
    private int toX;
    private int toY;

    public PathCommand(PathType type, int toX, int toY){
        this.type = type;
        this.toX = toX;
        this.toY = toY;
    }

    public PathType getType(){
        return this.type;
    }

    public int getToX(){
        return this.toX;
    }

    public int getToY(){
        return this.toY;
    }
}
