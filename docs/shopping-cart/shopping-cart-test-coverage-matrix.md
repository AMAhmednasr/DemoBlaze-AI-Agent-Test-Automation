# Shopping Cart Test Coverage Matrix

## Coverage Summary

- **Scenarios:** 16
- **Test cases:** 24
- **Verified from browser exploration:** TS-001, TS-004, and TS-006 add-to-cart workflow.
- **Documented but requiring application clarification:** TS-002, TS-003, TS-005, TS-007 through TS-016.

## Traceability Matrix

| Scenario ID | Test Case IDs | Application Functionality | Business Rule / Verification Target | Coverage Status |
|---|---|---|---|---|
| TS-001 | TC-001, TC-002 | Product listing and browsing | Products load and Nokia lumia 1520 is selectable. | Partially verified; listing and product selection were observed. |
| TS-002 | TC-003 | Category filtering | Selected category must display only eligible products. Exact category behavior requires confirmation. | Planned; not verified. |
| TS-003 | TC-004 | Product search | Valid and nonexistent search terms must produce a deterministic result. Search control existence is unconfirmed. | Planned; requires clarification. |
| TS-004 | TC-005 | Product details | The selected detail page must correspond to Nokia lumia 1520 and expose Add to cart. | Verified for product selection and Add to cart availability. |
| TS-005 | TC-006 | Product selection/configuration | Any supported variants or quantity options must remain consistent in cart. | Planned; requires clarification. |
| TS-006 | TC-007 | Add to Cart | A confirmed Add to cart action adds Nokia lumia 1520 and displays `Product added`. | Verified end-to-end through alert acceptance and cart visibility. |
| TS-007 | TC-008 | Duplicate products | Duplicate adds must follow a confirmed quantity or row rule without data corruption. | Planned; not verified. |
| TS-008 | TC-009 | Multiple products | Distinct products must remain in the same cart. | Planned; only Nokia lumia 1520 was verified. |
| TS-009 | TC-010, TC-011 | Quantity management | Valid quantity changes update item and total; invalid values and limits are controlled. | Planned; controls and limits are unverified. |
| TS-010 | TC-012 | Item removal | Remove action deletes the selected item and recalculates cart state. | Planned; remove behavior is unverified. |
| TS-011 | TC-013, TC-014 | Price and subtotal calculations | Detail/cart prices and totals must be consistent with confirmed quantity and currency rules. | Planned; prices and totals were not explored. |
| TS-012 | TC-015, TC-016 | Cart persistence | Cart scope across navigation, refresh, and browser restart must follow confirmed session rules. | Planned; persistence was not explored. |
| TS-013 | TC-017, TC-018 | Guest/authentication behavior | Guest cart must work; login/logout must preserve security and follow confirmed cart-transfer rules. | Guest verified; authentication rules not verified. |
| TS-014 | TC-019, TC-020 | Negative/stale actions | Invalid alert handling and stale actions must fail safely and maintain cart integrity. | Planned; requires clarification. |
| TS-015 | TC-021, TC-022 | Boundary and equivalence values | Empty/one-item/minimum/maximum boundaries must be deterministic; invalid quantity classes must not corrupt cart state. | Planned; limits are unverified. |
| TS-016 | TC-023, TC-024 | Error handling | Network or confirmation failures must prevent phantom or duplicated cart entries. | Planned; error behavior is unverified. |

## Test Technique Coverage

| Technique | Coverage |
|---|---|
| Positive testing | TC-001, TC-002, TC-005, TC-007, TC-009, TC-010, TC-012, TC-013, TC-017, TC-021 |
| Negative testing | TC-004, TC-008, TC-011, TC-019, TC-020, TC-022, TC-023 |
| Boundary Value Analysis | TC-006, TC-008, TC-011, TC-014, TC-021, TC-022 |
| Equivalence Partitioning | TC-004, TC-011, TC-022 |
| Decision-based scenarios | TC-008, TC-014, TC-018 |
| End-to-end workflow | TC-007, TC-009, TC-017 |
| Regression | TC-003, TC-013, TC-015, TC-016, TC-024 |
| Functional | All test cases |
| Security/session | TC-018, TC-020 |
| Error handling | TC-019, TC-020, TC-023, TC-024 |

## Detailed Verification Status

| Status | Description | Scenario IDs |
|---|---|---|
| Verified by prior Selenium MCP exploration | Actual browser action was observed: Nokia lumia 1520 opened, Add to cart was selected, alert text was `Product added`, and the item was visible in Cart. | TS-004, TS-006, TS-013 (guest path only) |
| Partially verified | Listing was reached and Nokia lumia 1520 was selected. | TS-001 |
| Not verified; expected behavior requires clarification | Application controls and business rules were not observed in prior exploration. | TS-002, TS-003, TS-005, TS-007, TS-008, TS-009, TS-010, TS-011, TS-012, TS-014, TS-015, TS-016 |

## Review Checklist

- [x] Every scenario has at least one associated test case.
- [x] Every test case has preconditions, test data, numbered steps, expected results, priority, type, and status.
- [x] Test case IDs are unique across the detailed test-case document.
- [x] Positive, negative, boundary, equivalence, decision, end-to-end, and regression coverage are included.
- [x] Cart behavior not established by exploration is explicitly marked for clarification.
- [x] No application source code was modified and no test cases were executed as part of this documentation task.

## Final Counts

- **Test scenarios documented:** 16
- **Detailed test cases documented:** 24
