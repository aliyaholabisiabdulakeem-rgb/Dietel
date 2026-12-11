import java.util.Scanner;
public class Multiples{
    public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    System.out.print("Enter first integer: ");
        int num1 = input.nextInt();
    System.out.print("Enter second integer: ");
        int num2 = input.nextInt();
        int trippled = num1 * 3;
        int doubled = num2 * 2;

    if(trippled % doubled == 0){
    System.out.printf("%d is a multiple of %d%n", trippled, doubled);
    }
    if(trippled % doubled != 0){
    System.out.printf("%d is not a multiple of %d%n", trippled, doubled);
    }
}
}
