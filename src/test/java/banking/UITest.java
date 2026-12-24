package banking;

import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class UITest {

    private WebDriver driver;

    @BeforeEach
    void openPage() {
        driver = new ChromeDriver();
        driver.get(Path.of("src/main/resources/index.html").toAbsolutePath().toUri().toString());
    }

    @AfterEach
    void closeBrowser() {
        if (driver != null) driver.quit();
    }

    private void setStatus(String status) {
        new Select(driver.findElement(By.id("statusSelect"))).selectByVisibleText(status);
    }

    private void enterAndClick(String amount, String button) {
        driver.findElement(By.id("amount")).sendKeys(amount);
        driver.findElement(By.id(button)).click();
    }

    private String message() {
        return driver.findElement(By.id("message")).getText();
    }

    private String balance() {
        return driver.findElement(By.id("balance")).getAttribute("value");
    }

    private boolean enabled(String button) {
        return driver.findElement(By.id(button)).isEnabled();
    }

    @Test
    void verifiedAccountHasAllButtonsEnabled() {
        assertTrue(enabled("deposit"));
        assertTrue(enabled("withdraw"));
        assertTrue(enabled("transfer"));
        assertTrue(enabled("statement"));
    }

    @Test
    void validDepositShowsSuccess() {
        enterAndClick("200", "deposit");
        assertEquals("Deposit successful", message());
        assertEquals("1200.00", balance());
    }

    @Test
    void validWithdrawalShowsSuccess() {
        enterAndClick("200", "withdraw");
        assertEquals("Withdrawal successful", message());
        assertEquals("800.00", balance());
    }

    @Test
    void overdraftShowsError() {
        enterAndClick("5000", "withdraw");
        assertEquals("Insufficient funds", message());
        assertEquals("1000.00", balance());
    }

    @Test
    void transferAboveLimitShowsError() {
        enterAndClick("1001", "transfer");
        assertEquals("Transfer limit exceeded", message());
        assertEquals("1000.00", balance());
    }

    @Test
    void emptyAmountShowsError() {
        enterAndClick("", "deposit");
        assertEquals("Invalid amount", message());
        assertEquals("1000.00", balance());
    }

    @Test
    void negativeAmountShowsError() {
        enterAndClick("-50", "deposit");
        assertEquals("Invalid amount", message());
        assertEquals("1000.00", balance());
    }

    @Test
    void lettersShowError() {
        enterAndClick("abc", "deposit");
        assertEquals("Invalid amount", message());
        assertEquals("1000.00", balance());
    }

    @Test
    void suspendedAccountDisablesWithdrawAndTransfer() {
        setStatus("Suspended");
        assertEquals("Suspended", driver.findElement(By.id("status")).getText());
        assertFalse(enabled("withdraw"));
        assertFalse(enabled("transfer"));
    }

    @Test
    void closedAccountDisablesTransactions() {
        setStatus("Closed");
        assertEquals("Closed", driver.findElement(By.id("status")).getText());
        assertFalse(enabled("deposit"));
        assertFalse(enabled("withdraw"));
        assertFalse(enabled("transfer"));
    }
}
