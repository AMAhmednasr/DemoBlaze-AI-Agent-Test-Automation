# Shopping Cart Detailed Test Cases

## Execution Information

- **Application:** Demoblaze
- **Application URL:** `https://www.demoblaze.com/`
- **Test environment:** Chrome desktop unless otherwise specified
- **Verified product:** Nokia lumia 1520
- **Default status:** `Not Executed`
- **Confirmation evidence:** Product added alert and Nokia lumia 1520 present in the cart

Expected results labeled `Requires clarification` are intentionally not assumed application behavior and must be confirmed before execution sign-off.

## TC-001 — Open and verify product listing

| Field | Details |
|---|---|
| Test Case ID | TC-001 |
| Scenario ID | TS-001 |
| Test Case Title | Open Demoblaze and verify product listing loads |
| Description | Confirm that the home page loads and exposes selectable products. |
| Preconditions | Internet access is available; browser is in a fresh session. |
| Test Data | URL: `https://www.demoblaze.com/` |
| Test Steps | 1. Launch Chrome. 2. Navigate to `https://www.demoblaze.com/`. 3. Wait for the product listing to render. 4. Scroll through the visible products. |
| Expected Result | Step 2: The Demoblaze home page opens. Step 3: Product cards or product names become visible. Step 4: The listing remains readable and does not show a blank or error state. |
| Priority | High |
| Test Type | Positive / Functional |
| Status | Not Executed |

## TC-002 — Locate Nokia lumia 1520 in listing

| Field | Details |
|---|---|
| Test Case ID | TC-002 |
| Scenario ID | TS-001 |
| Test Case Title | Locate Nokia lumia 1520 in product listing |
| Description | Verify that Nokia lumia 1520 is discoverable and clickable in the listing. |
| Preconditions | Home page is loaded successfully. |
| Test Data | Product name: Nokia lumia 1520 |
| Test Steps | 1. Scan the current product listing for Nokia lumia 1520. 2. Navigate through available listing pages or categories if the product is not visible. 3. Click the Nokia lumia 1520 product name or image. |
| Expected Result | Steps 1–2: Nokia lumia 1520 is discoverable using supported browsing controls. Step 3: The application opens the Nokia lumia 1520 detail page. |
| Priority | High |
| Test Type | Positive / Functional |
| Status | Not Executed |

## TC-003 — Category filtering

| Field | Details |
|---|---|
| Test Case ID | TC-003 |
| Scenario ID | TS-002 |
| Test Case Title | Filter products by each available category |
| Description | Verify category controls show only products assigned to the selected category. |
| Preconditions | A category navigation section is available on the page. |
| Test Data | Available category names. Nokia lumia 1520 as a baseline item. |
| Test Steps | 1. Record the initially displayed product names. 2. Select a category. 3. Observe the resulting product names. 4. Repeat for every available category. 5. Return to the full listing or home view. |
| Expected Result | Step 2: A category selection is applied. Step 3: Returned products belong to the selected category; exact category membership requires application verification. Step 4: Each category produces a valid category-specific listing or a confirmed empty state. Step 5: The full or default listing is restored according to application behavior. **Requires clarification.** |
| Priority | Medium |
| Test Type | Functional / Regression |
| Status | Not Executed |

## TC-004 — Product search

| Field | Details |
|---|---|
| Test Case ID | TC-004 |
| Scenario ID | TS-003 |
| Test Case Title | Search for an existing and nonexistent product |
| Description | Verify search behavior for a valid product name and an invalid equivalent. |
| Preconditions | If available, a search control is visible. |
| Test Data | Existing: Nokia lumia 1520; nonexistent: `ZZZ-No-Such-Product-999`; partial: `Nokia lumia`. |
| Test Steps | 1. Enter Nokia lumia 1520 in the search control. 2. Submit or trigger search. 3. Clear the search. 4. Enter ZZZ-No-Such-Product-999. 5. Submit or trigger search. 6. Repeat with Nokia lumia for a partial-search check if supported. |
| Expected Result | Step 1: The exact product name is accepted as search input. Step 2: Nokia lumia 1520 is returned or search behavior is identified as unsupported. Step 4: The invalid data is accepted as input without corruption. Step 5: No matching product is displayed, and any no-result message follows the application’s confirmed wording. Step 6: Only matching Nokia products are returned if partial search is supported. **Requires clarification.** |
| Priority | Medium |
| Test Type | Positive / Negative / Equivalence Partitioning |
| Status | Not Executed |

## TC-005 — Open Nokia lumia 1520 details

| Field | Details |
|---|---|
| Test Case ID | TC-005 |
| Scenario ID | TS-004 |
| Test Case Title | Verify Nokia lumia 1520 product details |
| Description | Confirm that product detail navigation selects the intended product and exposes the Add to cart action. |
| Preconditions | Nokia lumia 1520 is visible in the listing or category results. |
| Test Data | Product name: Nokia lumia 1520 |
| Test Steps | 1. Open the Nokia lumia 1520 listing item. 2. Verify the product name on the detail page. 3. Review the displayed price and description fields. 4. Locate the Add to cart action. |
| Expected Result | Step 1: The detail page opens. Step 2: Nokia lumia 1520 is identified as the displayed product. Step 3: Details correspond to the same product; exact price and description require application verification. Step 4: Add to cart is visible and clickable. |
| Priority | High |
| Test Type | Positive / Functional |
| Status | Not Executed |

## TC-006 — Product configuration options

| Field | Details |
|---|---|
| Test Case ID | TC-006 |
| Scenario ID | TS-005 |
| Test Case Title | Verify product configuration options are handled correctly |
| Description | Confirm whether Nokia lumia 1520 exposes configurable variants and validate selected values in cart. |
| Preconditions | Nokia lumia 1520 detail page is open. |
| Test Data | Every value shown by the application’s configuration controls; no invented variants. |
| Test Steps | 1. Inspect the detail page for quantity, color, storage, or other configuration controls. 2. Select the default or lowest available valid configuration. 3. Add the product to the cart. 4. Open the cart and compare visible item information with the selection. 5. Repeat with the highest or alternate valid configuration if available. |
| Expected Result | Step 1: Available configuration options are accurately identified. Step 2: The valid selection is accepted. Step 3: The add action succeeds. Step 4: The cart reflects the supported configuration, or supported behavior is confirmed to use only product name and price. Step 5: Alternate valid selections remain consistent. Exact supported options require clarification. |
| Priority | Medium |
| Test Type | Functional / Boundary |
| Status | Not Executed |

## TC-007 — Add Nokia lumia 1520 to cart

| Field | Details |
|---|---|
| Test Case ID | TC-007 |
| Scenario ID | TS-006 |
| Test Case Title | Add Nokia lumia 1520 from product details |
| Description | Verify the standard end-to-end add-to-cart workflow. |
| Preconditions | User is on the Nokia lumia 1520 product detail page; cart is initially empty or baseline state is recorded. |
| Test Data | Product name: Nokia lumia 1520 |
| Test Steps | 1. Select the Nokia lumia 1520 detail page. 2. Click Add to cart once. 3. Wait for the browser alert. 4. Read and accept the alert. 5. Open Cart from the site navigation. 6. Search the cart rows for Nokia lumia 1520. |
| Expected Result | Step 2: The add action is initiated. Step 3: An alert is displayed. Step 4: The alert text is `Product added`; accepting it closes the alert. Step 5: The Cart page opens. Step 6: Nokia lumia 1520 appears in the cart. |
| Priority | High |
| Test Type | Positive / End-to-End |
| Status | Not Executed |

## TC-008 — Add duplicate Nokia lumia 1520

| Field | Details |
|---|---|
| Test Case ID | TC-008 |
| Scenario ID | TS-007 |
| Test Case Title | Add Nokia lumia 1520 twice |
| Description | Determine whether repeated add actions create separate rows or increase quantity. |
| Preconditions | Nokia lumia 1520 is currently in the cart or cart baseline is known. |
| Test Data | Product name: Nokia lumia 1520; add action performed twice. |
| Test Steps | 1. Open Nokia lumia 1520 details. 2. Click Add to cart and accept the alert. 3. Repeat steps 1–2 once. 4. Open Cart. 5. Count matching cart rows or quantity values. 6. Compare totals with the one-item baseline. |
| Expected Result | Step 2: The first add shows `Product added`. Step 3: The second add shows `Product added` or the application’s confirmed duplicate behavior. Step 5: The duplicate is represented either as an increased quantity or another row according to confirmed application logic. Step 6: Totals correspond to the confirmed duplicate representation. **Requires clarification.** |
| Priority | High |
| Test Type | Negative / Boundary / Decision-Based |
| Status | Not Executed |

## TC-009 — Add multiple distinct products

| Field | Details |
|---|---|
| Test Case ID | TC-009 |
| Scenario ID | TS-008 |
| Test Case Title | Add multiple distinct products to cart |
| Description | Verify that two or more distinct products can be stored together. |
| Preconditions | At least two products are available and identifiable. |
| Test Data | Nokia lumia 1520 plus one other confirmed product name. |
| Test Steps | 1. Record the cart baseline. 2. Add Nokia lumia 1520 and accept the alert. 3. Return to the product listing. 4. Select a second product. 5. Add the second product and accept the alert. 6. Open Cart and verify both products. |
| Expected Result | Each add completes with `Product added`. The cart contains both distinct products once per confirmed add action, and the cart does not remove the first product. |
| Priority | High |
| Test Type | Positive / End-to-End |
| Status | Not Executed |

## TC-010 — Modify cart quantity upward

| Field | Details |
|---|---|
| Test Case ID | TC-010 |
| Scenario ID | TS-009 |
| Test Case Title | Increase Nokia lumia 1520 quantity |
| Description | Verify whether a supported quantity control updates the cart consistently. |
| Preconditions | Nokia lumia 1520 is in the cart; quantity control existence is confirmed. |
| Test Data | Initial quantity: 1; increased quantity: 2 or next valid value. |
| Test Steps | 1. Open Cart. 2. Record the initial quantity and total. 3. Increase quantity using the supported control. 4. Record the new quantity. 5. Refresh or navigate away and return to the cart if persistence behavior is confirmed. |
| Expected Result | Step 3: The quantity control accepts a valid increase. Step 4: Quantity and totals update according to confirmed rules. Step 5: The resulting quantity remains consistent unless application rules specify otherwise. **Requires clarification.** |
| Priority | High |
| Test Type | Positive / Functional |
| Status | Not Executed |

## TC-011 — Quantity boundary values

| Field | Details |
|---|---|
| Test Case ID | TC-011 |
| Scenario ID | TS-009 |
| Test Case Title | Test quantity boundary values |
| Description | Verify minimum and maximum quantity behavior when quantity editing is available. |
| Preconditions | Cart quantity controls and their limits are confirmed. |
| Test Data | 0, 1, 2, just above the confirmed maximum, and the confirmed maximum. |
| Test Steps | 1. Set quantity to 0 if the control permits. 2. Set quantity to 1. 3. Set quantity to the confirmed maximum. 4. Attempt to set quantity one unit above the maximum. 5. Record cart and totals after each attempt. |
| Expected Result | Step 1: Zero follows confirmed removal or rejection behavior. Step 2: 1 is accepted. Step 3: Maximum is accepted if supported. Step 4: Unsupported quantity is rejected or constrained according to documented rules. Step 5: No invalid quantity or inconsistent total remains. **Requires clarification.** |
| Priority | Medium |
| Test Type | Boundary / Negative / Equivalence Partitioning |
| Status | Not Executed |

## TC-012 — Remove Nokia lumia 1520

| Field | Details |
|---|---|
| Test Case ID | TC-012 |
| Scenario ID | TS-010 |
| Test Case Title | Remove Nokia lumia 1520 from cart |
| Description | Verify that removal deletes the item and updates the cart accurately. |
| Preconditions | Cart contains Nokia lumia 1520. |
| Test Data | Product name: Nokia lumia 1520 |
| Test Steps | 1. Open Cart. 2. Identify Nokia lumia 1520. 3. Click the supported Delete or Remove action. 4. Observe the cart row list and total. 5. Refresh the Cart page. |
| Expected Result | Step 3: The item removal action executes. Step 4: Nokia lumia 1520 is no longer displayed and the cart total reflects the remaining items. Step 5: The item remains removed. Exact remove control and total behavior require clarification. |
| Priority | High |
| Test Type | Positive / Functional |
| Status | Not Executed |

## TC-013 — Verify cart price display

| Field | Details |
|---|---|
| Test Case ID | TC-013 |
| Scenario ID | TS-011 |
| Test Case Title | Verify Nokia lumia 1520 price in cart |
| Description | Confirm that the cart displays a consistent price for Nokia lumia 1520. |
| Preconditions | Nokia lumia 1520 has been added to the cart. |
| Test Data | Product name: Nokia lumia 1520; authoritative price must be read from the detail page and cart at execution time. |
| Test Steps | 1. Record the Nokia lumia 1520 price on the product detail page. 2. Open Cart. 3. Locate Nokia lumia 1520. 4. Record the cart price. 5. Compare the detail-page and cart prices. |
| Expected Result | Step 4: A price is visible for the cart item. Step 5: The cart price matches the authoritative product-detail price or a confirmed pricing rule. **Requires clarification.** |
| Priority | High |
| Test Type | Positive / Functional / Regression |
| Status | Not Executed |

## TC-014 — Verify subtotal calculation

| Field | Details |
|---|---|
| Test Case ID | TC-014 |
| Scenario ID | TS-011 |
| Test Case Title | Verify subtotal for one and multiple cart items |
| Description | Confirm that cart totals equal the sum of applicable item prices and quantities. |
| Preconditions | Pricing and quantity behavior are confirmed; cart contains known test items. |
| Test Data | One unit of Nokia lumia 1520 plus a second confirmed product; zero-decimal or current currency format must be observed. |
| Test Steps | 1. Record each cart item price and quantity. 2. Calculate the expected total manually using the confirmed currency and quantity rules. 3. Read the displayed cart total. 4. Remove one item. 5. Recalculate and verify the new total. |
| Expected Result | Step 3: The displayed total equals the independently calculated total within the confirmed currency precision. Step 5: The removal recalculates the total consistently. **Requires clarification.** |
| Priority | High |
| Test Type | Functional / Boundary / Decision-Based |
| Status | Not Executed |

## TC-015 — Cart persistence after navigation

| Field | Details |
|---|---|
| Test Case ID | TC-015 |
| Scenario ID | TS-012 |
| Test Case Title | Verify cart after leaving and returning to the site |
| Description | Determine whether the cart remains available during navigation within the browser session. |
| Preconditions | Nokia lumia 1520 is in the cart. |
| Test Data | Product name: Nokia lumia 1520 |
| Test Steps | 1. Open Cart and confirm the item. 2. Navigate to Home. 3. Open Cart again. 4. Navigate to another product detail page and then open Cart. |
| Expected Result | Steps 3–4: Nokia lumia 1520 remains in the cart according to confirmed session behavior. **Requires clarification.** |
| Priority | Medium |
| Test Type | Functional / Regression |
| Status | Not Executed |

## TC-016 — Cart persistence after reload

| Field | Details |
|---|---|
| Test Case ID | TC-016 |
| Scenario ID | TS-012 |
| Test Case Title | Verify cart after browser refresh and browser restart |
| Description | Determine whether cart state survives refresh and reopening the browser. |
| Preconditions | Nokia lumia 1520 is in the cart. |
| Test Data | Product name: Nokia lumia 1520 |
| Test Steps | 1. Open Cart and verify Nokia lumia 1520. 2. Refresh the browser. 3. Verify Cart again. 4. Close and reopen the browser in a new session. 5. Open the application and check Cart. |
| Expected Result | Refresh behavior and browser-restart behavior follow confirmed application rules. No unrelated item is added or removed; persistence scope is recorded. **Requires clarification.** |
| Priority | Medium |
| Test Type | Functional / Regression |
| Status | Not Executed |

## TC-017 — Guest cart workflow

| Field | Details |
|---|---|
| Test Case ID | TC-017 |
| Scenario ID | TS-013 |
| Test Case Title | Complete guest add-to-cart workflow |
| Description | Verify that an unauthenticated user can add and review a product. |
| Preconditions | No authenticated user session is active. |
| Test Data | Nokia lumia 1520 |
| Test Steps | 1. Start in a logged-out state. 2. Open Nokia lumia 1520. 3. Add it to cart and accept the alert. 4. Open Cart. 5. Verify the item. |
| Expected Result | Each step completes as in TC-007. The application does not force login for this cart operation unless authentication behavior is confirmed. |
| Priority | High |
| Test Type | Positive / End-to-End |
| Status | Not Executed |

## TC-018 — Login and logout cart behavior

| Field | Details |
|---|---|
| Test Case ID | TC-018 |
| Scenario ID | TS-013 |
| Test Case Title | Verify cart behavior across login and logout |
| Description | Determine whether authentication merges, preserves, or isolates cart items. |
| Preconditions | Approved valid and invalid credentials are available; guest cart has Nokia lumia 1520. |
| Test Data | Nokia lumia 1520; approved valid account credentials; no credentials from source code. |
| Test Steps | 1. Record guest cart contents. 2. Log in with an approved valid account. 3. Open Cart and record contents. 4. Log out. 5. Open Cart again and record contents. 6. Repeat with a fresh guest session. |
| Expected Result | The cart follows one confirmed rule for guest-to-authenticated transfer, authenticated isolation, or merge behavior. Logout must not expose another user’s private cart. Exact behavior requires clarification. |
| Priority | High |
| Test Type | Security / Functional / Decision-Based |
| Status | Not Executed |

## TC-019 — Repeated Add to cart alert handling

| Field | Details |
|---|---|
| Test Case ID | TC-019 |
| Scenario ID | TS-014 |
| Test Case Title | Verify Add to cart with and without alert acceptance |
| Description | Confirm that an alert must be handled safely and that dismissing or losing an alert does not create an ambiguous cart state. |
| Preconditions | Nokia lumia 1520 detail page is open. |
| Test Data | Nokia lumia 1520 |
| Test Steps | 1. Click Add to cart. 2. Accept the Product added alert. 3. Open Cart and record the state. 4. Add the product again. 5. Dismiss the alert instead of accepting it, if browser controls allow. 6. Open Cart and record the state. |
| Expected Result | Accepting the alert closes it and leaves the item in cart. Dismissal behavior and duplicate representation require confirmation; cart state must not become corrupted. **Requires clarification.** |
| Priority | High |
| Test Type | Negative / Functional |
| Status | Not Executed |

## TC-020 — Stale or unavailable product action

| Field | Details |
|---|---|
| Test Case ID | TC-020 |
| Scenario ID | TS-014 |
| Test Case Title | Attempt to add after a product or session becomes stale |
| Description | Verify safe handling when a stale page or unavailable product is used. |
| Preconditions | A stale product page can be created in the test environment by navigation or cache manipulation; no application source-code changes are made. |
| Test Data | Nokia lumia 1520 URL or detail page from an earlier session |
| Test Steps | 1. Open Nokia lumia 1520 details. 2. Leave the browser idle or navigate elsewhere and return using a stale page if reproducible. 3. Click Add to cart. 4. Observe the page, alert, and Cart. |
| Expected Result | The action either completes with a consistent cart state or fails safely with a confirmed error state. The application must not show an item that was not actually added. **Requires clarification.** |
| Priority | High |
| Test Type | Negative / Error Handling |
| Status | Not Executed |

## TC-021 — Cart boundary item count

| Field | Details |
|---|---|
| Test Case ID | TC-021 |
| Scenario ID | TS-015 |
| Test Case Title | Verify behavior at the minimum and maximum cart item count |
| Description | Test an empty cart and the highest cart size supported or confirmed by the application. |
| Preconditions | Cart can be cleared or a fresh session is available. |
| Test Data | Empty cart; one Nokia lumia 1520; maximum item count only if confirmed. |
| Test Steps | 1. Open an empty cart. 2. Add one unit of Nokia lumia 1520. 3. Open Cart. 4. Add or remove items until the confirmed boundary is reached. 5. Attempt the boundary-plus-one case if supported. |
| Expected Result | Step 1: The cart has a confirmed empty state. Step 3: One item is displayed once. Step 4: The confirmed boundary is accepted consistently. Step 5: Boundary-plus-one is rejected or handled according to documented rules. No limit or behavior is assumed. |
| Priority | Medium |
| Test Type | Boundary / Positive / Negative |
| Status | Not Executed |

## TC-022 — Invalid quantity equivalence classes

| Field | Details |
|---|---|
| Test Case ID | TC-022 |
| Scenario ID | TS-015 |
| Test Case Title | Test invalid quantity equivalence classes |
| Description | Verify negative, text, decimal, and out-of-range quantity inputs are not accepted when quantity editing exists. |
| Preconditions | Quantity editing is available and exact input format is known. |
| Test Data | `-1`, `0`, `1.5`, `abc`, whitespace, and one value above the confirmed maximum. |
| Test Steps | 1. Open Cart. 2. Enter each invalid value in a quantity field. 3. Submit or leave the field. 4. Record the value and cart total after each case. |
| Expected Result | Negative and nonnumeric values are rejected or normalized according to confirmed rules. The cart retains a valid quantity and consistent total after every invalid attempt. Exact validation message is not assumed. **Requires clarification.** |
| Priority | Medium |
| Test Type | Negative / Boundary / Equivalence Partitioning |
| Status | Not Executed |

## TC-023 — Add to cart during network interruption

| Field | Details |
|---|---|
| Test Case ID | TC-023 |
| Scenario ID | TS-016 |
| Test Case Title | Verify add-to-cart behavior during network failure |
| Description | Confirm cart state when the add request is interrupted or the server is unreachable. |
| Preconditions | Test tools can temporarily block or delay network access without changing application files. |
| Test Data | Nokia lumia 1520 |
| Test Steps | 1. Open Nokia lumia 1520 details. 2. Disable network access or block the add request. 3. Click Add to cart. 4. Re-enable network access. 5. Open Cart and verify whether the item exists. |
| Expected Result | The application shows a confirmed failure or safely leaves cart state unchanged. After network recovery, no duplicate or phantom item is created. **Requires clarification.** |
| Priority | High |
| Test Type | Negative / Error Handling |
| Status | Not Executed |

## TC-024 — Slow or missing confirmation alert

| Field | Details |
|---|---|
| Test Case ID | TC-024 |
| Scenario ID | TS-016 |
| Test Case Title | Verify behavior when confirmation alert is delayed or missing |
| Description | Ensure the add operation remains consistent if the alert is slow or browser alert handling fails. |
| Preconditions | Network delay can be introduced; Nokia lumia 1520 detail page is open. |
| Test Data | Nokia lumia 1520 |
| Test Steps | 1. Initiate Add to cart. 2. Delay the add response. 3. Do not double-click; wait for confirmation or timeout. 4. If an alert appears, accept it. 5. Open Cart and verify item count. 6. Repeat without accepting a required alert until browser or application behavior is confirmed. |
| Expected Result | The operation is not duplicated by a single user action. The confirmed alert text remains `Product added` when observed. Cart state exactly reflects successful confirmed adds. Missing-alert behavior requires clarification. |
| Priority | High |
| Test Type | Negative / Error Handling / Regression |
| Status | Not Executed |
