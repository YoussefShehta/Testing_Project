package banking;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class WhiteBoxTest {

    @Test
    void testDepositTrueBranch() {
        Account account = new Account("ACC-4001", 500.0, "Closed");
        boolean result = account.deposit(100.0);

        assertFalse(result);
        assertEquals(500.0, account.getBalance(), 0.001);
    }

    @Test
    void testDepositFalseBranch() {
        Account account = new Account("ACC-4002", 500.0, "Verified");
        boolean result = account.deposit(100.0);

        assertTrue(result);
        assertEquals(600.0, account.getBalance(), 0.001);
    }

    @Test
    void testWithdrawFirstIfTrueBranch() {
        Account account = new Account("ACC-5001", 500.0, "Suspended");
        boolean result = account.withdraw(100.0);

        assertFalse(result);
        assertEquals(500.0, account.getBalance(), 0.001);
    }

    @Test
    void testWithdrawSecondIfTrueBranch() {
        Account account = new Account("ACC-5002", 500.0, "Verified");
        boolean result = account.withdraw(600.0);

        assertFalse(result);
        assertEquals(500.0, account.getBalance(), 0.001);
    }

    @Test
    void testWithdrawAllFalseBranch() {
        Account account = new Account("ACC-5003", 500.0, "Verified");
        boolean result = account.withdraw(200.0);

        assertTrue(result);
        assertEquals(300.0, account.getBalance(), 0.001);
    }


    @Test
    void testDepositNegativeAmount() {
        Account account = new Account("ACC-4003", 500.0, "Verified");
        boolean result = account.deposit(-100.0);

        assertFalse(result);
        assertEquals(500.0, account.getBalance(), 0.001);
    }

    @Test
    void testWithdrawNegativeAmount() {
        Account account = new Account("ACC-5004", 500.0, "Verified");
        boolean result = account.withdraw(-100.0);

        assertFalse(result);
        assertEquals(500.0, account.getBalance(), 0.001);
    }
}