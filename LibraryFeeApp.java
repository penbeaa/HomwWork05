package librarySystem;
import java.util.Scanner;

public class LibraryFeeApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

       
        System.out.print("Enter number of late days: ");
        int lateDays = scanner.nextInt();
        scanner.nextLine();

   
        System.out.print("Enter type of book (regular/premium): ");
        String bookType = scanner.nextLine().trim().toLowerCase();

        
        LateFeeCalculator calculator = new LateFeeCalculator();
        double fee = LateFeeCalculator.calculateFee(lateDays, bookType);

      
        System.out.println("The late fee is: $" + fee);
        
        scanner.close();
    }
}
