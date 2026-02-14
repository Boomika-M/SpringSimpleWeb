package org.example;

public class Dev {
    private Computer comp;

    public Computer getComp() {
        return comp;
    }

    public void setComp(Computer comp) {
        this.comp = comp;
    }

    public Dev(){
        System.out.println("Dev class");
    }


    public void build(){
        comp.compile();
        System.out.println("working on some project");
    }
}
