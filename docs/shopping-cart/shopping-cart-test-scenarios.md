# Shopping Cart Test Scenarios

## Scope and Evidence

The documentation covers the complete **Demoblaze Add Product to Shopping Cart** workflow. Browser findings confirmed that:

- The application is available at `https://www.demoblaze.com/`.
- The product **Nokia lumia 1520** is available from the product listing.
- Opening the product displays an **Add to cart** action.
- Selecting **Add to cart** displays the alert text **Product added**.
- Accepting the alert and opening **Cart** shows **Nokia lumia 1520** as a cart item.

Where the application behavior was not explored, the scenario identifies the missing verification and does not invent expected behavior.

## Test Scenarios

| Scenario ID | Module | Scenario Title | Objective | Preconditions | Priority | Test Cases |
|---|---|---|---|---|---|---|
| TS-001 | Product Listing | Browse the product listing | Verify that products are visible and selectable from the home page. | User can access `https://www.demoblaze.com/`; browser session is active. | High | TC-001, TC-002 |
| TS-002 | Product Browsing | Filter products by category | Verify category navigation limits the displayed product list to the selected category, if categories are available. | Product listing is loaded. Category behavior is not confirmed and requires exploratory verification. | Medium | TC-003 |
| TS-003 | Product Search | Search for an available product | Verify any available search control returns the expected product or clearly indicates no match. Search capability is not confirmed. | User is on a page containing a search control, if one exists. | Medium | TC-004 |
| TS-004 | Product Details | View product details | Verify that selecting a product opens the correct product detail page and displays usable product information. | Product listing is loaded. | High | TC-005 |
| TS-005 | Product Configuration | Select product configuration options | Verify that applicable options, variants, or quantities can be selected. Nokia lumia 1520 detail behavior is not confirmed to include configurable options. | User is on a product detail page for Nokia lumia 1520 or another applicable product. | Medium | TC-006 |
| TS-006 | Add to Cart | Add a product successfully | Verify that a valid product is added once and confirmation is shown. | User is on the Nokia lumia 1520 detail page. | High | TC-007 |
| TS-007 | Duplicate Products | Add the same product more than once | Verify whether the application increases quantity or creates a separate matching cart line; behavior requires confirmation. | Nokia lumia 1520 is already in the cart. | High | TC-008 |
| TS-008 | Multiple Products | Add different products | Verify that multiple distinct products can coexist in the cart. | User can access at least two products. Nokia lumia 1520 is one test item. | High | TC-009 |
| TS-009 | Cart Quantity | Modify cart quantity | Verify quantity controls and the quantity value are consistent. Quantity controls were not observed and require clarification. | Cart contains at least one item. | High | TC-010, TC-011 |
| TS-010 | Cart Removal | Remove a cart item | Verify that a removed item disappears and totals are recalculated. | Cart contains Nokia lumia 1520 or another verified item. | High | TC-012 |
| TS-011 | Cart Calculation | Calculate item prices and subtotal | Verify item prices, total, and subtotal display logically and without rounding errors. Actual prices and calculation rules were not explored. | Cart contains known test items and the user can observe cart totals. | High | TC-013, TC-014 |
| TS-012 | Cart Persistence | Preserve cart across navigation and reload | Verify whether cart state remains after page navigation or browser refresh. Behavior was not confirmed. | A cart item has been added. | Medium | TC-015, TC-016 |
| TS-013 | Session and Authentication | Verify guest and authenticated cart behavior | Verify guest cart behavior and whether login/logout changes cart state according to confirmed application rules. Authentication behavior was not explored. | Guest session and, if available, valid authenticated test account. Credentials must come from approved test data. | High | TC-017, TC-018 |
| TS-014 | Negative Scenarios | Prevent or handle invalid cart actions | Verify that invalid, unavailable, or stale cart actions fail safely without corrupting cart state. Exact controls and messages require verification. | Relevant invalid action or stale state is reproducible. | High | TC-019, TC-020 |
| TS-015 | Boundary Values | Validate quantity and cart limits | Verify boundary quantities and large-cart behavior if limits exist. Limits were not observed. | Cart access is available and test data supports boundary cases. | Medium | TC-021, TC-022 |
| TS-016 | Error Handling | Handle network, alert, and server failures | Verify the application and cart remain consistent after failures, interrupted requests, or unexpected alert states. | Network or browser conditions can be controlled by the test environment. | High | TC-023, TC-024 |

## Scenario Coverage Notes

- **Verified:** Nokia lumia 1520 listing selection, Add to cart alert, and cart-item visibility.
- **Not verified:** Search, categories, variants, quantity controls, prices, duplicate behavior, persistence, authentication, limits, and server/network behavior.
- Any expected result marked `Requires clarification` must not be used as a pass criterion until a product owner or application behavior is confirmed.
