package io.github.mamadoug172.mathplug.context;

public class Point2D{
    
    private Context2D ctx;
    private int x; // on met le point local ici
    private int y;

    public Point2D(Context2D ctx, int x, int y){
        this.ctx = ctx;
        this.x = x;
        this.y = y;
    }

    public int getGlobalX(){
        return ctx.getX() + this.x;
    }

    public int getGlobalY(){
        return ctx.getY() + this.y;
    }

    public int getLocalX(){
        return this.x;
    }

    public int getLocalY(){
        return this.y;
    }

    public void setLocalCoord(int x, int y){
        this.x = x;
        this.y = y;
    }

    public void setLocalY(int y){
        this.y = y;
    }

    public void setLocalX(int x){
        this.x = x;
    }

    public void setGlobalY(int y){
        this.y = y - ctx.getY();
    }

    public void setGlobalX(int x){
        this.x = x - ctx.getX();
    }

    public void addToX(int n){
        this.x += n;
    }

    public void addToY(int n){
        this.y += n;
    }
}
