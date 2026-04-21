package multithreading_lab;

import java.util.Random;
import java.util.Scanner;

class Player extends Thread {
    int randomNumber;
    String name;

    Player(String name) {
        this.name = name;
    }

    public void run() {
        Scanner sc = new Scanner(System.in);
        System.out.println(name + " enter any number:");
        sc.nextInt(); // just for engagement

        Random r = new Random();
        randomNumber = r.nextInt(100);

        System.out.println(name + " got random number: " + randomNumber);
    }
}

public class Game {
    public static void main(String[] args) throws InterruptedException {
        Player p1 = new Player("Player 1");
        Player p2 = new Player("Player 2");

        p1.start();
        p2.start();

        p1.join();
        p2.join();

        if (p1.randomNumber > p2.randomNumber) {
            System.out.println("Player 1 wins! Points: " + (p1.randomNumber - p2.randomNumber));
        } else {
            System.out.println("Player 2 wins! Points: " + (p2.randomNumber - p1.randomNumber));
        }
    }
}