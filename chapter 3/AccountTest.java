import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AccountTest {
    @Test
    public void testNewAccountBalanceIsZero() {
        Account account = new Account("Aliyah", "1234");
        assertEquals(0, account.getBalance("1234"));
    }
