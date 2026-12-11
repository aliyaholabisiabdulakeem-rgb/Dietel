import java.util.Scanner;
public class worldPopulationCalculator{
    public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    System.out.print("Enter population: ");
        long population = input.nextLong();
    System.out.print("Enter growth rate: ");
        double rate = input.nextDouble();

        long year1 = (long) (population + population * rate / 100);
        long year2 = (long) (year1 + year1 * rate / 100);
        long year3 = (long) (year2 + year2 * rate / 100);
        long year4 = (long) (year3 + year3 * rate / 100);
        long year5 = (long) (year4 + year4 * rate / 100);

System.out.printf("Year 1: %d%nYear 2: %d%nYear 3: %d%nYear 4: %d%nYear 5: %d%n", year1, year2, year3, year4, year5);
}
} 
