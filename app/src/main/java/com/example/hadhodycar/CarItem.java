package com.example.hadhodycar;

public class CarItem {
    private String color;
    private int old; // or use 'age'
    private String type;
    private int horsepower;


    public CarItem() { }

    public CarItem(String color, int old, String type, int horsepower) {
        this.color = color;
        this.old = old;
        this.type = type;
        this.horsepower = horsepower;

    }

    public String getColor() { return color; }
    public int getOld() { return old; }
    public String getType() { return type; }
    public int getHorsepower() { return horsepower; }



}

