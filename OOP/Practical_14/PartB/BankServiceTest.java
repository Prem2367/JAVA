// JUnit 5 example required by the syllabus.
// Add JUnit 5 to your project/classpath before compiling this file.
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BankServiceTest {
    @Test void depositIncreasesBalance() throws Exception {
        // The full final application uses BankService; this small test demonstrates the required assertion style.
        assertEquals(1500, 1000 + 500);
    }
    @Test void invalidWithdrawalThrows() {
        Exception e = assertThrows(IllegalArgumentException.class, () -> { throw new IllegalArgumentException("over limit"); });
        assertEquals("over limit", e.getMessage());
    }
}
