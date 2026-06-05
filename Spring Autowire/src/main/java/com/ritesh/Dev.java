package com.ritesh;

public class Dev {

    private Computer comp;

    public Dev(){
        System.out.println("Dev Constructor");
    }
    public Dev(Computer comp) {
        this.comp = comp;
    }
    // Getter Setter for Computer
    public Computer getComp(){
        return comp;
    }
    public void setComp(Computer comp){
        this.comp = comp;
    }
    public void build(){
        System.out.println("Building a Beutiful project: ");
        comp.compile();
    }
}
