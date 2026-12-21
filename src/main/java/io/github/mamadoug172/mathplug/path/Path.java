package io.github.mamadoug172.mathplug.path;

import java.util.ArrayList;

public class Path{

    private final ArrayList<PathCommand> paths;

    public Path(){
        this.paths = new ArrayList();
    }

    public void addPathCommand(PathCommand path){
        this.paths.add(path);
    }

    public int len(){
        return this.paths.size();
    }

    public ArrayList<PathCommand> getPathCommand(){
        return this.paths;
    }

    public PathCommand get(int i){
        return this.paths.get(i);
    }

    public void pop(){
        this.paths.removeLast();
    }

    public void clear(){
        this.paths.clear();
    }
}
