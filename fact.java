import java.util.Scanner;
public class Main{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number:");
        int n = sc.nextInt();
        int fact = n ;

        while ( n >1){
            n = n-1;
            fact = fact * n;
            
        }
        System.out.println(fact);
    }
}