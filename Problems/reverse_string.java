package Problems;

import java.util.Scanner;

public class reverse_string {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter String: ");
        String st=sc.nextLine();
        String st_new="";
        for(int i=st.length()-1;i>=0;i--){
            st_new+=st.charAt(i);

        }

        System.out.println("Reverse: "+st_new);
       
        sc.close();
    }
}
