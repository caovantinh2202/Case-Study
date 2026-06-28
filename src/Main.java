import controller.Controller;
import controller.RequestParser;
import model.Request;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        RequestParser parser = new RequestParser();
        Controller controller = new Controller();

        while (true) {
            System.out.print("Action: ");
            String input = scanner.nextLine().trim();
            if (input.equalsIgnoreCase("exit"))
                break;

            Request req = parser.parse(input);
            controller.handle(req);
        }
        scanner.close();
    }
}