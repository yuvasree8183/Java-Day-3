import java.util.*;
public class StringReverse {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        String reversed="";
        for(int i=s.length()-1;i>=0;i--)
            reversed=reversed+s.charAt(i);
            System.out.println("Reversed String is:"+reversed);
    } 
}
