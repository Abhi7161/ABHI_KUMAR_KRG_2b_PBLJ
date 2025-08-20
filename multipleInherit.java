import java.util.InputMismatchException;
import java.util.Scanner;

interface Animal {
    void eat();
}

interface Bird {
    void fly();
}

class Bat implements Animal, Bird {
    public void eat() {
        System.out.println("Bat eats insects.");
    }
    public void fly() {
        System.out.println("Bat can fly.");
    }
}

public class multipleInherit {
    public static void main(String[] args) {
        Bat bat = new Bat();
        bat.eat();
        bat.fly();
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        try {
            int number = scanner.nextInt();
            System.out.println("You entered: " + number);
        } catch (InputMismatchException e) {
            System.out.println("Oops! That's not an integer. Please try again.");
        }
        scanner.close();
    }
}