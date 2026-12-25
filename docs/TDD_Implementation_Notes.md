# TDD Implementation Notes

## 1. Implementation Overview

The Credit Score Check feature determines whether a client is eligible to perform high-value withdrawals, transfers, and loan requests.

The implementation separates eligibility logic from controller operations:

- `TransactionProcessor`: Contains the credit-score eligibility logic.
- `ClientController`: Invokes the eligibility check before processing the requested operation.
- `AccountService`: Provides access to account information.

## 2. Stub Code

The following is a representative stub for the required method before its complete implementation:

```java
public static boolean checkCreditScore(
        int creditScore, double amount, String accountStatus) {
    return false;
}
```

This stub illustrates a method signature with placeholder behavior. It is not claimed as a historically executed or committed stage. The recorded initial RED evidence was a compilation failure because the method was not yet available.

## 3. Final Implementation

The following method is present in `TransactionProcessor`:

```java
public static boolean checkCreditScore(
        int creditScore, double amount, String accountStatus) {

    // 1. Check account status first
    if (accountStatus.equals("Closed")
            || accountStatus.equals("Suspended")) {
        return false;
    }

    // 2. Validate credit score range
    if (creditScore < 300 || creditScore > 850) {
        throw new IllegalArgumentException(
                "Invalid credit score. Score must be between 300 and 850."
        );
    }

    // 3. Validate transaction amount
    if (amount <= 0) {
        return false;
    }

    // 4. Apply credit score threshold
    if (amount > 500.0 && creditScore < 600) {
        return false;
    }

    return true;
}
```

## 4. Implemented Rules

| Condition | Behavior |
|---|---|
| Account status is Closed | Reject |
| Account status is Suspended | Reject |
| Credit score below 300 | Throw `IllegalArgumentException` |
| Credit score above 850 | Throw `IllegalArgumentException` |
| Amount is zero or negative | Reject |
| Amount is greater than zero and up to $500 | Approve for a valid score and eligible account |
| Amount exceeds $500 and score is below 600 | Reject |
| Amount exceeds $500 and score is 600 or higher | Approve |

Account status is checked before credit-score validation. Thus, a Closed or Suspended account returns `false` even if the supplied score is invalid.

## 5. Controller Integration

### 5.1 Withdrawal

The controller retrieves the account and checks eligibility. If eligible, it delegates to the existing withdrawal method, which performs the underlying account operation.

### 5.2 Transfer

The controller checks eligibility using the source account's status. If eligible, it delegates to the existing transfer operation, which applies the existing transfer limit and account validations.

### 5.3 Loan Request

The controller checks eligibility and returns an approval or rejection result. The current application implements loan eligibility only; it does not perform loan disbursement.

## 6. Exception Handling

An invalid credit score causes the eligibility method to throw:

```text
Invalid credit score. Score must be between 300 and 850.
```

The unit tests verify the exception type and exact message for scores below and above the valid range.

## 7. Testing Results

| Test class | Purpose | Tests |
|---|---|---:|
| `CreditScoreCheckTest` | Direct unit testing of eligibility rules | 17 |
| `CreditScoreIntegrationTest` | Controller integration testing | 13 |
| **Total** | | **30** |

The updated unit test suite was run and reported as 17/17 passing. The 13 integration tests were previously reported passing. A fresh combined Maven execution is required to capture all 30 in one run.

## 8. Known Limitations

- Loan approval represents eligibility only; no loan amount is disbursed.
- The existing transfer limit and other transaction rules remain separate from the credit-score check.
- The implementation assumes `accountStatus` is non-null and uses exact status strings.
- In the withdrawal and transfer overloads, a `false` result from the eligibility method is interpreted as an account-status rejection or a credit-score denial. Consequently, a non-positive amount on a Verified account can produce a misleading credit-score denial message.
- The current integration tests do not exercise non-positive amounts through the controller.
- The suspended and closed loan integration tests verify that approval is not returned, but do not verify the exact rejection message.
