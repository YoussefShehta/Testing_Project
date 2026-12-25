# TDD Expected Behavior

## 1. Feature Description

The Credit Score Check feature determines whether a client is eligible to perform a withdrawal, transfer, or loan request according to account status, credit score, and requested amount.

The core eligibility method is:

```java
TransactionProcessor.checkCreditScore(
    int creditScore,
    double amount,
    String accountStatus
)
```

## 2. Input Parameters

| Input | Type | Description |
|---|---|---|
| `creditScore` | `int` | Client credit score. |
| `amount` | `double` | Requested transaction or loan amount. |
| `accountStatus` | `String` | Account status: `Verified`, `Suspended`, or `Closed`. |

## 3. Account Status Rules

| Account status | Expected behavior |
|---|---|
| `Verified` | Continue to credit-score and amount validation. |
| `Suspended` | Reject and return `false`. |
| `Closed` | Reject and return `false`. |

Account status is checked before credit-score validation. Therefore, a Suspended or Closed account is rejected even if its supplied credit score is outside the valid range.

## 4. Credit Score Rules

The valid credit score range is inclusive:

- Minimum valid score: 300.
- Maximum valid score: 850.

Scores below 300 or above 850 cause:

```text
Invalid credit score. Score must be between 300 and 850.
```

The method throws `IllegalArgumentException` for an invalid score when the account status has not already caused rejection.

## 5. Amount and Eligibility Rules

| Requested amount | Credit score | Expected result for a Verified account |
|---|---:|---|
| Greater than 0 and up to $500 | Any valid score (300–850) | Eligible |
| Greater than $500 | Below 600 | Rejected |
| Greater than $500 | 600 or higher | Eligible |
| Zero or negative | Any score that reaches amount validation | Rejected (`false`) |

The $500 boundary is inclusive for the low-value category. A request of exactly $500 does not require a score of 600. A request of $500.01 is high-value.

The rejection of zero and negative amounts is an additional defensive validation rule present in the current implementation.

## 6. High-Value Decision Examples

| Amount | Credit score | Expected result |
|---:|---:|---|
| $499.99 | 599 | Eligible |
| $500.00 | 599 | Eligible |
| $500.01 | 599 | Rejected |
| $700.00 | 600 | Eligible |
| $700.00 | 599 | Rejected |

## 7. Operations Covered

The controller applies the eligibility check to:

1. Withdrawal requests.
2. Transfer requests, using the source account's status.
3. Loan requests.

Loan approval represents eligibility only. The current application does not implement loan disbursement.

## 8. Scope Notes

The transfer limit of $1,000 and other existing transaction rules are separate from the credit-score eligibility rule. The eligibility method does not replace the underlying withdrawal or transfer validations.

The current controller maps some eligibility failures to a generic credit-score denial message. In particular, a non-positive amount on a Verified account can be reported with that message even though the method returned `false` because of the amount. This is a controller-message limitation and should not be confused with the eligibility method's actual decision.
