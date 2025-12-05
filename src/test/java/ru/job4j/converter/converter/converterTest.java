package ru.job4j.converter.converter;

import ru.job4j.converter.Converter;

public class converterTest{

public static float rubleToEuro(float value) {
    return value / 70;
}

public static float rubleToDollar(float value) {
    return -1;
}

public static void main(String[] args) {
    float euro = Converter.rubleToEuro(140);
    System.out.println("140 rubles are " + euro + " euro.");
}
}
