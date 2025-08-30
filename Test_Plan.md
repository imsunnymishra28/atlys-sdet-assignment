# Test Plan - Product Search Feature (Atlys Assignment)

## Objective
To validate the product search functionality on livelyroot.com, ensuring users can search, view, and filter products correctly.

## Scope
- UI search functionality
- Search results display
- API endpoint validation

## Out of Scope
- Payment, checkout flows
- Authentication

## Test Scenarios

1. **Valid Search Query (Positive)**
    - Search with a valid keyword (e.g., "fern")
    - Expected: Results should be displayed with product titles.

2. **Invalid Search Query (Negative)**
    - Search with gibberish input (e.g., "abcd1234")
    - Expected: No results message should appear.

3. **Empty Search (Negative)**
    - Press search without entering a keyword
    - Expected: Error message or no results or some results.

4. **Partial Keyword Search**
    - Search with a partial keyword (e.g., "fer")
    - Expected: Related products should appear.

5. **Case Sensitivity**
    - Search with "FERN" vs "fern"
    - Expected: Both should return the same results.

6. **Search with Special Characters**
    - Search with symbols (e.g., "@@@")
    - Expected: No results.

7. **Performance Check**
    - Search should return results within 3 seconds.

## Tools & Frameworks
- UI Automation: Selenium + TestNG (Java)
- API Testing: RestAssured (Java)
- Build Tool: Maven

## Risks/Assumptions
- API may require authentication (assume open for this assignment).
- Test data availability on production site.
