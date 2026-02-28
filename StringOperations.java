import java.util.*;
class StringOperations{
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a String:");
        String s1=sc.nextLine();
        String s2=sc.nextLine();
        System.out.println("Length of the String:"+s1.length());
         System.out.println("Length of the String:"+s2.length());
        System.out.println("String in upper case:"+s1.toUpperCase());
        System.out.println("String in lower case:"+s1.toLowerCase());
        System.out.println("Character at position 5:"+s1.charAt(5));
        System.out.println("String 1 equals String 2:"+s1.equals(s2));
        System.out.println("String 1 equals(ignore case) String 2:"+s1.equalsIgnoreCase(s2));
        System.out.println("String 1 compared to String 2:"+s1.compareTo(s2));
        System.out.println("Index of a in String 1:"+s1.indexOf('a'));
        System.out.println("Substring in String 1:"+s1.substring(5));
        System.out.println("Substring in String 1:"+s1.substring(5,9));
        System.out.println("String 2 contains Welcome:"+s2.contains("Welcome"));
        System.out.println("String 1 starts with java:"+s1.startsWith("Java"));
        System.out.println("String 1 ends with mming:"+s1.endsWith("mming"));
        System.out.println("Last index of a in String 1:"+s1.lastIndexOf('a'));
    }
}