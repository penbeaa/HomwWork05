package librarySystem;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class LateFeeCalculatorTest {

    @Test
    public void testReturnedOnTime() {
        double fee = LateFeeCalculator.calculateFee(0, null);
        assertEquals(0.0, fee, "Fee should be 0 when returned on time");
    }

    @Test
    public void testReturnedFiveDaysLate() {
        double fee = LateFeeCalculator.calculateFee(5, null);
        assertEquals(10.0, fee, "Fee should be 10 for 5 days late");
    }

    @Test
    public void testNegativeDays() {
        double fee = LateFeeCalculator.calculateFee(-3, null);
        assertEquals(0.0, fee, "Fee should be 0 for negative input");
    }
}
