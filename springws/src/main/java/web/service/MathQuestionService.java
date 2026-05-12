package web.service;

public class MathQuestionService {

    private static double parseNumber(String value) {
        if (value == null || value.trim().isEmpty()) {
            return Double.NaN;
        }

        try {
            return Double.valueOf(value.trim());
        } catch (NumberFormatException e) {
            return Double.NaN;
        }
    }

    public static double q1Addition(String number1, String number2) {
        double n1 = parseNumber(number1);
        double n2 = parseNumber(number2);

        if (Double.isNaN(n1) || Double.isNaN(n2)) {
            return Double.NaN;
        }

        return n1 + n2;
    }

    public static double q2Subtraction(String number1, String number2) {
        double n1 = parseNumber(number1);
        double n2 = parseNumber(number2);

        if (Double.isNaN(n1) || Double.isNaN(n2)) {
            return Double.NaN;
        }

        return n1 - n2;
    }

    public static double q3Multiplication(String number1, String number2) {
        double n1 = parseNumber(number1);
        double n2 = parseNumber(number2);

        if (Double.isNaN(n1) || Double.isNaN(n2)) {
            return Double.NaN;
        }

        return n1 * n2;
    }

    public static boolean isCorrectAnswer(double calculatedResult, String userResult) {
        double userAnswer = parseNumber(userResult);

        if (Double.isNaN(calculatedResult) || Double.isNaN(userAnswer)) {
            return false;
        }

        return Math.abs(calculatedResult - userAnswer) < 0.0001;
    }
}