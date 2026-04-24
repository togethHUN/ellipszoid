package com.example;

public class Ellipsoid {
    public static double calcVolume(double aAxis, double bAxis, double cAxis) {

        double volume = 4.0 / 3.0 * Math.PI * aAxis * bAxis * cAxis;

        return volume;
    }
}
