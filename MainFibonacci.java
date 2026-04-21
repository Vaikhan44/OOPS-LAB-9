package multithreading_lab;

class Fibonacci extends Thread {
    public void run() {
        int a = 1, b = 1;

        System.out.println("Fibonacci:");
        System.out.print(a + " " + b + " ");

        for (int i = 3; i <= 50; i++) {
            int c = a + b;
            System.out.print(c + " ");
            a = b;
            b = c;
        }

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {}
    }
}

class Prime extends Thread {
    public void run() {
        int count = 0, num = 2;

        System.out.println("\nPrime Numbers:");

        while (count < 25) {
            boolean isPrime = true;

            for (int i = 2; i <= num / 2; i++) {
                if (num % i == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                System.out.print(num + " ");
                count++;
            }
            num++;
        }
    }
}

public class MainFibonacci {
    public static void main(String[] args) {
        Fibonacci f = new Fibonacci();
        Prime p = new Prime();

        f.setPriority(8);
        p.setPriority(5);

        f.start();
        p.start();
    }
}