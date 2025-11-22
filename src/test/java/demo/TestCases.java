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

public class TestCases extends ExcelDataProvider{ // Lets us read the data
        ChromeDriver driver;

        /*
         * TODO: Write your tests here with testng @Test annotation.
         * Follow `testCase01` `testCase02`... format or what is provided in
         * instructions
         */
         @Test
         public void testCase01()
         {
                //1.Navigate to Youtube
               driver.get("https://www.youtube.com/");
               //Assert you are on the correct URL
               String url=driver.getCurrentUrl();
               Assert.assertTrue(url.toLowerCase().trim().contains("youtube")," URL does not contains Youtube ");
               By locator=By.linkText("About");
               //scroll and click  "About" at the bottom of the sidebar
               scrollAndClick(driver,locator);
               //print the message on the screen.
               String text=driver.findElement(By.xpath("//*[@class='ytabout__content']")).getText();
               System.out.println(text);

         }

         @Test
         public void testCase02()
         {
               //1.Navigate to Youtube
               driver.get("https://www.youtube.com/");
               //Go to the "Films" or "Movies" tab
               By movieslocator=By.xpath("//yt-formatted-string[text()='Movies' or text()='Films']");
               ////a[@title="Movies"]//*[text()='Movies']
                click(driver,movieslocator);
               //in the Top Selling section, scroll to the extreme right.
               WebElement parent=driver.findElement(By.xpath("//span[text()='Top selling']/ancestor::div[@id='dismissible']"));
               WebElement rightarrow=parent.findElement(By.xpath(".//div[@id='right-arrow']//button"));
               //clecking on right arrow to extrem end
               boolean status=moveRightextrem(driver,rightarrow);
               SoftAssert softassert=new SoftAssert();
               softassert.assertTrue(status,"Right iarrow is not available");
             //Soft assert on the movie category to check if it exists ex: "Comedy", "Animation", "Drama".
               WebElement lastparent=parent.findElement(By.xpath(".//ytd-grid-movie-renderer[last()]"));
               WebElement moviecategory=lastparent.findElement(By.xpath(".//a/span[last()]"));
               status=checkdeatils(driver,moviecategory,"Comedy");
               
               softassert.assertTrue(status,"movie category is not valid");
               try{Thread.sleep(2000);
               }catch(Exception e)
               {
                e.printStackTrace();
               }
               //Apply a Soft Assert on whether the movie is marked A for Mature or not
               String mark="A";
               
               WebElement element=lastparent.findElement(By.xpath(".//*[text()='"+mark+"']"));
              System.out.println("----------"+element.getText());
               status=checkdeatils(driver,element,mark);
               softassert.assertTrue(status,"movie mark is not valid");
               softassert.assertAll();
}
         @Test
         public void testCase03()
         {
                   //1.Navigate to Youtube
               driver.get("https://www.youtube.com/");
            //   By guidebtn=By.xpath("//button[@aria-label=\"Guide\"]");
               int count=56;
               boolean status=false;
             //  click(driver, guidebtn);
                //Go to the "Films" or "Movies" tab
               By music=By.xpath("//yt-formatted-string[text()='Music']");
                //clcik on music
                click(driver,music);
                WebElement  ele= driver.findElement(By.xpath("//ytd-two-column-browse-results-renderer[@page-subtype='music']//ytd-rich-section-renderer[1]//ytd-rich-item-renderer[not(@hidden)][last()]"));
                String title=ele.findElement(By.xpath(".//h3")).getAttribute("title");
                System.out.println(title);
                WebElement likeele=ele.findElement(By.xpath(".//div[@class='yt-badge-shape__text']"));
                
                status=likecount(driver,likeele,count);
                 SoftAssert softassert=new SoftAssert();
                 softassert.assertTrue(status,"like count is not less than or equal to "+count);
        }

         @Test
         public void testCase04()
         {
                   //1.Navigate to Youtube
               driver.get("https://www.youtube.com/");
               By guidebtn=By.xpath("//button[@aria-label='Guide']");
               int count=56;
               boolean status=false;
              // click(driver, guidebtn);
                //Go to the "Films" or "Movies" tab
               By news=By.xpath("//yt-formatted-string[text()='News']");
                //clcik on music
                click(driver,news);
                try
                {
                        Thread.sleep(2000);
                }catch(Exception e)
                {
                        e.printStackTrace();
                }
             //   WebElement latestpostele=driver.findElement(By.xpath("//span[normalize-space(text())='Latest news posts']/ancestor::div[@id='dismissible']"));
            //  List <WebElement>  sumelement=driver.findElements(By.xpath("(//span[normalize-space(text())='Latest news posts']/ancestor::div[@id='dismissible']//span[@id='vote-count-middle'])[1]"));
               Titleoflikesinlatestpost(driver,3);
              System.out.println("Sum of first 3 posts "+sumlikecout(driver,3)); 
              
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