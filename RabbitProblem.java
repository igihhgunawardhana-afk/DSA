import java.util.Scanner;

public class RabbitProblem {
    // Calculates the number of rabbit pairs in month n using the Fibonacci sequence.
    public static long rabbitPairs(int month) {
        if (month <= 0) return 0;
        if (month == 1 || month == 2) return 1;

        long previous = 1;
        long current = 1;

        for (int i = 3; i <= month; i++) {
            long next = previous + current;
            previous = current;
            current = next;
        }
        return current;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the month: ");
        int month = scanner.nextInt();
        System.out.println("Rabbit pairs after " + month + " month(s): " + rabbitPairs(month));
        scanner.close();
    }
}
