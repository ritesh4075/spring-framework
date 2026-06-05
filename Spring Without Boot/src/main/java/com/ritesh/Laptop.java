package com.ritesh;

public class Laptop {

    // Constructor called when Spring creates Laptop bean
    public Laptop() {
        System.out.println("Laptop Constructor");
    }

    public void compile() {
        System.out.println("Compiling...");
    }
}