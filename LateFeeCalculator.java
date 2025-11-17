package librarySystem;

public final class LateFeeCalculator {

    private static final double REGULAR_RATE = 2.0;
    private static final double PREMIUM_RATE = 5.0;

 
    LateFeeCalculator() {}

    
    public static double calculateFee(int lateDays, String bookType) {

       
        if (lateDays <= 0) {
            return 0.0;
        }

        
        double rate;
        if (bookType != null && bookType.equalsIgnoreCase("premium")) {
            rate = PREMIUM_RATE;
        } else {
            rate = REGULAR_RATE;  
        }

        return lateDays * rate;
    }
}
