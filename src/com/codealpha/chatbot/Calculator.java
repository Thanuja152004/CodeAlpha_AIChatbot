package com.codealpha.chatbot;

public class Calculator {

    public String calculate(String expression) {

        if (expression == null || expression.trim().isEmpty()) {
            return "Please enter a calculation. Example: 25 + 10";
        }

        String cleanedExpression = expression
                .toLowerCase()
                .replace("calculate", "")
                .replace("what is", "")
                .replace("answer", "")
                .replace("equals", "")
                .replace(" ", "")
                .trim();

        try {

            String operator = findOperator(cleanedExpression);

            if (operator == null) {
                return "Please use one of these operators: +, -, *, / or %";
            }

            int operatorIndex =
                    findOperatorIndex(cleanedExpression, operator);

            if (operatorIndex <= 0
                    || operatorIndex >= cleanedExpression.length() - 1) {

                return "Invalid calculation format. Example: 25 + 10";
            }

            double firstNumber = Double.parseDouble(
                    cleanedExpression.substring(0, operatorIndex));

            double secondNumber = Double.parseDouble(
                    cleanedExpression.substring(operatorIndex + 1));

            double result;

            switch (operator) {

                case "+":
                    result = firstNumber + secondNumber;
                    break;

                case "-":
                    result = firstNumber - secondNumber;
                    break;

                case "*":
                    result = firstNumber * secondNumber;
                    break;

                case "/":

                    if (secondNumber == 0) {
                        return "Division by zero is not allowed.";
                    }

                    result = firstNumber / secondNumber;
                    break;

                case "%":

                    if (secondNumber == 0) {
                        return "Division by zero is not allowed.";
                    }

                    result = firstNumber % secondNumber;
                    break;

                default:
                    return "Unsupported mathematical operator.";
            }

            return formatNumber(firstNumber)
                    + " "
                    + operator
                    + " "
                    + formatNumber(secondNumber)
                    + " = "
                    + formatNumber(result);

        } catch (NumberFormatException e) {

            return "Invalid numbers. Example: 25 + 10";

        } catch (Exception e) {

            return "Unable to complete the calculation.";
        }
    }

    private String findOperator(String expression) {

        if (expression.contains("+")) {
            return "+";
        }

        if (expression.indexOf("-", 1) != -1) {
            return "-";
        }

        if (expression.contains("*")) {
            return "*";
        }

        if (expression.contains("/")) {
            return "/";
        }

        if (expression.contains("%")) {
            return "%";
        }

        return null;
    }

    private int findOperatorIndex(
            String expression,
            String operator) {

        if (operator.equals("-")) {
            return expression.indexOf("-", 1);
        }

        return expression.indexOf(operator);
    }

    private String formatNumber(double number) {

        if (number == Math.floor(number)) {
            return String.valueOf((long) number);
        }

        return String.format("%.2f", number);
    }
}