# TDD Test Plan

## 1. Objective

The objective of this test plan is to verify the Credit Score Check feature using a Test-Driven Development (TDD) approach. The feature determines whether a client is eligible to perform high-value withdrawals, transfers, and loan requests based on account status, credit score, and requested amount.

## 2. Scope

The feature under test is `TransactionProcessor.checkCreditScore(int creditScore, double amount, String accountStatus)` and its integration with `ClientController`.

The tests cover:

- Account status restrictions.
- Credit score validity.
- The high-value amount threshold.
- The minimum credit score required for high-value requests.
- Non-positive amount rejection implemented by the method.
- Controller integration for withdrawal, transfer, and loan requests.

Loan approval in the current application is an eligibility decision only. It does not perform loan disbursement.

## 3. Functional Requirements

| ID | Requirement |
|---|---|
| TDD-01 | Closed accounts must be rejected. |
| TDD-02 | Suspended accounts must be rejected. |
| TDD-03 | Account status is checked before credit-score validation. |
| TDD-04 | Valid credit scores are in the inclusive range 300–850. |
| TDD-05 | A score below 300 or above 850 must throw `IllegalArgumentException` with the specified message, unless account status has already caused rejection. |
| TDD-06 | A Verified account requesting an amount of $500 or less is eligible with any valid credit score. |
| TDD-07 | A request exceeding $500 requires a credit score of at least 600. |
| TDD-08 | The method rejects zero and negative amounts. This is an additional defensive validation rule in the implementation. |
| TDD-09 | The eligibility check is integrated with withdrawal, transfer, and loan-request controller operations. |

## 4. Test-Driven Development Approach

The feature is documented using the following TDD stages:

1. **RED:** Run tests before the method exists and record the observed failure.
2. **GREEN:** Implement the minimum functionality required for the tests to pass.
3. **REFACTOR:** Review the implementation and tests for clarity, duplication, and maintainability. A separate refactoring change is claimed only if supported by actual evidence.

The recorded initial RED evidence was a compilation failure because `checkCreditScore(int, double, String)` was not available.

## 5. Test Levels

### 5.1 Unit Testing

`CreditScoreCheckTest` tests the eligibility method directly, including boundaries, invalid values, account status, and amount validation.

### 5.2 Integration Testing

`CreditScoreIntegrationTest` tests the controller's use of the eligibility method for withdrawals, transfers, and loan requests. It also verifies account balance changes for selected withdrawal and transfer scenarios.

## 6. Test Environment

- Language: Java
- Build tool: Maven
- Test framework: JUnit 5
- Package: `banking`
- Main classes: `TransactionProcessor`, `ClientController`, `AccountService`, and `Account`

## 7. Acceptance Criteria

- The specified credit-score and account-status rules are represented by tests.
- Invalid scores produce the specified exception and message.
- The $500 amount boundary and 600 credit-score threshold are tested.
- Non-positive amount rejection is tested.
- Controller integration is tested for withdrawal, transfer, and loan requests.
- Rejected withdrawal and transfer requests do not change balances in the tested scenarios.
- RED and GREEN evidence is reported accurately.
- Results for this dedicated TDD suite are not presented as results for the entire project test suite.
