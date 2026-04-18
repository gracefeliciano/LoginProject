import java.util.Scanner;

public class Login {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String username = "admin";
        String password = "1234";

        System.out.print("Enter username: ");
        String usernameInput = input.nextLine();

        System.out.print("Enter password: ");
        String passInput = input.nextLine();

    
        if (userInput.isEmpty() || passInput.isEmpty()) {
            System.out.println("Error: Fields cannot be empty!");
        }
        else if (userInput.equals(username) && passInput.equals(password)) {
            System.out.println("Login successful!");
        }
        else {
            System.out.println("Invalid username or password, please retry.");
        }

        input.close();
    }
}