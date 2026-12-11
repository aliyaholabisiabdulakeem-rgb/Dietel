import java.util.Scanner;

public class comparingIntegers{
    public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    System.out.print("enter an integer: ");
        int num = input.nextInt();
        int square = num * num;
        if(num == 100 && square == 100){
            System.out.println("the number and the square of the number is equal to 100");
        }
//        if(num >= 100 && square >= 100){
//            System.out.println("the number and the square of the number is greater than or equal to 100");
//        }
//        if(num <= 100 && square <= 100){
//                    System.out.println("the number and the square of the number is less than or equal to 100");
//                }
        if(num != 100 && square != 100){
                    System.out.println("the number and the square of the number is not equal to 100");
                }
        if(num > 100 && square > 100){
                    System.out.println("the number and the square of the number is greater than to 100");
                }
        if(num < 100 && square < 100){
                    System.out.println("the number and the square of the number is less than to 100");
                }
}
}
