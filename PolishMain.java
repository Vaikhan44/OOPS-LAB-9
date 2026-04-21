package multithreading_lab;

import java.util.Stack;

class ConvertThread extends Thread {
    String expr;
    Stack<String> stack = new Stack<>();

    ConvertThread(String expr) {
        this.expr = expr;
    }

    public void run() {
        for (int i = 0; i < expr.length(); i++) {
            char ch = expr.charAt(i);

            if (Character.isLetterOrDigit(ch)) {
                stack.push(ch + "");
            } else {
                String b = stack.pop();
                String a = stack.pop();
                String res = "(" + a + ch + b + ")";
                stack.push(res);
            }
        }

        System.out.println("Infix Expression: " + stack.pop());
    }
}

public class PolishMain {
    public static void main(String[] args) {
        String expr = "AB*CD/+";

        ConvertThread t1 = new ConvertThread(expr);
        ConvertThread t2 = new ConvertThread(expr);

        t1.start();
        t2.start();
    }
}