# TDD Red-Green-Refactor Evidence

## 1. Overview

The Credit Score Check feature was developed and evaluated using the Test-Driven Development (TDD) approach. The process is organized into RED, GREEN, and REFACTOR stages.

The purpose was to verify that credit score and account status rules are enforced for withdrawal, transfer, and loan requests.

## 2. RED Phase — Tests Before Implementation

The initial tests were prepared to verify the expected behavior of `checkCreditScore()` before its implementation was available.

**Observed result:**

The initial test execution failed during compilation because the method did not exist.

```text
cannot find symbol
symbol: method checkCreditScore(int,double,String)
```

**Interpretation:**

The tests depended on functionality that had not yet been implemented. This was the recorded RED evidence.

## 3. GREEN Phase — Implementation

The `checkCreditScore()` method was implemented in `TransactionProcessor`.

The method:

1. Rejects Closed and Suspended accounts.
2. Validates the credit score range of 300–850.
3. Rejects zero and negative amounts.
4. Requires a score of at least 600 for requests exceeding $500.
5. Allows requests of $500 or less for any valid score when the account status is eligible.

**Observed results:**

- The original unit test suite contained 14 tests and was reported passing.
- Three additional unit tests were added for Closed-account precedence, zero amount, and negative amount.
- The updated unit test suite was run and the user reported 17 tests passed.
- The integration suite contains 13 tests and was previously reported passing.

A fresh combined run is recommended to capture all 30 tests in one Maven execution.

## 4. REFACTOR Phase — Review

The implementation and tests were reviewed for:

- Centralizing credit-score eligibility logic in `TransactionProcessor`.
- Reusing the eligibility method in controller operations.
- Checking that rejected withdrawal and transfer requests do not modify balances in the tested scenarios.
- Separating unit tests from controller integration tests.
- Covering credit-score and transaction-amount boundaries.

No separate refactoring commit or distinct code change has been established by the available evidence. Therefore, this section records a review, not a claimed historical refactoring operation.

## 5. Final TDD Results

| Stage | Evidence | Result |
|---|---|---|
| RED | Compilation failure because `checkCreditScore()` was unavailable | Observed |
| GREEN | Eligibility method implemented; updated unit suite executed | 17 unit tests passed |
| GREEN — Integration | Controller integration suite | 13 tests previously reported passed |
| REFACTOR | Implementation and test review | Review documented; no separate refactoring change recorded |

## 6. Conclusion

The TDD process was used to develop and validate the Credit Score Check feature. The initial tests exposed missing functionality, the implementation enabled the tests to pass, and subsequent review identified coverage and controller-message limitations.

The reported dedicated TDD suite consists of 17 unit tests and 13 integration tests. A fresh combined Maven run should be retained as final evidence before submitting the report. These results apply only to the dedicated TDD tests, not to the entire banking project test suite.
