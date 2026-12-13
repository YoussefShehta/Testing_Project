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










    @Test
    void testValidWithdrawInVerifiedAccount() {
        Account account = new Account("ACC-2001", 500.0, "Verified");
        boolean result = account.withdraw(200.0);

        assertTrue(result, "Withdrawal should succeed for a Verified account with valid amount");
        assertEquals(300.0, account.getBalance(), 0.001, "Balance should decrease by the withdrawn amount");
    }

    @Test
    void testInvalidWithdrawWithBigNegative() {
        Account account = new Account("ACC-2002", 500.0, "Verified");
        boolean result = account.withdraw(-50.0);

        assertFalse(result, "Withdrawal of negative amount should fail");
        assertEquals(500.0, account.getBalance(), 0.001, "Balance should not change");
    }

    @Test
    void testInvalidWithdrawWithSmallNegative() {
        Account account = new Account("ACC-2003", 500.0, "Verified");
        boolean result = account.withdraw(-0.1);

        assertFalse(result, "Withdrawal of -0.1 should fail");
        assertEquals(500.0, account.getBalance(), 0.001, "Balance should not change");
    }

    @Test
    void testInvalidWithdrawWithZero() {
        Account account = new Account("ACC-2004", 500.0, "Verified");
        boolean result = account.withdraw(0.0);

        assertFalse(result, "Withdrawal of zero should fail");
        assertEquals(500.0, account.getBalance(), 0.001, "Balance should not change");
    }

    @Test
    void testValidWithdrawWithSmallPositive() {
        Account account = new Account("ACC-2005", 500.0, "Verified");
        boolean result = account.withdraw(0.1);

        assertTrue(result, "Withdrawal of 0.1 should succeed");
        assertEquals(499.9, account.getBalance(), 0.001, "Balance should decrease by 0.1");
    }

    @Test
    void testValidWithdrawJustBelowBalance() {
        Account account = new Account("ACC-2006", 500.0, "Verified");
        boolean result = account.withdraw(499.9);

        assertTrue(result, "Withdrawal of 499.9 from 500.0 balance should succeed");
        assertEquals(0.1, account.getBalance(), 0.001, "Balance should be 0.1");
    }

    @Test
    void testValidWithdrawExactBalance() {
        Account account = new Account("ACC-2007", 500.0, "Verified");
        boolean result = account.withdraw(500.0);

        assertTrue(result, "Withdrawal of exact balance should succeed");
        assertEquals(0.0, account.getBalance(), 0.001, "Balance should be 0.0");
    }

    @Test
    void testInvalidWithdrawJustAboveBalance() {
        Account account = new Account("ACC-2008", 500.0, "Verified");
        boolean result = account.withdraw(500.1);

        assertFalse(result, "Withdrawal exceeding balance should fail");
        assertEquals(500.0, account.getBalance(), 0.001, "Balance should not change");
    }

    @Test
    void testWithdrawInClosedAccount() {
        Account account = new Account("ACC-2009", 500.0, "Closed");
        boolean result = account.withdraw(200.0);

        assertFalse(result, "Withdrawal should fail for a Closed account");
        assertEquals(500.0, account.getBalance(), 0.001, "Balance should not change");
    }

    @Test
    void testWithdrawInSuspendedAccount() {
        Account account = new Account("ACC-2010", 500.0, "Suspended");
        boolean result = account.withdraw(200.0);

        assertFalse(result, "Withdrawal should fail for a Suspended account");
        assertEquals(500.0, account.getBalance(), 0.001, "Balance should not change");
    }

    @Test
    void testWithdrawInUnverifiedAccount() {
        Account account = new Account("ACC-2011", 500.0, "Unverified");
        boolean result = account.withdraw(200.0);

        assertFalse(result, "Withdrawal should fail for an Unverified account");
        assertEquals(500.0, account.getBalance(), 0.001, "Balance should not change");
    }
}