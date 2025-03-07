import java.util.ArrayList;
import java.util.Scanner;

public class MainClass {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int hasFunction = scanner.nextInt();
        scanner.nextLine();
        if (hasFunction == 0) {
            String input = scanner.nextLine();
            String output = Evaluator.evaluate(input);
            System.out.println(output);
        } else {
            ArrayList<String> functions = new ArrayList<>();
            for (int i = 0; i < 3; i++) {
                functions.add(scanner.nextLine());
            }
            String input = scanner.nextLine();
            String output = Evaluator.evaluate(input, functions);
            System.out.println(output);
        }
    }
}
