import java.util.Scanner;
public class Main{
  public static void main(String[]args){
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter array:");
    String input = sc.nextLine();
    String arr[] = input.split(" ");

    int even = 0;
    int odd = 0;

    for(int i=0 ; i<arr.length ; i++){
      int n = Integer.parseInt(arr[i]);
      if(n%2 == 0){
        even += 1;
      }
      else{
        odd += 1;
      }
    }
    System.out.println("even count:" + even);
    System.out.println("odd count:" + odd);
    sc.close();
  }
}