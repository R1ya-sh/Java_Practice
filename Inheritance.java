import java.util.Scanner;

class animal{
    String category;
    void food_type(String food, String category){
        System.out.println("This animal of category "+category+" eats: "+food);
    }
}

class chhihua extends animal{
    void color(String clr){
        System.out.println("The color of this chhihua is: "+clr);
    }
}

public class Inheritance {
    public static void main(String[] args){
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter type of food : ");
        String t_f=sc.nextLine();
        System.out.println("Enter the color of chhihua : ");
        String cl = sc.nextLine();
        System.out.println("Enter Category: ");
        String ctg=sc.nextLine();
        
        chhihua ch=new chhihua();
        ch.food_type(t_f,ctg);
        ch.color(cl);

        sc.close();
    }
}
