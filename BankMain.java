package multithreading_lab;
class BankAccount {
    int balance = 600;

    synchronized void deposit(int amount) {
        balance += amount;
        System.out.println("Father deposits: " + amount + " Balance: " + balance);
        notify();
    }

    synchronized void withdraw(int amount) {
        while (balance < amount) {
            try {
                wait();
            } catch (InterruptedException e) {}
        }

        balance -= amount;
        System.out.println("Son withdraws: " + amount + " Balance: " + balance);
    }
}

class Father extends Thread {
    BankAccount acc;

    Father(BankAccount acc) {
        this.acc = acc;
    }

    public void run() {
        while (true) {
            if (acc.balance < 2000) {
                int amount = (int)(Math.random() * 200) + 1;
                acc.deposit(amount);
            }
        }
    }
}

class Son extends Thread {
    BankAccount acc;

    Son(BankAccount acc) {
        this.acc = acc;
    }

    public void run() {
        while (true) {
            if (acc.balance > 2000) {
                int amount = (int)(Math.random() * 150) + 1;
                acc.withdraw(amount);
            }
        }
    }
}

public class BankMain {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount();

        Father f = new Father(acc);
        Son s = new Son(acc);

        f.start();
        s.start();
    }
}