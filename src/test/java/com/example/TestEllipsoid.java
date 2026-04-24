/*
* File: TestEllipsoid.java
* Author: Tóth Gergely
* Copyright: 2026, Tóth Gergely
* Group: Szoft I/N
* Date: 2026-04-24
* Github: https://github.com/togethHUN/
* Licenc: MIT
*/



package com.example;
import org.testng.annotations.Test;
import org.testng.Assert;
public class TestEllipsoid {
    @Test
    public void testCalcVolume_10_10_10() {
        double expected = 4188.79;
        double actual = Ellipsoid.calcVolume(10, 10, 10);
        Assert.assertEquals(actual, expected, 0.1);
    }
    public void testCalcVolume_12_15_18() {
        double expected = 13571.68;
        double actual = Ellipsoid.calcVolume(12, 15, 18);
        Assert.assertEquals(actual, expected, 0.1);
    }
    public void testCalcVolume_00001_8_5() {
        double expected = 0.01675516;
        double actual = Ellipsoid.calcVolume(0.0001, 8, 5);
        Assert.assertEquals(actual, expected, 0.1);
    } 
    public void testCalcVolume_1000000_8_5() {
        double expected = 1.67551;
        double actual = Ellipsoid.calcVolume(1000000, 8, 5);
        Assert.assertEquals(actual, expected, 0.1);
    }  
    public void testCalcVolume_0_2_16() {
    
        String expected = "Hibás!"; 
        double actualResult = Ellipsoid.calcVolume(0, 2, 16);
        String actual = String.valueOf(actualResult);
        Assert.assertEquals(expected, actual);
    }   
    public void testCalcVolume_minus23_2_16() {

        String expected = "Hibás!";
        double actualResult = Ellipsoid.calcVolume(-23, 2, 16);
        String actual = String.valueOf(actualResult);
        Assert.assertEquals(expected, actual);
    }

}
    
    

