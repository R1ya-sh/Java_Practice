import java.util.HashMap;
import java.util.Scanner;

public class Hash_Map {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        HashMap<Integer,String> sqn=new HashMap<>();
        System.out.println("Create HashMap!!");
        System.out.println("Enter count of total values: ");
        int count=sc.nextInt();
        System.out.println("Enter key and values: ");
        for(int i =0; i<=count; i++){
            String val=sc.nextLine();
            sqn.put(i,val);
        }
        System.out.println("Entered HashMap: ");
        for(int i=0;i<=count;i++){
            System.out.println(sqn.get(i));
        }
        sc.close();
    }
}
