package multithreading_lab;

class MyRunnable implements Runnable {
    Thread t;

    MyRunnable() {
        t = new Thread(this);
        t.start();
    }

    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Runnable Thread: " + i);
        }
    }

    public static void main(String[] args) {
        new MyRunnable();
    }
}
