package com.exemplo;

public class Conversor {

    public static double fahrenheitParaCelsius(double f) {
        return (f - 32) * 5 / 8;
    }

    public static double celsiusParaFahrenheit(double c) {
        return c * 9 / 5 + 32;
    }
}