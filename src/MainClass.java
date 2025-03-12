import java.util.ArrayList;
import java.util.Scanner;

public class MainClass {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> ordinaryFunctions = new ArrayList<>();
        int n = scanner.nextInt();
        scanner.nextLine();
        for (int i = 0; i < n; i++) {
            ordinaryFunctions.add(scanner.nextLine());
        }
        ArrayList<String> recurrenceFunctions = new ArrayList<>();
        int m = scanner.nextInt();
        scanner.nextLine();
        for (int i = 0; i < 3 * m; i++) {
            recurrenceFunctions.add(scanner.nextLine());
        }
        String input = scanner.nextLine();
        String output = Evaluator.evaluate(input, ordinaryFunctions, recurrenceFunctions);
        System.out.println(output);
    }
}
