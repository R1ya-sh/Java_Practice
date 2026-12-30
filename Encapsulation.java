import java.util.Scanner;

class bank{
    private double balance=50000;
    public double final_amt(double amt){
        return amt+balance;
    }
}
public class Encapsulation {
    public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter deposit amount: ");
    double deposit=sc.nextDouble();
    bank b=new bank();
    double total_amt=b.final_amt(deposit);
    System.out.println("Total Amount: "+total_amt);
    sc.close();
    }
    }

