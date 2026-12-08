package io.github.mamadoug172.mathplug.context;

public abstract class Context{

    private String type;

    public Context(String type){
        this.type = type;
    }

    public String getStr(){
        return this.type;
    }
}
