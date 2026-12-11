import java.util.Scanner;
public class GizaPyramid{
    public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    System.out.print("Enter the number of stones used: ");
        int stones = input.nextInt();
    System.out.print("Enter the average weight of each stone: ");
        int weight = input.nextInt();
    System.out.print("Enter the number of years it took to build it: ");
        int years = input.nextInt();

        int total = stones * weight;
        int perYear = total / years;
        int perDay = perYear / 365;
        int perHour = perDay / 24;
        int perMinute = perHour / 60; 
System.out.printf("Total: %d kg%nPer Year: %d%nPer Day: %d%nPer Hour: %d%nPerMinte: %d%n", total, perYear, perDay, perHour, perMinute);
}
}
