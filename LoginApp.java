import java.util.Scanner;
public class LoginApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        
        System.out.print("Enter password: ");
        String password = scanner.nextLine();
        
        if (authenticate(username, password)) {
            System.out.println("Login successful!");
        } else {
            System.out.println("Invalid username or password.");
        }
        
        scanner.close();
    }
    
    private static boolean authenticate(String username, String password) {
        // In a real application, you would check the credentials against a database
        return "admin".equals(username) && "password123".equals(password);
    }
}