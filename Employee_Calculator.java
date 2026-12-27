import java.util.Scanner;

public class Employee_Calculator{
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Employee Name: ");
        String name = sc.nextLine();
        System.out.println("Enter basic salary: ");
        Double salary = sc.nextDouble();
        System.out.println("Enter bonus amount: ");
        Double bonus = sc.nextDouble();
        System.out.println("Enter deductions amount: ");
        Double deduction= sc.nextDouble();
        sc.close();

        Double Final_Salary = salary+bonus-deduction;
        System.out.println("Final In-hand salary of the Employee: "+name+" is "+Final_Salary);


    }
}