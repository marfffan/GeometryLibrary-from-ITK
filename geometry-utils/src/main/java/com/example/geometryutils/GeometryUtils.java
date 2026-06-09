package com.example.geometryutils;

import com.example.geometry.Circle;
import com.example.geometry.Rectangle;

public class GeometryUtils {

    // Конвертация сантиметров в метры
    public static double cmToMeters(double cm) {
        return cm / 100;
    }

    // Конвертация метров в сантиметры
    public static double metersToCm(double meters) {
        return meters * 100;
    }

    // Сравнение площади круга и прямоугольника
    public static boolean isCircleAreaEqualToRectangleArea(Circle circle, Rectangle rectangle) {
        return Math.abs(circle.getArea() - rectangle.getArea()) < 1e-9;
    }

    // Вывод информации о фигуре
    public static void printShapeInfo(Object shape) {
        if (shape instanceof Circle) {
            Circle c = (Circle) shape;
            System.out.println("Круг: радиус=" + c.getRadius() + ", площадь=" + c.getArea());
        } else if (shape instanceof Rectangle) {
            Rectangle r = (Rectangle) shape;
            System.out.println("Прямоугольник: " + r.getWidth() + "x" + r.getHeight() +
                    ", площадь=" + r.getArea());
        }
    }
}