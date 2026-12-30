import java.util.Scanner;

class animall{
    String category;
     void food_type(String food){
        System.out.println(food);
    }
}

class chhihuaa extends animall{
    public int t_c;
    void color(String clr){
        System.out.println("The color of this chhihua is: "+clr);
    }
   @Override
     void food_type(String f){
        System.out.println("Method overidden!!");
    }
}

public class Overriding{
    public static void main(String[] args){
        
        Scanner sc = new Scanner(System.in);
       // System.out.println("Enter type of food : ");
        //String t_f=sc.nextLine();
        System.out.println("Enter the color of chhihua : ");
        String cl = sc.nextLine();
        //System.out.println("Enter Category: ");
        //String ctg=sc.nextLine();
        
        chhihuaa ch=new chhihuaa();
         ch.color(cl);
        
        ch.food_type("c");
       

        sc.close();
    }
}
