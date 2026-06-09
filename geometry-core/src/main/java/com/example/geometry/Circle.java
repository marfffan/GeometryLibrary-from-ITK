package com.example.geometry;

public class Circle {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public double getArea() {
        return Math.PI * radius * radius;
    }

    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    // НОВЫЙ МЕТОД для версии 1.1.0
    public double getDiameter() {
        return 2 * radius;
    }

    public double getRadius() {
        return radius;
    }
}