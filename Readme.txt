# SauceDemo Automation Framework

End-to-end test automation framework for [saucedemo.com](https://www.saucedemo.com) built with Selenium WebDriver, Java, TestNG, and Page Object Model.

---

## Tech Stack

| Tool | Purpose |
|---|---|
| Selenium WebDriver 4.18 | Browser automation |
| Java 11 | Programming language |
| TestNG 7.9 | Test execution and assertions |
| Page Object Model | Design pattern |
| WebDriverManager | Auto ChromeDriver setup |
| Extent Reports 5.1 | HTML test reports |
| Maven | Dependency management |

---

## Project Structure

```
SauceDemo-Automation/
├── src/main/java/com/saucedemo/pages/
│     ├── LoginPage.java
│     ├── InventoryPage.java
│     ├── CartPage.java
│     └── CheckoutPage.java
├── src/test/java/com/saucedemo/
│     ├── base/
│     │     └── BaseTest.java
│     ├── tests/
│     │     ├── LoginTest.java
│     │     ├── CartTest.java
│     │     └── CheckoutTest.java
│     └── utils/
│           └── ExtentReportManager.java
├── reports/                      ← HTML report generated here
├── testng.xml
└── pom.xml
```

---

## Test Cases Covered

### Login Tests (5 test cases)
- Valid login navigates to inventory page
- Locked user sees correct error message
- Invalid password shows error message
- Empty credentials show validation error
- Data-driven login with multiple valid users

### Inventory Tests (8 test cases)
- Inventory page title shows Products after login
- Inventory page URL contains inventory after login
- All 6 products are displayed on inventory page
- Cart badge appears after adding one product
- Cart badge count increases as more products are added
- Adding all products updates cart count to 6
- Logout from inventory page redirects to login page
- Cart badge is not visible before adding any product

### Cart Tests (5 test cases)
- Add one product updates cart badge to 1
- Add multiple products updates cart count correctly
- Added product is visible on cart page
- Remove all items empties the cart
- Continue Shopping returns to inventory

### Checkout Tests (6 test cases)
- Full checkout flow completes end to end
- Empty first name shows validation error
- Empty last name shows validation error
- Empty postal code shows validation error
- Cancel button returns to cart page
- Back to Products works after order placed

**Total: 24 automated test cases**

---

## How to Run

### Prerequisites
- Java 11+
- Maven
- Chrome browser (ChromeDriver auto-managed)

### Run all tests
```bash
mvn test
```

### Run specific test class
```bash
mvn test -Dtest=LoginTest
```

### View Report
After running, open:
```
reports/TestReport.html
```

---

## Sample Test Report

> *(Add screenshot of your Extent Report here after first run)*

---

## Author

**Gurleen Kaur Chhabra**
- LinkedIn: [linkedin.com/in/gurleen-kaur-chhabra](https://linkedin.com/in/gurleen-kaur-chhabra)
- GitHub: [github.com/gurleen-kaur-chhabra](https://github.com/gurleen-kaur-chhabra)