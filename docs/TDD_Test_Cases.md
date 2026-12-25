# TDD Test Cases

## 1. Unit Tests — `CreditScoreCheckTest`

The unit test class verifies `TransactionProcessor.checkCreditScore()` directly.

| ID | Test method | Scenario | Expected result | Actual result |
|---|---|---|---|---|
| UT01 | `lowValueTransaction_shouldBeApprovedWithLowScore` | Score 400, amount $400, Verified | `true` | Passed |
| UT02 | `lowValueTransaction_shouldBeApprovedWithMediumScore` | Score 599, amount $400, Verified | `true` | Passed |
| UT03 | `highValueTransaction_shouldBeRejectedWhenScoreBelow600` | Score 599, amount $700, Verified | `false` | Passed |
| UT04 | `highValueTransaction_shouldBeApprovedWhenScoreIs600` | Score 600, amount $700, Verified | `true` | Passed |
| UT05 | `highValueTransaction_shouldBeApprovedWithHighScore` | Score 800, amount $900, Verified | `true` | Passed |
| UT06 | `transactionAt500_shouldBeApprovedWithLowScore` | Score 400, amount $500, Verified | `true` | Passed |
| UT07 | `transactionAbove500_shouldBeRejectedWithLowScore` | Score 400, amount $500.01, Verified | `false` | Passed |
| UT08 | `minimumValidScore_shouldBeAccepted` | Score 300, amount $400, Verified | `true` | Passed |
| UT09 | `maximumValidScore_shouldBeAccepted` | Score 850, amount $700, Verified | `true` | Passed |
| UT10 | `scoreBelow300_shouldThrowException` | Score 299 | `IllegalArgumentException` with exact message | Passed |
| UT11 | `scoreAbove850_shouldThrowException` | Score 851 | `IllegalArgumentException` with exact message | Passed |
| UT12 | `suspendedAccount_shouldBeRejected` | Suspended account, valid score | `false` | Passed |
| UT13 | `closedAccount_shouldBeRejected` | Closed account, valid score | `false` | Passed |
| UT14 | `suspendedAccount_shouldBeRejectedEvenWithInvalidScore` | Suspended account, score 200 | `false`, no exception | Passed |
| UT15 | `closedAccount_shouldBeRejectedEvenWithInvalidScore` | Closed account, score 200 | `false`, no exception | Passed |
| UT16 | `zeroAmount_shouldBeRejected` | Verified account, amount $0 | `false` | Passed |
| UT17 | `negativeAmount_shouldBeRejected` | Verified account, amount -$100 | `false` | Passed |

## 2. Integration Tests — `CreditScoreIntegrationTest`

The integration tests verify the controller behavior for withdrawal, transfer, and loan requests.

| ID | Test method | Scenario | Expected result | Actual result |
|---|---|---|---|---|
| IT01 | `highValueWithdrawal_lowCreditScore_shouldBeRejected` | Score 550, withdrawal $700 | Denied; source balance unchanged | Passed |
| IT02 | `highValueWithdrawal_highCreditScore_shouldSucceed` | Score 750, withdrawal $700 | Successful; source balance decreases | Passed |
| IT03 | `lowValueWithdrawal_lowCreditScore_shouldSucceed` | Score 550, withdrawal $400 | Successful; source balance decreases | Passed |
| IT04 | `highValueTransfer_lowCreditScore_shouldBeRejected` | Score 550, transfer $700 | Denied; both balances unchanged | Passed |
| IT05 | `highValueTransfer_highCreditScore_shouldSucceed` | Score 750, transfer $700 | Successful; source decreases and target increases | Passed |
| IT06 | `lowValueTransfer_lowCreditScore_shouldSucceed` | Score 550, transfer $400 | Successful; source decreases and target increases | Passed |
| IT07 | `withdrawal_invalidCreditScore_shouldThrowException` | Score 900, withdrawal $700 | `IllegalArgumentException`; source balance unchanged | Passed |
| IT08 | `loanRequest_lowCreditScore_highAmount_shouldBeRejected` | Score 550, loan request $700 | Loan request rejected | Passed |
| IT09 | `loanRequest_highCreditScore_shouldBeApproved` | Score 750, loan request $700 | Loan request approved | Passed |
| IT10 | `loanRequest_lowAmount_lowCreditScore_shouldBeApproved` | Score 550, loan request $400 | Loan request approved | Passed |
| IT11 | `loanRequest_suspendedAccount_shouldBeRejected` | Suspended account, score 750 | Loan request not approved | Passed |
| IT12 | `loanRequest_closedAccount_shouldBeRejected` | Closed account, score 750 | Loan request not approved | Passed |
| IT13 | `loanRequest_invalidCreditScore_shouldThrowException` | Score 900, loan request $700 | `IllegalArgumentException` | Passed |

Note: IT11 and IT12 use `assertNotEquals("Loan request approved", result)`. They verify rejection but do not assert the exact rejection message.

## 3. Test Summary

| Test class | Test count | Result |
|---|---:|---|
| `CreditScoreCheckTest` | 17 | 17 passed |
| `CreditScoreIntegrationTest` | 13 | 13 passed in the previously reported run |
| **Total** | **30** | **30 passed across the reported class-level runs** |

The unit suite was rerun after adding UT15–UT17 and the user reported 17 passing tests. The integration suite has 13 previously reported passing tests. A fresh combined Maven run should be performed before presenting 30/30 as a single-run result.

## 4. Coverage Limitations

- The integration tests do not currently verify non-positive amount handling through the controller.
- The suspended and closed loan integration tests check that approval is not returned, rather than checking the exact rejection message.
- The current controller can return a credit-score denial message for a non-positive amount on a Verified account. This is a message-classification limitation.
- The current suite does not test a null account-status input.
