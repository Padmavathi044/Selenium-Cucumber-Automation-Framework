package commonReusabilityMethods;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import constants.FrameworkConstants;

public class CommonActions {

    private WebDriver driver;
    private WebDriverWait wait;
    private Actions actions;

    public CommonActions(WebDriver driver) {

        this.driver = driver;
        this.wait = new WebDriverWait(driver,
                Duration.ofSeconds(FrameworkConstants.EXPLICIT_WAIT));

        this.actions = new Actions(driver);
    }

    // ================= CLICK =================

    public void click(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element));
        element.click();
    }

    public void jsClick(WebElement element) {
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", element);
    }

    // ================= TEXT =================

    public void enterText(WebElement element, String value) {

        wait.until(ExpectedConditions.visibilityOf(element));

        element.clear();

        element.sendKeys(value);
    }

    public void clear(WebElement element) {

        element.clear();

    }

    public String getText(WebElement element) {

        wait.until(ExpectedConditions.visibilityOf(element));

        return element.getText();

    }

    // ================= VALIDATION =================

    public boolean isDisplayed(WebElement element) {

        return element.isDisplayed();

    }

    public boolean isEnabled(WebElement element) {

        return element.isEnabled();

    }

    public boolean isSelected(WebElement element) {

        return element.isSelected();

    }

    public String getAttribute(WebElement element, String attribute) {

        return element.getAttribute(attribute);

    }

    // ================= DROPDOWN =================

    public void selectByVisibleText(WebElement element, String value) {

        new Select(element).selectByVisibleText(value);

    }

    public void selectByValue(WebElement element, String value) {

        new Select(element).selectByValue(value);

    }

    public void selectByIndex(WebElement element, int index) {

        new Select(element).selectByIndex(index);

    }

    public List<WebElement> getDropdownOptions(WebElement element) {

        return new Select(element).getOptions();

    }

    // ================= ACTIONS =================

    public void mouseHover(WebElement element) {

        actions.moveToElement(element).perform();

    }

    public void doubleClick(WebElement element) {

        actions.doubleClick(element).perform();

    }

    public void rightClick(WebElement element) {

        actions.contextClick(element).perform();

    }

    public void dragAndDrop(WebElement source, WebElement target) {

        actions.dragAndDrop(source, target).perform();

    }

    // ================= SCROLL =================

    public void scrollIntoView(WebElement element) {

        ((JavascriptExecutor) driver)

                .executeScript("arguments[0].scrollIntoView(true);", element);

    }

    public void scrollToTop() {

        ((JavascriptExecutor) driver)

                .executeScript("window.scrollTo(0,0)");

    }

    public void scrollToBottom() {

        ((JavascriptExecutor) driver)

                .executeScript("window.scrollTo(0,document.body.scrollHeight)");

    }

    // ================= BROWSER =================

    public void refresh() {

        driver.navigate().refresh();

    }

    public void back() {

        driver.navigate().back();

    }

    public void forward() {

        driver.navigate().forward();

    }

    // ================= ALERT =================

    public void acceptAlert() {

        Alert alert = driver.switchTo().alert();

        alert.accept();

    }

    public void dismissAlert() {

        Alert alert = driver.switchTo().alert();

        alert.dismiss();

    }

    public String getAlertText() {

        return driver.switchTo().alert().getText();

    }

}