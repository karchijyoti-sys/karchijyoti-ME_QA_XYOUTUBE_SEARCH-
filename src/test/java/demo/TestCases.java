package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.beans.Transient;
import java.time.Duration;
import java.util.List;
import java.util.logging.Level;
import org.testng.Assert;
import static demo.wrappers.Wrappers.*;
import demo.utils.ExcelDataProvider;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases extends ExcelDataProvider { // Lets us read the data
        ChromeDriver driver;

        /*
         * TODO: Write your tests here with testng @Test annotation.
         * Follow `testCase01` `testCase02`... format or what is provided in
         * instructions
         */
        @Test(enabled = false)
        public void testCase01() {
                // 1.Navigate to Youtube
                gotourl(driver, "https://www.youtube.com/");

                visisblityOfElement(driver, By.xpath("//button[@aria-label='Guide']"));
                // Assert you are on the correct URL
                String url = driver.getCurrentUrl();
                Assert.assertTrue(url.toLowerCase().trim().contains("youtube"), " URL does not contains Youtube ");
                By locator = By.linkText("About");
                // scroll and click "About" at the bottom of the sidebar
                scrollAndClick(driver, locator);
                // print the message on the screen.
                String text = getText(driver.findElement(By.xpath("//section[@class='ytabout__content']")));
                System.out.println(text);

        }

        @Test(enabled = false)
        public void testCase02() {
                // 1.Navigate to Youtube
                gotourl(driver, "https://www.youtube.com/");
                visisblityOfElement(driver, By.xpath("//button[@aria-label='Guide']"));
                // Go to the "Films" or "Movies" tab
                By movieslocator = By.xpath("//yt-formatted-string[text()='Movies' or text()='Films']");
                //// a[@title="Movies"]//*[text()='Movies']
                click(driver, movieslocator);
                // in the Top Selling section, scroll to the extreme right.
                WebElement parent = driver
                                .findElement(By.xpath("//span[text()='Top selling']/ancestor::div[@id='dismissible']"));
                WebElement rightarrow = parent.findElement(By.xpath(".//div[@id='right-arrow']//button"));
                // clecking on right arrow to extrem end
                boolean status = false;
                SoftAssert softassert = new SoftAssert();
                moveRightextrem(driver, rightarrow);

                WebElement lastparent = parent.findElement(By.xpath(".//ytd-grid-movie-renderer[last()]"));
                // get moviecategory movetype

                List<String> list = checkdeatils(driver, lastparent);

                softassert.assertEquals(list.get(0), "comedy", "actual and expected are diff");

                // Apply a Soft Assert on whether the movie is marked A for Mature or not

                softassert.assertEquals(list.get(1), "A", "actual and expected are diffrent");
                softassert.assertAll();
        }

        @Test(enabled = false)
        public void testCase03() {
                // 1.Navigate to Youtube
                gotourl(driver, "https://www.youtube.com/");
                visisblityOfElement(driver, By.xpath("//button[@aria-label='Guide']"));

                int count = 56;
                boolean status = false;
                // click(driver, guidebtn);
                // Go to the "Films" or "Movies" tab
                By music = By.xpath("//yt-formatted-string[text()='Music']");
                // clcik on music
                click(driver, music);
                List ele = driver.findElements(By.xpath(
                                "(//ytd-rich-grid-renderer[contains(@class,'ytd-two-column-browse-results-renderer')])[2]//ytd-rich-section-renderer[1]//ytd-rich-item-renderer[not(@hidden)]"));
                int playlistcount = musicDetails(driver, ele);
                System.out.println("Playlist count is:" + playlistcount);
                SoftAssert softassert = new SoftAssert();
                softassert.assertTrue(playlistcount > 49, "playlist count is less tahn 50");
        }

        @Test
        public void testCase04() {
                // 1.Navigate to Youtube
                gotourl(driver, "https://www.youtube.com/");
                visisblityOfElement(driver, By.xpath("//button[@aria-label='Guide']"));
                By news=By.xpath("//yt-formatted-string[text()='News']");
                click(driver, news);
                try {
                        Thread.sleep(2000);
                } catch (Exception e) {
                        e.printStackTrace();
                }
               
                boolean status = false;
                List<WebElement> list = driver.findElements(By.xpath(
                                "//span[contains(text(),'Latest news posts')]//ancestor::div[@id='dismissible']//ytd-post-renderer"));
                long likescount = sumoflikesforfisrt3posts(driver, list,3);
                System.out.println(likescount);

                // clcik on music

        }

        /*
         * Do not change the provided methods unless necessary, they will help in
         * automation and assessment
         */
        @BeforeTest
        public void startBrowser() {
                System.setProperty("java.util.logging.config.file", "logging.properties");

                // NOT NEEDED FOR SELENIUM MANAGER
                // WebDriverManager.chromedriver().timeout(30).setup();

                ChromeOptions options = new ChromeOptions();
                LoggingPreferences logs = new LoggingPreferences();

                logs.enable(LogType.BROWSER, Level.ALL);
                logs.enable(LogType.DRIVER, Level.ALL);
                options.setCapability("goog:loggingPrefs", logs);
                options.addArguments("--remote-allow-origins=*");

                System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log");

                driver = new ChromeDriver(options);

                driver.manage().window().maximize();
        }

        @AfterTest()
        public void endTest() {
                driver.close();
                driver.quit();

        }
}