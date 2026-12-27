import java.util.Scanner;

public class Avg_Calc {
    public static void main(String[] args){
        //Store marks for three subjects and calculate the average.
        Scanner sc= new Scanner(System.in);

        System.out.println("Enter Marks of three subjects: ");
        double m1=sc.nextDouble();
        double m2=sc.nextDouble();
        double m3=sc.nextDouble();

        double avg = (m1+m2+m3)/3;
        System.out.println("Average of Marks "+m1+" "+m2+ " "+m3+" "+"is "+avg);
        sc.close();

    }
}
