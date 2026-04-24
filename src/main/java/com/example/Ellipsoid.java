/*
* File: Ellipsoid.java
* Author: Tóth Gergely
* Copyright: 2026, Tóth Gergely
* Group: Szoft I/N
* Date: 2026-04-24
* Github: https://github.com/togethHUN/
* Licenc: MIT
*/


package com.example;

public class Ellipsoid {
    public static double calcVolume(double aAxis, double bAxis, double cAxis) {

        double volume = 4.0 / 3.0 * Math.PI * aAxis * bAxis * cAxis;

        return volume;
    }
}
