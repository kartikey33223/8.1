package web.service;

import org.junit.Assert;
import org.junit.Test;

public class TestMathQuestionService {

    @Test
    public void testQ1AdditionWithValidNumbers() {
        Assert.assertEquals(3.0, MathQuestionService.q1Addition("1", "2"), 0.0001);
    }

    @Test
    public void testQ1AdditionWithEmptyFirstNumber() {
        Assert.assertTrue(Double.isNaN(MathQuestionService.q1Addition("", "2")));
    }

    @Test
    public void testQ1AdditionWithInvalidText() {
        Assert.assertTrue(Double.isNaN(MathQuestionService.q1Addition("abc", "2")));
    }

    @Test
    public void testQ2SubtractionWithValidNumbers() {
        Assert.assertEquals(5.0, MathQuestionService.q2Subtraction("10", "5"), 0.0001);
    }

    @Test
    public void testQ2SubtractionWithEmptySecondNumber() {
        Assert.assertTrue(Double.isNaN(MathQuestionService.q2Subtraction("10", "")));
    }

    @Test
    public void testQ3MultiplicationWithValidNumbers() {
        Assert.assertEquals(42.0, MathQuestionService.q3Multiplication("6", "7"), 0.0001);
    }

    @Test
    public void testQ3MultiplicationWithNullValue() {
        Assert.assertTrue(Double.isNaN(MathQuestionService.q3Multiplication(null, "7")));
    }

    @Test
    public void testCorrectAnswerReturnsTrue() {
        Assert.assertTrue(MathQuestionService.isCorrectAnswer(42.0, "42"));
    }

    @Test
    public void testWrongAnswerReturnsFalse() {
        Assert.assertFalse(MathQuestionService.isCorrectAnswer(42.0, "41"));
    }

    @Test
    public void testEmptyUserAnswerReturnsFalse() {
        Assert.assertFalse(MathQuestionService.isCorrectAnswer(42.0, ""));
    }
}