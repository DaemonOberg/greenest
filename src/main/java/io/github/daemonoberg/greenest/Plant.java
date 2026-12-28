package io.github.daemonoberg.greenest;

public abstract class Plant implements LiquidRequirement {
    private int id;
    private String name;
    private double height;

    protected Plant(String name, double height) {
        this.name = name;
        this.height = height;
    }

    protected Plant(int id, String name, double height) {
        this.id = id;
        this.name = name;
        this.height = height;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getHeight() {
        return height;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setHeight(double height) {
        this.height = height;
    }
}
