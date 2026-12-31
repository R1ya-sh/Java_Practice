package Problems;

import java.util.Scanner;

public class vowel_count {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter String: ");
        String st=sc.nextLine();
        String st_n=st.toLowerCase();
        int count=0;
         for (int i = 0; i < st_n.length(); i++) {
            char ch = st_n.charAt(i);

            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                count++;
            }
        }
        System.out.println("total Vowel count: "+count);
        sc.close();
        }
    }

