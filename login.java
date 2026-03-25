import java.util.Scanner;

public class login {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input from user
        System.out.print("Enter username: ");
        String username = sc.nextLine();
        System.out.print("Enter password: ");
        String password = sc.nextLine();

        if (username=="adesh") {
            if(password=="12345"){
                 System.out.println("Login Successful");
            }
            else{
                System.out.println("Wrong password");
            }
            else{
                System.out.println("User not found");
            }
           

        sc.close();
    }
    
}
}