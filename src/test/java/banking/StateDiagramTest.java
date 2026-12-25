package banking;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.*;

/** State-based tests. Expected results come from the project guidelines, not from the code. */
class StateDiagramTest {

    private Account account(String status) {
        return new Account("account1", 500.0, status);
    }





    // ***************** State Coverage *****************
    @Test
    void testStateCoverage() {
        Account acc = account("Unverified");
        assertEquals("Unverified", acc.getStatus());

        acc.updateStatus("Verify");
        assertEquals("Verified", acc.getStatus());

        acc.updateStatus("Violation");
        assertEquals("Suspended", acc.getStatus());

        acc.updateStatus("AdminAction");
        assertEquals("Closed", acc.getStatus());
    }





    // ***************** Event Coverage *****************
    @Test
    void testEventCoverage() {
        Account acc = account("Unverified");

        acc.updateStatus("Verify");
        assertEquals("Verified", acc.getStatus());

        acc.updateStatus("Violation");
        assertEquals("Suspended", acc.getStatus());

        acc.updateStatus("Appeal");
        assertEquals("Verified", acc.getStatus());

        acc.updateStatus("AdminAction");
        assertEquals("Closed", acc.getStatus());
    }






    // ***************** Transition Coverage *****************
    @ParameterizedTest()
    @CsvSource({
            "Unverified, Verify,      Verified",
            "Unverified, AdminAction, Closed",
            "Verified,   Violation,   Suspended",
            "Verified,   AdminAction, Closed",
            "Suspended,  Appeal,      Verified",
            "Suspended,  AdminAction, Closed"
    })
    void testLegalTransition(String currentState, String trigger, String expectedState) {
        Account acc = account(currentState);
        acc.updateStatus(trigger);
        assertEquals(expectedState, acc.getStatus());
    }

    @ParameterizedTest()
    @CsvSource({
            "Unverified, Violation",
            "Unverified, Appeal",
            "Verified,   Verify",
            "Verified,   Appeal",
            "Suspended,  Verify",
            "Suspended,  Violation",
            "Closed,     Verify",
            "Closed,     Violation",
            "Closed,     AdminAction",
            "Closed,     Appeal"
    })
    void testIllegalTransition(String currentState, String trigger) {
        Account acc = account(currentState);
        acc.updateStatus(trigger);
        assertEquals(currentState, acc.getStatus());
    }





    // ***************** State-Dependent Feature Access Tests *****************

    // Unverified:  Assumption: deposit, withdraw, and transfer are Locked
    @Nested
    class UnverifiedState {
        @Test void depositBlocked()  { assertFalse(account("Unverified").deposit(100.0)); }
        @Test void withdrawBlocked() { assertFalse(account("Unverified").withdraw(100.0)); }
        @Test void transferBlocked() { assertFalse(account("Unverified").transfer(account("Verified"), 100.0, 1000.0)); }
    }

    //  Verified: All banking features unlocked.
    @Nested
    class VerifiedState {
        @Test void depositAllowed()  { assertTrue(account("Verified").deposit(100.0)); }
        @Test void withdrawAllowed() { assertTrue(account("Verified").withdraw(100.0)); }
        @Test void transferAllowed() { assertTrue(account("Verified").transfer(account("Verified"), 100.0, 1000.0)); }
    }

    // Suspended: Assumption: deposit, withdraw, and transfer are Locked
    @Nested
    class SuspendedState {
        @Test void depositBlocked()  { assertFalse(account("Suspended").deposit(100.0)); }
        @Test void withdrawBlocked() { assertFalse(account("Suspended").withdraw(100.0)); }
        @Test void transferBlocked() { assertFalse(account("Suspended").transfer(account("Verified"), 100.0, 1000.0)); }
        @Test void viewAllowed()     { assertEquals(500.0, account("Suspended").getBalance(), 0.001); }
    }

    // Closed: deposit, withdraw, and transfer are Locked
    @Nested
    class ClosedState {
        @Test void depositBlocked()  { assertFalse(account("Closed").deposit(100.0)); }
        @Test void withdrawBlocked() { assertFalse(account("Closed").withdraw(100.0)); }
        @Test void transferBlocked() { assertFalse(account("Closed").transfer(account("Verified"), 100.0, 1000.0)); }
    }
}