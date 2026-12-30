import java.util.Scanner;

public class Methods{
    /*static void temp(String g){
        System.out.println("Enter String in method is this! "+g);
    }

    public static void main(String[] args){
        temp("Hello");
    }*/

     static int sum(int a, int b){
        System.out.println("Enter numbers are: "+a+" and "+b);
        return a+b;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter two integers: ");
        int a=sc.nextInt();
        int b=sc.nextInt();
         int addition=sum(a,b);
        System.out.println("The sum of the entered numbers is : "+addition);
        sc.close();
    }


}