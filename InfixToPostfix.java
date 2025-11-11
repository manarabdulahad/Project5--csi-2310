import java.util.Scanner;
import java.util.Stack;

public class InfixToPostfix {

    // Method to return operator precedence
    private static int precedence(char op) {
        switch (op) {
            case '+':
            case '-':
                return 1;
            case '*':
            case '/':
                return 2;
        }
        return -1;
    }

    // Method to check if a character is an operator
    private static boolean isOperator(char c) {
        return (c == '+' || c == '-' || c == '*' || c == '/');
    }

    // Convert infix expression to postfix
    public static String infixToPostfix(String expression) {
        Stack<Character> stack = new Stack<>();
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < expression.length(); i++) {
            char c = expression.charAt(i);

            // Skip spaces
            if (c == ' ')
                continue;

            // If character is a letter or digit, add it to output
            if (Character.isLetterOrDigit(c)) {
                result.append(c);
            }
            // If character is '(', push it to stack
            else if (c == '(') {
                stack.push(c);
            }
            // If character is ')', pop until '(' is found
            else if (c == ')') {
                while (!stack.isEmpty() && stack.peek() != '(') {
                    result.append(stack.pop());
                }
                if (stack.isEmpty()) {
                    return "Error: Mismatched parentheses";
                }
                stack.pop(); // remove '('
            }
            // If character is an operator
            else if (isOperator(c)) {
                while (!stack.isEmpty() && precedence(stack.peek()) >= precedence(c)) {
                    result.append(stack.pop());
                }
                stack.push(c);
            }
            // If invalid character
            else {
                return "Error: Invalid character '" + c + "'";
            }
        }

        // Pop remaining operators
        while (!stack.isEmpty()) {
            if (stack.peek() == '(') {
                return "Error: Mismatched parentheses";
            }
            result.append(stack.pop());
        }

        return result.toString();
    }

    // Main method for user interaction
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("=== Infix to Postfix Translator ===");

        while (true) {
            System.out.print("\nEnter infix expression (or 'exit' to quit): ");
            String infix = input.nextLine();

            if (infix.equalsIgnoreCase("exit")) {
                System.out.println("Exiting program...");
                break;
            }

            String postfix = infixToPostfix(infix);
            System.out.println("Postfix: " + postfix);
        }

        input.close();
    }
}
