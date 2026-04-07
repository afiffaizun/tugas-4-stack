import java.util.Scanner;

class StackChar {
    private int top;
    private int capacity;
    private char[] data;

    public StackChar(int size) {
        capacity = size;
        top = -1;
        data = new char[capacity];
    }

    public void push(char value) {
        if (top < capacity - 1) data[++top] = value;
    }

    public char pop() {
        return data[top--];
    }

    public char peek() {
        return data[top];
    }

    public boolean isEmpty() {
        return top == -1;
    }
}

class StackDouble {
    private int top;
    private int capacity;
    private double[] data;

    public StackDouble(int size) {
        capacity = size;
        top = -1;
        data = new double[capacity];
    }

    public void push(double value) {
        if (top < capacity - 1) data[++top] = value;
    }

    public double pop() {
        return data[top--];
    }

    public boolean isEmpty() {
        return top == -1;
    }
}

public class tugas_4 {

    public static int precedence(char op) {
        if (op == '+' || op == '-') return 1;
        if (op == '*' || op == '/') return 2;
        if (op == '^') return 3;
        return 0;
    }

    public static boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/' || c == '^';
    }

    public static boolean isDigitOrDot(char c) {
        return Character.isDigit(c) || c == '.';
    }

    public static String infixToPostfix(String expr) {
        StackChar stack = new StackChar(expr.length() * 2);
        StringBuilder postfix = new StringBuilder();

        System.out.println("\n===== PROSES KONVERSI INFIX KE POSTFIX =====");

        char prev = ' ';

        for (int i = 0; i < expr.length(); i++) {
            char ch = expr.charAt(i);

            if (isDigitOrDot(ch)) {
                StringBuilder number = new StringBuilder();
                // Loop untuk membaca semua digit dan titik desimal berturut-turut
                while (i < expr.length() && isDigitOrDot(expr.charAt(i))) {
                    number.append(expr.charAt(i));
                    i++;
                }
                i--; // Mundur 1 step karena for-loop akan increment
                
                postfix.append(number).append(" ");
                System.out.println("Output angka: " + number);
                prev = number.charAt(number.length() - 1);
                continue;
            }

            if (ch == '(' && (Character.isDigit(prev) || prev == ')')) {
                while (!stack.isEmpty() && precedence(stack.peek()) >= precedence('*')) {
                    char popped = stack.pop();
                    postfix.append(popped).append(" ");
                    System.out.println("Pop " + popped + " karena implicit *");
                }
                stack.push('*');
                System.out.println("Push implicit * sebelum '('");
            }

            if (ch == '(') {
                stack.push(ch);
                System.out.println("Push '(' ke stack");
                prev = ch;
                continue;
            }

            if (ch == ')') {
                while (!stack.isEmpty() && stack.peek() != '(') {
                    char popped = stack.pop();
                    postfix.append(popped).append(" ");
                    System.out.println("Pop " + popped + " ke output");
                }
                if (!stack.isEmpty()) stack.pop();
                System.out.println("Pop '(' dari stack");
                prev = ch;
                continue;
            }

            if (isOperator(ch)) {
                while (!stack.isEmpty() && precedence(stack.peek()) >= precedence(ch)) {
                    char popped = stack.pop();
                    postfix.append(popped).append(" ");
                    System.out.println("Pop " + popped + " karena prioritas lebih tinggi/sama");
                }
                stack.push(ch);
                System.out.println("Push operator: " + ch);
                prev = ch;
                continue;
            }

            prev = ch;
        }

        while (!stack.isEmpty()) {
            char popped = stack.pop();
            postfix.append(popped).append(" ");
            System.out.println("Pop sisa " + popped + " ke output");
        }

        return postfix.toString().trim();
    }


    public static double evaluatePostfix(String postfix) {
        StackDouble stack = new StackDouble(100);

        System.out.println("\n===== PROSES EVALUASI POSTFIX =====");

        String[] tokens = postfix.split("\\s+");

        for (String token : tokens) {
            if (token.isEmpty()) continue;

            if (token.matches("-?\\d+(\\.\\d+)?")) {
                double num = Double.parseDouble(token);
                stack.push(num);
                System.out.println("Push angka: " + num);
            }


            else if (token.length() == 1 && isOperator(token.charAt(0))) {
                char op = token.charAt(0);
                double b = stack.pop();
                double a = stack.pop();

                System.out.println("Pop " + b + " dan " + a + " → Hitung: " + a + " " + op + " " + b);

                double result = 0;
                switch (op) {
                    case '+': result = a + b; break;
                    case '-': result = a - b; break;
                    case '*': result = a * b; break;
                    case '/': result = a / b; break;
                    case '^': result = Math.pow(a, b); break;
                }

                stack.push(result);
                System.out.println("Push hasil: " + result);
            }
        }

        return stack.pop();
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=================================================");
        System.out.println(" PROGRAM EKSPRESI ARITMATIKA");
        System.out.println("=================================================");

        System.out.print("Masukkan ekspresi infix (tanpa spasi): ");
        String expr = input.nextLine().trim();

        String postfix = infixToPostfix(expr);

        System.out.println("\nPostfix Expression : " + postfix);

        double hasil = evaluatePostfix(postfix);

        System.out.println("\n=================================================");
        System.out.println("HASIL AKHIR : " + hasil);
        System.out.println("=================================================");
    }
}