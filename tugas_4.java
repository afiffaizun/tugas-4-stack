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
        data[++top] = value;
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
        data[++top] = value;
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


    public static String infixToPostfix(String expr) {
        StackChar stack = new StackChar(expr.length());
        StringBuilder postfix = new StringBuilder();

        System.out.println("\n===== PROSES KONVERSI INFIX KE POSTFIX =====");

        for (int i = 0; i < expr.length(); i++) {
            char ch = expr.charAt(i);

            if (Character.isDigit(ch)) {
                postfix.append(ch);
                System.out.println("Output angka: " + ch);
            }
            else if (ch == '(') {
                stack.push(ch);
                System.out.println("Push '(' ke stack");
            }
            else if (ch == ')') {
                while (!stack.isEmpty() && stack.peek() != '(') {
                    char popped = stack.pop();
                    postfix.append(popped);
                    System.out.println("Pop " + popped + " ke output");
                }
                stack.pop(); // Menghapus '('
                System.out.println("Pop '(' dari stack");
            }
            else if (isOperator(ch)) {
                while (!stack.isEmpty() &&
                        precedence(stack.peek()) >= precedence(ch)) {
                    char popped = stack.pop();
                    postfix.append(popped);
                    System.out.println("Pop " + popped + " karena prioritas lebih tinggi/sama");
                }
                stack.push(ch);
                System.out.println("Push operator: " + ch);
            }
        }

        while (!stack.isEmpty()) {
            char popped = stack.pop();
            postfix.append(popped);
            System.out.println("Pop sisa " + popped + " ke output");
        }

        return postfix.toString();
    }

    public static double evaluatePostfix(String postfix) {
        StackDouble stack = new StackDouble(postfix.length());

        System.out.println("\n===== PROSES EVALUASI POSTFIX =====");

        for (int i = 0; i < postfix.length(); i++) {
            char ch = postfix.charAt(i);

            if (Character.isDigit(ch)) {
                stack.push(ch - '0');
                System.out.println("Push angka: " + ch);
            }
            else if (isOperator(ch)) {
                double b = stack.pop();
                double a = stack.pop();

                System.out.println("Pop " + b + " dan " + a +
                        " → Hitung: " + a + " " + ch + " " + b);

                double result = 0;

                switch (ch) {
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
        String expr = input.nextLine();

        String postfix = infixToPostfix(expr);

        System.out.println("\nPostfix Expression : " + postfix);

        double hasil = evaluatePostfix(postfix);

        System.out.println("\n=================================================");
        System.out.println("HASIL AKHIR : " + hasil);
        System.out.println("=================================================");
    }
}