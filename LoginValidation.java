import java.util.Scanner;

public class LoginValidation {
    public static void main(String [] args){

        Scanner sc=new Scanner(System.in);

        String system_username="admin";
        String system_password="admin123";
        System.out.println("Enter username: ");
        String username=sc.nextLine();

        System.out.println("Enter password: ");
        String password=sc.nextLine();

        if(system_username.equals(username)&&system_password.equals(password)){
            System.out.println("Login Successful! \nAdmin is logged in!!");
        }
        else
            System.out.println("Denied! \nUsername or Password is Invallid!!");

        sc.close();
    }
}
