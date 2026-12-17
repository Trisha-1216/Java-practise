import java.util.Scanner;
public class Main{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number:");
        int num = sc.nextInt();

        if(num > 0){
            System.out.println(num + " is positive ");
        }
        else if(num < 0){
            System.out.println(num + " is negative");
        }
        else{
            System.out.println(num);
        }
    }
}