package  io.github.mamadoug172.mathplug.canvas;

import io.github.mamadoug172.mathplug.context2D.*;

public class Canvas{

    private int x;
    private int y;

    private int width;
    private int height;
    
    private Context context;

    public Canvas(int x, int y, int width, int height){
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.context = new Context2D(x, y, width, height); // 2D canvas
        context.fillRect(0, 0, width, height);
    }

    public Context getContext(){
        return this.context;
    }

    public void addEventListener(Event ev){
        // TODO
    }
}
