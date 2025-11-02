package controller;
import javax.swing.*;
import model.Stack;

public class PrefixPostfixNotation {

    // METODO PARA VERIFICAR SI UN CARACTER ES OPERADOR
    private static boolean esOperador(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/' || c == '^';
    }

    // PRIORIDAD EN EXPRESION INFIJA
    private static int prioridadInfija(char op) {
        switch (op) {
            case '^': return 4;
            case '*': case '/': return 2;
            case '+': case '-': return 1;
            case '(': return 5;
            default: return 0;
        }
    }

    // PRIORIDAD EN PILA
    private static int prioridadPila(char op) {
        switch (op) {
            case '^': return 3;
            case '*': case '/': return 2;
            case '+': case '-': return 1;
            case '(': return 0;
            default: return 0;
        }
    }

    // OPERACION ENTRE DOS NUMEROS
    private static double operar(double a, char op, double b) {
        switch (op) {
            case '+': return a + b;
            case '-': return a - b;
            case '*': return a * b;
            case '/': return a / b;
            case '^': return Math.pow(a, b);
            default: return 0;
        }
    }

    // CONVERSION DE INFIJA A POSTFIJA
    public String convertToPostfix(String infix) throws Exception {
        Stack stack = new Stack();
        String postfix = "";

        for (int i = 0; i < infix.length(); i++) {
            char c = infix.charAt(i);

            if (Character.isLetterOrDigit(c)) {
                postfix += c;
            } else if (c == '(') {
                stack.push(c);
            } else if (c == ')') {
                while (!stack.isEmpty() && (char) stack.peek().getElement() != '(') {
                    postfix += (char) stack.pop();
                }
                stack.pop(); // ELIMINA '('
            } else if (esOperador(c)) {
                while (!stack.isEmpty() && prioridadPila((char) stack.peek().getElement()) >= prioridadInfija(c)) {
                    postfix += (char) stack.pop();
                }
                stack.push(c);
            }
        }

        while (!stack.isEmpty()) {
            postfix += (char) stack.pop();
        }

        return postfix;
    }

    // CONVERSION DE INFIJA A PREFIJA
    public String convertToPrefix(String infix) throws Exception {
        // INVERTIMOS LA EXPRESION
        String reversed = new StringBuilder(infix).reverse().toString();
        String swapped = "";

        // CAMBIAMOS LOS PARENTESIS
        for (char c : reversed.toCharArray()) {
            if (c == '(') swapped += ')';
            else if (c == ')') swapped += '(';
            else swapped += c;
        }

        // CONVERTIMOS A POSTFIJA USANDO EL MISMO METODO
        String postfix = convertToPostfix(swapped);

        // REVERTIMOS NUEVAMENTE PARA OBTENER PREFIJA
        return new StringBuilder(postfix).reverse().toString();
    }

    // EVALUACION PASO A PASO (RETORNA TEXTO PARA LA INTERFAZ)
    public String evaluatePostfixStepByStep(String postfix) throws Exception {
        Stack stack = new Stack();
        StringBuilder steps = new StringBuilder();

        for (int i = 0; i < postfix.length(); i++) {
            char c = postfix.charAt(i);

            if (Character.isDigit(c)) {
                stack.push((double) (c - '0'));
            } else if (Character.isLetter(c)) {
                // PEDIR VALORES DE VARIABLES POR PANTALLA
                String input = JOptionPane.showInputDialog("Enter value for " + c + ":");
                double value = Double.parseDouble(input);
                stack.push(value);
            } else if (esOperador(c)) {
                double b = (double) stack.pop();
                double a = (double) stack.pop();
                double result = operar(a, c, b);
                steps.append("STEP ").append(i + 1).append(": ").append(a)
                     .append(" ").append(c).append(" ").append(b)
                     .append(" = ").append(result).append("\n");
                stack.push(result);
            }
        }

        double finalResult = (double) stack.pop();
        steps.append("FINAL RESULT = ").append(finalResult);
        return steps.toString();
    }
}
