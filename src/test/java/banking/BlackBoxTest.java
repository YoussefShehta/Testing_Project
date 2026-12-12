package banking;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BlackBoxTest {

    @Test
    void testValidDepositInVerifiedAccount() {
        Account account = new Account("ACC-1001", 500.0, "Verified");
        boolean result = account.deposit(200.0);

        assertTrue(result, "Deposit should succeed for a Verified account with positive amount");
        assertEquals(700.0, account.getBalance(), 0.001, "Balance should increase by the deposited amount");
    }
    @Test
    void testInvalidDepositInVerifiedAccountWithZero() {
        Account account = new Account("ACC-1002", 500.0, "Verified");
        boolean result = account.deposit(0.0);

        assertFalse(result, "Deposit of zero should fail");
        assertEquals(500.0, account.getBalance(), 0.001, "Balance should not change");
    }
    @Test
    void testInvalidDepositInVerifiedAccountWithBigNegative() {
        Account account = new Account("ACC-1003", 500.0, "Verified");
        boolean result = account.deposit(-50.0);

        assertFalse(result, "Deposit of negative amount should fail");
        assertEquals(500.0, account.getBalance(), 0.001, "Balance should not change");
    }
    @Test
    void testInvalidDepositInVerifiedAccountWithSmallNegative() {
        Account account = new Account("ACC-1004", 500.0, "Verified");
        boolean result = account.deposit(-0.1);

        assertFalse(result, "Deposit of negative amount should fail");
        assertEquals(500.0, account.getBalance(), 0.001, "Balance should not change");
    }

    @Test
    void testValidDepositInVerifiedAccountWithSmallValidAmount() {
        Account account = new Account("ACC-1005", 500.0, "Verified");
        boolean result = account.deposit(0.1);

        assertTrue(result, "Deposit of small positive amount should succeeds");
        assertEquals(500.1, account.getBalance(), 0.001, "Balance should increase by 0.1");
    }


    @Test
    void testDepositInClosedAccount() {
        Account account = new Account("ACC-1006", 500.0, "Closed");
        boolean result = account.deposit(200.0);

        assertFalse(result, "Deposit should fail for a Closed account");
        assertEquals(500.0, account.getBalance(), 0.001, "Balance should not change");
    }

    @Test
    void testDepositInSuspendedAccount() {
        Account account = new Account("ACC-1007", 500.0, "Suspended");
        boolean result = account.deposit(200.0);

        assertFalse(result, "Deposit should fail for a Suspended account (View-only mode)");
        assertEquals(500.0, account.getBalance(), 0.001, "Balance should not change");
    }

    @Test
    void testDepositInUnverifiedAccount() {
        Account account = new Account("ACC-1008", 500.0, "Unverified");
        boolean result = account.deposit(200.0);

        assertFalse(result, "Deposit should fail for an Unverified account");
        assertEquals(500.0, account.getBalance(), 0.001, "Balance should not change");
    }
}