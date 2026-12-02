package io.github.mamadoug172.mathplug.context;

public class Context2D extends Context{
    public Context2D(int x, int y, int width, int height, Pencil pencil){
        super(x, y, width, height, pencil);
    }

    // il faut que dans le context les x, y soit relatif donc on met à 0 même si la pos est en x = 5000 ...
    public fillRect(int x1, int y1, int x2, int y2){
        
    }
}
