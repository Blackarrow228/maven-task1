package com.geometry.utils;

import com.geometry.shapes.Circle;
import com.geometry.shapes.Rectangle;

public class UnitConverter {
    public static double convertMetersToCentimeters(double meters) {
        return meters * 100;
    }

    public static double convertCentimetersToMeters(double centimeters) {
        return centimeters / 100;
    }

    public static double getAreaInSquareMeters(Circle circle) {
        return convertCentimetersToMeters(circle.getArea());
    }

    public static double getAreaInSquareMeters(Rectangle rectangle) {
        return convertCentimetersToMeters(rectangle.getArea());
    }

    public static boolean compareAreas(Circle circle, Rectangle rectangle) {
        return Math.abs(circle.getArea() - rectangle.getArea()) < 0.001;
    }
}
