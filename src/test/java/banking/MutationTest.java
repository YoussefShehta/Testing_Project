package banking;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MutationTest {

    private Account account(String status) {
        return new Account("ACC-1", 500.0, status);
    }

    private void checkDeposit(String status, double amount, boolean expected, double expectedBalance) {
        Account a = account(status);
        assertEquals(expected, a.deposit(amount));
        assertEquals(expectedBalance, a.getBalance(), 0.001);
    }

    private void checkWithdraw(String status, double amount, boolean expected, double expectedBalance) {
        Account a = account(status);
        assertEquals(expected, a.withdraw(amount));
        assertEquals(expectedBalance, a.getBalance(), 0.001);
    }

    @Test void t01_validDeposit()        { checkDeposit("Verified", 200, true, 700); }
    @Test void t02_zeroDeposit()         { checkDeposit("Verified", 0, false, 500); }
    @Test void t03_negativeDeposit()     { checkDeposit("Verified", -50, false, 500); }
    @Test void t04_depositClosed()       { checkDeposit("Closed", 200, false, 500); }
    @Test void t05_validWithdrawal()     { checkWithdraw("Verified", 200, true, 300); }
    @Test void t06_overdraft()           { checkWithdraw("Verified", 600, false, 500); }
    @Test void t07_withdrawExactBalance(){ checkWithdraw("Verified", 500, true, 0); }
    @Test void t08_withdrawSuspended()   { checkWithdraw("Suspended", 200, false, 500); }
    @Test void t09_withdrawClosed()      { checkWithdraw("Closed", 200, false, 500); }
}