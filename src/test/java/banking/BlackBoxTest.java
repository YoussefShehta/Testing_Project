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


// ======================== TRANSFER BLACK-BOX TESTS ========================

    @Test
    void testValidTransferBetweenVerifiedAccounts() {
        Account source = new Account("ACC-3001", 500.0, "Verified");
        Account target = new Account("ACC-3002", 200.0, "Verified");

        boolean result = source.transfer(target, 150.0, 1000.0);

        assertTrue(result, "Transfer should succeed");
        assertEquals(350.0, source.getBalance(), 0.001, "Source balance should decrease");
        assertEquals(350.0, target.getBalance(), 0.001, "Target balance should increase");
    }

    @Test
    void testInvalidTransferNegativeAmount() {
        Account source = new Account("ACC-3003", 500.0, "Verified");
        Account target = new Account("ACC-3004", 200.0, "Verified");

        boolean result = source.transfer(target, -50.0, 1000.0);

        assertFalse(result, "Negative transfer should fail");
        assertEquals(500.0, source.getBalance(), 0.001, "Source balance should not change");
        assertEquals(200.0, target.getBalance(), 0.001, "Target balance should not change");
    }

    @Test
    void testInvalidTransferJustBelowZero() {
        Account source = new Account("ACC-3005", 500.0, "Verified");
        Account target = new Account("ACC-3006", 200.0, "Verified");

        boolean result = source.transfer(target, -0.1, 1000.0);

        assertFalse(result, "Transfer of -0.1 should fail");
        assertEquals(500.0, source.getBalance(), 0.001, "Source balance should not change");
        assertEquals(200.0, target.getBalance(), 0.001, "Target balance should not change");
    }

    @Test
    void testInvalidTransferZeroAmount() {
        Account source = new Account("ACC-3007", 500.0, "Verified");
        Account target = new Account("ACC-3008", 200.0, "Verified");

        boolean result = source.transfer(target, 0.0, 1000.0);

        assertFalse(result, "Transfer of zero should fail");
        assertEquals(500.0, source.getBalance(), 0.001, "Source balance should not change");
        assertEquals(200.0, target.getBalance(), 0.001, "Target balance should not change");
    }

    @Test
    void testValidTransferSmallPositiveAmount() {
        Account source = new Account("ACC-3009", 500.0, "Verified");
        Account target = new Account("ACC-3010", 200.0, "Verified");

        boolean result = source.transfer(target, 0.1, 1000.0);

        assertTrue(result, "Transfer of 0.1 should succeed");
        assertEquals(499.9, source.getBalance(), 0.001, "Source balance should decrease by 0.1");
        assertEquals(200.1, target.getBalance(), 0.001, "Target balance should increase by 0.1");
    }

    @Test
    void testValidTransferAtDailyLimit() {
        Account source = new Account("ACC-3011", 1500.0, "Verified");
        Account target = new Account("ACC-3012", 200.0, "Verified");

        boolean result = source.transfer(target, 1000.0, 1000.0);

        assertTrue(result, "Transfer equal to daily limit (1000.0) should succeed");
        assertEquals(500.0, source.getBalance(), 0.001, "Source balance should be 500.0");
        assertEquals(1200.0, target.getBalance(), 0.001, "Target balance should be 1200.0");
    }

    @Test
    void testInvalidTransferAboveDailyLimit() {
        Account source = new Account("ACC-3013", 1500.0, "Verified");
        Account target = new Account("ACC-3014", 200.0, "Verified");

        boolean result = source.transfer(target, 1000.1, 1000.0);

        assertFalse(result, "Transfer above daily limit (1000.0) should fail");
        assertEquals(1500.0, source.getBalance(), 0.001, "Source balance should not change");
        assertEquals(200.0, target.getBalance(), 0.001, "Target balance should not change");
    }

    @Test
    void testValidTransferExactSourceBalance() {
        Account source = new Account("ACC-3015", 500.0, "Verified");
        Account target = new Account("ACC-3016", 200.0, "Verified");

        boolean result = source.transfer(target, 500.0, 1000.0);

        assertTrue(result, "Transfer of exact balance within limit should succeed");
        assertEquals(0.0, source.getBalance(), 0.001, "Source balance should be 0.0");
        assertEquals(700.0, target.getBalance(), 0.001, "Target balance should be 700.0");
    }

    @Test
    void testInvalidTransferExceedingBalance() {
        Account source = new Account("ACC-3017", 500.0, "Verified");
        Account target = new Account("ACC-3018", 200.0, "Verified");

        boolean result = source.transfer(target, 500.1, 1000.0);

        assertFalse(result, "Transfer exceeding balance should fail");
        assertEquals(500.0, source.getBalance(), 0.001, "Source balance should not change");
        assertEquals(200.0, target.getBalance(), 0.001, "Target balance should not change");
    }

    @Test
    void testTransferFromUnverifiedSourceAccount() {
        Account source = new Account("ACC-3019", 500.0, "Unverified");
        Account target = new Account("ACC-3020", 200.0, "Verified");

        boolean result = source.transfer(target, 100.0, 1000.0);

        assertFalse(result, "Transfer from Unverified account should fail");
        assertEquals(500.0, source.getBalance(), 0.001, "Source balance should not change");
        assertEquals(200.0, target.getBalance(), 0.001, "Target balance should not change");
    }

    @Test
    void testTransferFromSuspendedSourceAccount() {
        Account source = new Account("ACC-3021", 500.0, "Suspended");
        Account target = new Account("ACC-3022", 200.0, "Verified");

        boolean result = source.transfer(target, 100.0, 1000.0);

        assertFalse(result, "Transfer from Suspended account should fail");
        assertEquals(500.0, source.getBalance(), 0.001, "Source balance should not change");
        assertEquals(200.0, target.getBalance(), 0.001, "Target balance should not change");
    }

    @Test
    void testTransferFromClosedSourceAccount() {
        Account source = new Account("ACC-3023", 500.0, "Closed");
        Account target = new Account("ACC-3024", 200.0, "Verified");

        boolean result = source.transfer(target, 100.0, 1000.0);

        assertFalse(result, "Transfer from Closed account should fail");
        assertEquals(500.0, source.getBalance(), 0.001, "Source balance should not change");
        assertEquals(200.0, target.getBalance(), 0.001, "Target balance should not change");
    }

    @Test
    void testTransferToClosedTargetAccount() {
        Account source = new Account("ACC-3025", 500.0, "Verified");
        Account target = new Account("ACC-3026", 200.0, "Closed");

        boolean result = source.transfer(target, 100.0, 1000.0);

        assertFalse(result, "Transfer to Closed account should fail");
        assertEquals(500.0, source.getBalance(), 0.001, "Source balance should not change");
        assertEquals(200.0, target.getBalance(), 0.001, "Target balance should not change");
    }

    @Test
    void testTransferToSuspendedTargetAccount() {
        Account source = new Account("ACC-3027", 500.0, "Verified");
        Account target = new Account("ACC-3028", 200.0, "Suspended");

        boolean result = source.transfer(target, 100.0, 1000.0);

        assertFalse(result, "Transfer to Suspended account should fail (View-only spec)");
        assertEquals(500.0, source.getBalance(), 0.001, "Source balance should not change");
        assertEquals(200.0, target.getBalance(), 0.001, "Target balance should not change");
    }

    @Test
    void testTransferToSameAccount() {
        Account source = new Account("ACC-3029", 500.0, "Verified");

        boolean result = source.transfer(source, 100.0, 1000.0);

        assertFalse(result, "Self-transfer should fail");
        assertEquals(500.0, source.getBalance(), 0.001, "Balance should not change");
    }

    @Test
    void testTransferToNullTargetAccount() {
        Account source = new Account("ACC-3030", 500.0, "Verified");

        boolean result = source.transfer(null, 100.0, 1000.0);

        assertFalse(result, "Transfer to null target should fail");
        assertEquals(500.0, source.getBalance(), 0.001, "Source balance should not change");
    }}