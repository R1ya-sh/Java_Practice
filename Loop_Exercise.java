import java.util.Scanner;

public class Loop_Exercise {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
//Store a person's age and check whether they are at least 18.

        System.out.println("Enter name: ");
        String name=sc.nextLine();
        System.out.println("Enter age: ");
        int age = sc.nextInt();

        if(age>=18){
            System.out.println("Congratulations! "+name+". You are 18 or above.");
        }
        else
            System.out.println("Oops! "+name+". You are under 18.");
        sc.close();

    }
}
