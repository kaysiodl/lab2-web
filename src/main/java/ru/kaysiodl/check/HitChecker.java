package ru.kaysiodl.check;

public class HitChecker {
    private static final double MAX_VALUE = 3.0;
    private static final double MIN_VALUE = -5.0;

    public static boolean checkHit(double x, double y, double r) throws Exception {
        if (!validateRange(y)){
            throw new Exception("Значение y должно быть от -5 до 3!");
        }
        return ((x * x + y * y <= (r * r / 4)) && x >= 0 && y <= 0) || // sector
                (x <= 0 && x >= -r && y <= 0 && y >= -r) || //square
                ((y <= -x + r) && x >= 0 && y >= 0); //triangle
    }

    public static boolean validateRange(Double value) {
        return value >= MIN_VALUE && value <= MAX_VALUE;
    }
}
