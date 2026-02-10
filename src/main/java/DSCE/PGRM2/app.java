package DSCE.PGRM2;

public class app {
	
    public static String validate(String username, String password) {
        if ("admin".equals(username) && "admin123".equals(password)) {
            return "Login Successful";
        } else {
            return "Login Failed";
        }
    }

    public static void main(String[] args) {
        // Example usage
        System.out.println(validate("admin", "admin123"));   // Login Successful
        System.out.println(validate("wronguser", "admin123")); // Login Failed
    }
}