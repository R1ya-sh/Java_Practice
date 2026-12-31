package Problems;

import java.util.Scanner;

public class palindrome {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter String: ");
        String st=sc.nextLine();

        String rev="";
        for(int i=st.length()-1; i>=0; i--){
            rev+=st.charAt(i);
        }
        if(st.equalsIgnoreCase(rev)){
            System.out.println("Yes! This is a palindrome String!!");
        }
        else
            System.out.println("Oops! Not a palindrome!!");
sc.close();
    }
}
