package Liono360_Base;

import java.awt.AWTException;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import Liono360_All_CRM_Pages.LoginPage;
import Liono360_Utility.ReadConfig;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BaseClass {

    static ReadConfig readconfig = new ReadConfig();
    public String browser = readconfig.getBrowser();
    public static String baseURL = readconfig.getApplicationURL();
    public static String username = readconfig.getUsername();
    public static String password = readconfig.getPassword();
    public static String organizationID = readconfig.getOrganizationID();

    public static WebDriver driver;
    protected static Logger logger = LoggerFactory.getLogger(BaseClass.class);

    @BeforeSuite
    public void setup() throws AWTException, InterruptedException {

        if (browser.equals("Chrome")) {
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();
            DesiredCapabilities capabilities = new DesiredCapabilities();
            capabilities.setCapability(ChromeOptions.CAPABILITY, options);
            capabilities.setCapability("autoGrantPermissions", "true");
            driver = new ChromeDriver(options);
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(120));

        } else if (browser.equals("firefox")) {
            System.setProperty("webdriver.gecko.driver",
                    System.getProperty("user.dir") + "\\Drivers\\geckodriver.exe");
            FirefoxProfile profile = new FirefoxProfile();
            profile.setPreference("geo.enabled", false);
            profile.setPreference("geo.provider.use_corelocation", false);
            profile.setPreference("geo.prompt.testing", false);
            profile.setPreference("geo.prompt.testing.allow", false);
            FirefoxOptions options = new FirefoxOptions();
            options.addArguments("-private");
            options.setProfile(profile);
            driver = new FirefoxDriver(options);
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(120));
        }

        redirectToCRM();
    }

    public static WebDriver explWaitToClick(WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(120));
        wait.until(ExpectedConditions.elementToBeClickable(element));
        return driver;
    }

    public static WebDriver explWaitToClick1(By element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(120));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(element));
        return driver;
    }

    @AfterSuite
    public void teardown() throws InterruptedException {
        Thread.sleep(1000);
        driver.quit();
        logger.info("Browser Closed");
    }

    public void captureScreen(WebDriver driver, String tname) throws IOException {
        TakesScreenshot ts = (TakesScreenshot) driver;
        File source = ts.getScreenshotAs(OutputType.FILE);
        File target = new File(System.getProperty("user.dir") + "/Screenshots/" + tname + ".png");
        FileUtils.copyFile(source, target);
        System.out.println("Screenshot taken");
    }

    public static String randomstring() {
        return RandomStringUtils.randomAlphabetic(3);
    }

    public static String randomnumber() {
        return RandomStringUtils.randomNumeric(3);
    }

    public static String twoDigitRandomNumnber() {
        return RandomStringUtils.randomNumeric(2);
    }

    public static void mouseActionRightClick(WebDriver driver, WebElement element) {
        Actions actions = new Actions(driver);
        actions.contextClick(element).perform();
    }

    public static void jsClick(WebDriver driver, WebElement element) {
        JavascriptExecutor executor = (JavascriptExecutor) driver;
        executor.executeScript("arguments[0].click();", element);
    }

    public static void jsDoubleClick(WebDriver driver, WebElement element) {
        JavascriptExecutor executor = (JavascriptExecutor) driver;
        executor.executeScript("arguments[0].doubleClick();", element);
    }

    public static void jsScroll(WebDriver driver, WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView();", element);
    }

    public static void redirectToCRM() throws InterruptedException {
        driver.get(baseURL);
        logger.info("URL is opened");
        LoginPage lp = new LoginPage(driver);

        lp.setOrgid(organizationID);
        logger.info("Organization ID added");

        lp.setUserName(username);
        logger.info("Username added");

        lp.clickNext();
        logger.info("Clicked on Next button");

        lp.setPassword(password);
        logger.info("password added");

        lp.clickSubmit();
        logger.info("Clicked on submit button");

        CancelCookie();
    }

    public static void redirectToLogout() throws InterruptedException {
        LoginPage lp = new LoginPage(driver);
        lp.btnProfile().click();
        logger.info("click on btnprofile");
        lp.btnlogout().click();
        logger.info("click on Logoutbtn");
    }

    public static void CancelCookie() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(120));
        By elementLocator = By.xpath("//span[normalize-space()='Accept All']");
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(elementLocator));
        TryClick(element);
    }

    public static void scrollIntoView(WebElement element) throws InterruptedException {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
        Thread.sleep(500);
    }

    public static WebElement ClickDropdownValue(int valueNumber) {
        return driver.findElement(By.xpath("//ul[@role='listbox']//p-dropdownitem[" + valueNumber + "]//li"));
    }

    public static WebElement ClickMultipleDropdownValue(int valueNumber) {
        return driver.findElement(By.xpath("//ul[@role='listbox']//p-multiselectitem[" + valueNumber + "]//li"));
    }

    public static WebElement Select(String NameOfDropdownVale) {
        return driver.findElement(By.xpath("//span[text()='" + NameOfDropdownVale + "']"));
    }

    public static WebElement waitUntilDisplay(WebElement element, int waitingTime) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(waitingTime));
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    public void waitUntilPageLoad() throws InterruptedException {
        int maxWaitingTime = 120;
        Thread.sleep(600);
        float time = 1;

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
        while (time < maxWaitingTime) {
            WebElement LoaderIcon = null;
            try {
                LoaderIcon = driver.findElement(By.xpath("//div[@class=\"splash-loader\"]"));
            } catch (Exception e) {
                driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(120));
                break;
            }

            if (LoaderIcon != null) {
                Thread.sleep(500);
                time += 0.5;
            } else {
                break;
            }
        }
    }

    public static void TryClick(WebElement element) throws InterruptedException {
        long endTime = System.currentTimeMillis() + 30 * 1000;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(120));
        String ErrorMessage = null;

        while (System.currentTimeMillis() < endTime) {
            try {
                wait.until(ExpectedConditions.elementToBeClickable(element));
                element.click();
                return;
            } catch (Exception e) {
                ErrorMessage = e.getMessage();
                Thread.sleep(300);
            }
        }
        System.out.println("Unable to click within the specified duration of 120 seconds..... \n " + ErrorMessage);
        throw new RuntimeException("Unable to click within the specified duration of 120 seconds.....\n" + ErrorMessage);
    }

    public static void SelectDropdown(WebElement element, int DropdownValue) throws InterruptedException {
        long endTime = System.currentTimeMillis() + 20 * 1000;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(160));
        String ErrorMessage = null;

        while (System.currentTimeMillis() < endTime) {
            try {
                wait.until(ExpectedConditions.elementToBeClickable(element));
                element.click();
                ClickDropdownValue(drpCount()).click();
                return;
            } catch (Exception e) {
                ErrorMessage = e.getMessage();
                Thread.sleep(300);
            }
        }
        System.out.println("Unable to click within the specified duration of 160 seconds..... \n " + ErrorMessage);
        throw new RuntimeException("Unable to click within the specified duration of 160 seconds.....\n" + ErrorMessage);
    }

    public static int drpCount() {
        List<WebElement> dropdownItems = driver.findElements(By.xpath("//ul[@role='listbox']//p-dropdownitem"));
        return randomNumberBetween(1, dropdownItems.size());
    }

    public static void TrySelectDropdown(WebElement element, String text) throws InterruptedException {
        long endTime = System.currentTimeMillis() + 20 * 1000;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        String ErrorMessage = null;

        while (System.currentTimeMillis() < endTime) {
            try {
                wait.until(ExpectedConditions.elementToBeClickable(element));
                element.click();
                wait.until(ExpectedConditions.elementToBeClickable(
                        driver.findElement(By.xpath("//p-dropdownitem//li//span[normalize-space()='" + text + "']"))));
                driver.findElement(By.xpath("//p-dropdownitem//li//span[normalize-space()='" + text + "']")).click();
                return;
            } catch (Exception e) {
                ErrorMessage = e.getMessage();
                Thread.sleep(300);
            }
        }
        System.out.println("Unable to select dropdown value within 20 seconds..... \n " + ErrorMessage);
        throw new RuntimeException("Dropdown selection failed...\n" + ErrorMessage);
    }

    public static void TrySelectMultiDropdown(WebElement element, int val1, int val2) throws InterruptedException {
        long endTime = System.currentTimeMillis() + 20 * 1000;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        String ErrorMessage = null;

        while (System.currentTimeMillis() < endTime) {
            try {
                wait.until(ExpectedConditions.elementToBeClickable(element));
                element.click();
                ClickMultipleDropdownValue(val1).click();
                ClickMultipleDropdownValue(val2).click();
                element.click();
                return;
            } catch (Exception e) {
                ErrorMessage = e.getMessage();
                Thread.sleep(300);
            }
        }
        System.out.println("Multi-dropdown selection failed...\n" + ErrorMessage);
        throw new RuntimeException("Multi-dropdown failed...\n" + ErrorMessage);
    }

    public static void TryLionoTreeSelect(WebElement element, WebElement search, String text) throws InterruptedException {
        long endTime = System.currentTimeMillis() + 20 * 1000;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        String ErrorMessage = null;

        while (System.currentTimeMillis() < endTime) {
            try {
                wait.until(ExpectedConditions.elementToBeClickable(element));
                element.click();
                search.sendKeys(text);
                Thread.sleep(1000);
                WebElement target = driver.findElement(By.xpath("//p-treenode//li//span[@class='p-treenode-label']//span[normalize-space(.)='" + text + "']"));
                wait.until(ExpectedConditions.elementToBeClickable(target));
                target.click();
                return;
            } catch (Exception e) {
                ErrorMessage = e.getMessage();
                Thread.sleep(300);
            }
        }
        System.out.println("Tree dropdown selection failed...\n" + ErrorMessage);
        throw new RuntimeException("Tree dropdown selection failed...\n" + ErrorMessage);
    }

    static int randomNumberBetween(int initial, int last) {
        return (int) (Math.random() * last + initial);
    }
}
