package College;

import java.util.*;

public class PostfixEvaluation {
        public static int evaluatePostfix(String expression) {
            Stack<Integer> stack = new Stack<>();

            for (int i = 0; i < expression.length(); i++) {
                char ch = expression.charAt(i);

                // Skip whitespace if present
                if (ch == ' ') {
                    continue;
                }

                // If the character is an operand (digit), push it to the stack
                if (Character.isDigit(ch)) {
                    stack.push(ch - '0');
                } else {
                    // Character is an operator: pop two elements
                    int val2 = stack.pop();
                    int val1 = stack.pop();

                    switch (ch) {
                        case '+':
                            stack.push(val1 + val2);
                            break;
                        case '-':
                            stack.push(val1 - val2);
                            break;
                        case '*':
                            stack.push(val1 * val2);
                            break;
                        case '/':
                            stack.push(val1 / val2);
                            break;
                        case '^':
                            stack.push((int) Math.pow(val1, val2));
                            break;
                        default:
                            throw new IllegalArgumentException("Invalid operator: " + ch);
                    }
                }
            }

            return stack.pop();
        }

        public static void main(String[] args) {
            // Test with the example provided in the assignment
            String input = "23*54*+9-";
            int result = evaluatePostfix(input);

            System.out.println("Input: " + input);
            System.out.println("Output: " + result);

            // Interactive input support:
            // Scanner scanner = new Scanner(System.in);
            // System.out.print("Enter postfix expression: ");
            // String userExpr = scanner.nextLine();
            // System.out.println("Result: " + evaluatePostfix(userExpr));
        }
    }
