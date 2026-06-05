package com.ritesh;

public class Dev {
    private int age;
    private int salary;
    private Laptop laptop;

    public Dev(){
        System.out.println("Dev Constructor");
    }
    public Dev(Laptop laptop){
        this.laptop = laptop;
        System.out.println("Laptop Constructor");
    }
    public Dev(int age,int salary){
        this.age = age;
        this.salary = salary;
        System.out.println("dev Constructor");
    }
    // Getter and Setter Method for age
    public int getAge(){
        return age;
    }
    public void setAge(int age){
        this.age = age;
    }

    // Getter Method for salary
    public int getSalary(){
        return salary;
    }
    public void setSalary(int salary){
        this.salary = salary;
    }

    // Laptop Getter and Setter Methods
    public Laptop getLaptop(){
        return laptop;
    }
    public void setLaptop(Laptop laptop){
        this.laptop = laptop;
    }
    public void build(){
        System.out.println("Building a Beutiful project: ");
        laptop.compile();
    }
}
