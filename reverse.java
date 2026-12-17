import java.util.Scanner;
public class Main{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the number:");
        int a = sc.nextInt();
        int reversed = 0 ; 

        while(a != 0){
            int digit = a % 10;
            reversed = reversed * 10 + digit ;
            a /= 10 ;
        }
        System.out.println(reversed);
    }
}