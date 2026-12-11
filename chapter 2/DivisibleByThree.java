import java.util.Scanner;
public class DivisibleByThree{
    public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    System.out.print("Enter an integer: ");
        int num = input.nextInt();
    if(num % 3 == 0){
        System.out.println(num + " is divisible by three");
    }
    else{
        System.out.println(num + " is not divisible by three");
    }
}
}
