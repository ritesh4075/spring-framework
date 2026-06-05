package com.ritesh;

class Laptop implements Computer{

    // Constructor called when Spring creates Laptop bean
    public Laptop() {
        System.out.println("Laptop Constructor");
    }

    public void compile() {
        System.out.println("Compiling with Laptop");
    }
}