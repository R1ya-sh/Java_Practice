import java.util.Scanner;

public class Collatz_Conjecture{
    public static void main(String[] args){
        System.out.println("The conjecture asks whether every positive integer eventually reaches 1.");
        
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter any Integer!");
        int num=sc.nextInt();

        while(num!=1&&num!=0){
        if(num%2==0){
            num/=2;
        }
        else{
            num=num*3;
            num+=1;
        }
        
    }
    if(num==1){
        System.out.println("YES!");
    }
    else
        System.out.println("NO!!");
        sc.close();
    }
}