package ru.job4j.calculator;

import static ru.job4j.math.MathFunction.*;

public class MathCalculator {
    public static double sumAndMultiply(double first, double second) {
        return sum(first, second)
                + multiply(first, second);
    }

    public static double sumDivideMinus(double first, double second){
        return divide(first,second) + minus(first, second);
    }

    public static double sumOver(double first, double second){
        return sumAndMultiply(first, second) + MathCalculator.sumDivideMinus(first, second);
    }

    public static void main(String[] args) {
        System.out.println("Результат расчета равен: " + sumAndMultiply(10, 20) + " " +  sumOver(10,20));
    }
}
