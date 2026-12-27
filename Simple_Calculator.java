//Create two integer variables and print their sum, subtraction, multiplication and division.

import java.util.Scanner;

public class Simple_Calculator{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter two Integers such that the First Integer must be greater than the Second one!\n");

        System.out.println("Enter First Integer: ");
        int num1 = sc.nextInt();
        System.out.println("Enter Second Integer: ");
        int num2= sc.nextInt();
        
        System.out.println("Sum: "+(num1+num2));
        System.out.println("Substraction: "+(num1-num2));
        System.out.println("Multiplication: "+(num1*num2));
        System.out.println("Division: "+(num1/num2));

        sc.close();
    }
}