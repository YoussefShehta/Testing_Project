package banking;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CreditScoreCheckTest {

    private static final String VERIFIED = "Verified";
    private static final String SUSPENDED = "Suspended";
    private static final String CLOSED = "Closed";

    private static final String INVALID_SCORE_MESSAGE
            = "Invalid credit score. Score must be between 300 and 850.";

    // 1. Low-value transactions
    @Test
    void lowValueTransaction_shouldBeApprovedWithLowScore() {
        assertTrue(TransactionProcessor.checkCreditScore(400, 400.0, VERIFIED));
    }

    @Test
    void lowValueTransaction_shouldBeApprovedWithMediumScore() {
        assertTrue(TransactionProcessor.checkCreditScore(599, 400.0, VERIFIED));
    }

    // 2. High-value transactions
    @Test
    void highValueTransaction_shouldBeRejectedWhenScoreBelow600() {
        assertFalse(TransactionProcessor.checkCreditScore(599, 700.0, VERIFIED));
    }

    @Test
    void highValueTransaction_shouldBeApprovedWhenScoreIs600() {
        assertTrue(TransactionProcessor.checkCreditScore(600, 700.0, VERIFIED));
    }

    @Test
    void highValueTransaction_shouldBeApprovedWithHighScore() {
        assertTrue(TransactionProcessor.checkCreditScore(800, 900.0, VERIFIED));
    }

    // 3. Transaction amount boundary values
    @Test
    void transactionAt500_shouldBeApprovedWithLowScore() {
        assertTrue(TransactionProcessor.checkCreditScore(400, 500.0, VERIFIED));
    }

    @Test
    void transactionAbove500_shouldBeRejectedWithLowScore() {
        assertFalse(TransactionProcessor.checkCreditScore(400, 500.01, VERIFIED));
    }

    // 4. Credit score boundary values
    @Test
    void minimumValidScore_shouldBeAccepted() {
        assertTrue(TransactionProcessor.checkCreditScore(300, 400.0, VERIFIED));
    }

    @Test
    void maximumValidScore_shouldBeAccepted() {
        assertTrue(TransactionProcessor.checkCreditScore(850, 700.0, VERIFIED));
    }

    // 5. Invalid credit scores
    @Test
    void scoreBelow300_shouldThrowException() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> TransactionProcessor.checkCreditScore(
                        299, 400.0, VERIFIED)
        );

        assertEquals(INVALID_SCORE_MESSAGE, exception.getMessage());
    }

    @Test
    void scoreAbove850_shouldThrowException() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> TransactionProcessor.checkCreditScore(
                        851, 400.0, VERIFIED)
        );

        assertEquals(INVALID_SCORE_MESSAGE, exception.getMessage());
    }

    // 6. Account status restrictions
    @Test
    void suspendedAccount_shouldBeRejected() {
        assertFalse(TransactionProcessor.checkCreditScore(
                750, 400.0, SUSPENDED));
    }

    @Test
    void closedAccount_shouldBeRejected() {
        assertFalse(TransactionProcessor.checkCreditScore(750, 400.0, CLOSED));
    }

    @Test
    void suspendedAccount_shouldBeRejectedEvenWithInvalidScore() {
        assertFalse(TransactionProcessor.checkCreditScore(200, 700.0, SUSPENDED));
    }

    @Test
    void closedAccount_shouldBeRejectedEvenWithInvalidScore() {
        assertFalse(TransactionProcessor.checkCreditScore(
                200, 700.0, CLOSED));
    }

    // 7. Invalid transaction amounts
    @Test
    void zeroAmount_shouldBeRejected() {
        assertFalse(TransactionProcessor.checkCreditScore(750, 0.0, VERIFIED));
    }

    @Test
    void negativeAmount_shouldBeRejected() {
        assertFalse(TransactionProcessor.checkCreditScore(750, -100.0, VERIFIED));
    }
}
