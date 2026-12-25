package banking;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CreditScoreIntegrationTest {

    private AccountService accountService;
    private ClientController controller;

    private Account source;
    private Account target;

    private static final String VERIFIED = "Verified";

    private static final String CREDIT_DENIED
            = "Transaction denied: Credit score below 600 threshold for high-value requests.";

    @BeforeEach
    void setUp() {
        accountService = new AccountService();
        controller = new ClientController(accountService);

        source = new Account("ACC-1001", 2000.0, VERIFIED);
        target = new Account("ACC-1002", 500.0, VERIFIED);

        accountService.addAccount(source);
        accountService.addAccount(target);
    }

    // WITHDRAWAL INTEGRATION
    @Test
    void highValueWithdrawal_lowCreditScore_shouldBeRejected() {

        String result = controller.handleWithdrawal(
                "ACC-1001", 700.0, 550
        );

        assertEquals(CREDIT_DENIED, result);
        assertEquals(2000.0, source.getBalance(), 0.001);
    }

    @Test
    void highValueWithdrawal_highCreditScore_shouldSucceed() {

        String result = controller.handleWithdrawal(
                "ACC-1001", 700.0, 750
        );

        assertEquals("Withdrawal successful", result);
        assertEquals(1300.0, source.getBalance(), 0.001);
    }

    @Test
    void lowValueWithdrawal_lowCreditScore_shouldSucceed() {

        String result = controller.handleWithdrawal(
                "ACC-1001", 400.0, 550
        );

        assertEquals("Withdrawal successful", result);
        assertEquals(1600.0, source.getBalance(), 0.001);
    }

    // TRANSFER INTEGRATION
    @Test
    void highValueTransfer_lowCreditScore_shouldBeRejected() {

        String result = controller.handleTransfer(
                "ACC-1001", "ACC-1002", 700.0, 550
        );

        assertEquals(CREDIT_DENIED, result);
        assertEquals(2000.0, source.getBalance(), 0.001);
        assertEquals(500.0, target.getBalance(), 0.001);
    }

    @Test
    void highValueTransfer_highCreditScore_shouldSucceed() {

        String result = controller.handleTransfer(
                "ACC-1001", "ACC-1002", 700.0, 750
        );

        assertEquals("Transfer successful", result);
        assertEquals(1300.0, source.getBalance(), 0.001);
        assertEquals(1200.0, target.getBalance(), 0.001);
    }

    @Test
    void lowValueTransfer_lowCreditScore_shouldSucceed() {

        String result = controller.handleTransfer(
                "ACC-1001", "ACC-1002", 400.0, 550
        );

        assertEquals("Transfer successful", result);
        assertEquals(1600.0, source.getBalance(), 0.001);
        assertEquals(900.0, target.getBalance(), 0.001);
    }

    // INVALID CREDIT SCORE
    @Test
    void withdrawal_invalidCreditScore_shouldThrowException() {

        assertThrows(
                IllegalArgumentException.class,
                () -> controller.handleWithdrawal(
                        "ACC-1001", 700.0, 900
                )
        );

        assertEquals(2000.0, source.getBalance(), 0.001);
    }

    // LOAN REQUEST INTEGRATION
    @Test
    void loanRequest_lowCreditScore_highAmount_shouldBeRejected() {

        String result = controller.handleLoanRequest(
                "ACC-1001", 700.0, 550
        );

        assertEquals(CREDIT_DENIED, result);
    }

    @Test
    void loanRequest_highCreditScore_shouldBeApproved() {

        String result = controller.handleLoanRequest(
                "ACC-1001", 700.0, 750
        );

        assertEquals("Loan request approved", result);
    }

    @Test
    void loanRequest_lowAmount_lowCreditScore_shouldBeApproved() {

        String result = controller.handleLoanRequest(
                "ACC-1001", 400.0, 550
        );

        assertEquals("Loan request approved", result);
    }

    @Test
    void loanRequest_suspendedAccount_shouldBeRejected() {

        source.setStatus("Suspended");

        String result = controller.handleLoanRequest(
                "ACC-1001", 400.0, 750
        );

        assertNotEquals("Loan request approved", result);
    }

    @Test
    void loanRequest_closedAccount_shouldBeRejected() {

        source.setStatus("Closed");

        String result = controller.handleLoanRequest(
                "ACC-1001", 400.0, 750
        );

        assertNotEquals("Loan request approved", result);
    }

    @Test
    void loanRequest_invalidCreditScore_shouldThrowException() {

        assertThrows(
                IllegalArgumentException.class,
                () -> controller.handleLoanRequest(
                        "ACC-1001", 700.0, 900
                )
        );
    }
}
