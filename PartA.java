import java.util.ArrayList;
import java.util.Scanner;

public class PartA {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.println("Enter integers (type 'done' to finish):");

        while (true) {
            String input = sc.next();
            if (input.equalsIgnoreCase("done")) {
                break;
            }
            try {
                // String → int using parseInt
                int num = Integer.parseInt(input);

                // Autoboxing: int → Integer
                numbers.add(num);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input, try again.");
            }
        }

        int sum = 0;

        // Unboxing: Integer → int
        for (Integer n : numbers) {
            sum += n;  // n automatically unboxed to int
        }

        System.out.println("Sum of entered integers: " + sum);
        sc.close();
    }
}
