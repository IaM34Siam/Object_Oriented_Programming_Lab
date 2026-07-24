package com.mycompany.mango;


import com.mycompany.fruit.Fruit;

public class Mango extends Fruit {
    
    private int mangoCount;

    
    public Mango(String color, int count, String type, int mangoCount) {
        super(color, count, type);
        this.mangoCount = mangoCount;
    }

    
    public int getMangoCount() {
        return mangoCount;
    }

    public void setMangoCount(int mangoCount) {
        this.mangoCount = mangoCount;
    }

    
    public String describe() {
        return "Mango of color " + color + " with " + mangoCount + " count.";
    }
}
