package com.mycompany.fruit;

public class Fruit {

    String taste = "sweet";
    public String color;
    private int count;
    protected String type;
    public Fruit(String color, int count, String type) {
        this.color = color;
        this.count = count;
        this.type = type;
    }
    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }
    
    public String getTaste() {
        return taste;
    }
    
    public String getType() {
        return type;
    }
}
