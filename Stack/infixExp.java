import java.util.*;

 class infixExp {
    public static void main(String[] args) {
        String str = "9-5+3*4/3"; // Example expression
        Stack<Integer> val = new Stack<>();
        Stack<Character> op = new Stack<>();

        // Loop to iterate over the string
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            // If the character is a digit, form the number (to handle multi-digit numbers)
            if (Character.isDigit(ch)) {
                int num = 0;
                // Handling multi-digit numbers
                while (i < str.length() && Character.isDigit(str.charAt(i))) {
                    num = num * 10 + (str.charAt(i) - '0');
                    i++;
                }
                i--; // Adjust for the increment after the loop
                val.push(num);
            } 
            else if (ch == '(') {
                // Push '(' to the operator stack
                op.push(ch);
            } 
            else if (ch == ')') {
                // Process until '(' is found
                while (!op.isEmpty() && op.peek() != '(') {
                    performOperation(val, op);
                }
                op.pop(); // Pop '(' from the stack
            } 
            else {
                // When an operator is encountered
                while (!op.isEmpty() && precedence(op.peek()) >= precedence(ch)) {
                    performOperation(val, op);
                }
                op.push(ch);
            }
        }

        // Process the remaining operators in the stack
        while (!op.isEmpty()) {
            performOperation(val, op);
        }

        // The result is the only remaining value in the stack
        System.out.println(val.peek());
    }

    // Helper function to define operator precedence
    public static int precedence(char op) {
        if (op == '+' || op == '-') {
            return 1; // Lower precedence
        }
        if (op == '*' || op == '/') {
            return 2; // Higher precedence
        }
        return 0; // Default precedence for other characters
    }

    // Helper function to perform the operation
    public static void performOperation(Stack<Integer> val, Stack<Character> op) {
        int v2 = val.pop();
        int v1 = val.pop();
        char operator = op.pop();

        if (operator == '+') val.push(v1 + v2);
        else if (operator == '-') val.push(v1 - v2);
        else if (operator == '*') val.push(v1 * v2);
        else if (operator == '/') val.push(v1 / v2);
    }
}
