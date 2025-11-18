package com.example.hadhodycar;

public class Car {

    private String color;
    private int old; // or use 'age'
    private String type;
    private int horsepower;

    public Car() {
        // Needed for Firebase
    }

    public Car(String color, int old, String type, int horsepower) {
        this.color = color;
        this.old = old;
        this.type = type;
        this.horsepower = horsepower;
    }

    // Getters and setters
    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public int getOld() { return old; }
    public void setOld(int old) { this.old = old; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public int getHorsepower() { return horsepower; }
    public void setHorsepower(int horsepower) { this.horsepower = horsepower; }
}
