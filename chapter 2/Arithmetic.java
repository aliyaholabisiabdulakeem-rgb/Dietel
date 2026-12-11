import java.util.Scanner;

public class Arithmetic{
    public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    System.out.print("enter first integer: ");
        int n1 = input.nextInt();
    System.out.print("enter second number: ");
        int n2 = input.nextInt();
    System.out.printf("The square of %d is %d%n", n1, n1 * n1);
    System.out.printf("The square of %d is %d%n", n2, n2 * n2);
    System.out.printf("The sum of of the squares is %d%n", n1 * n1 + n2 * n2);
    System.out.printf("The difference of the squares is %d%n", n1 * n1 - n2 * n2);  
}
}
