package demo.wrappers;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.*;

public class Wrappers {
    /*
     * Write your selenium wrappers here
     */

    public static void scrollAndClick(WebDriver driver, By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        WebElement ele = driver.findElement(locator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", ele);

        ele.click();
    }

    public static void click(WebDriver driver, By locator) {
        try {

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
            wait.until(ExpectedConditions.elementToBeClickable(locator));
            driver.findElement(locator).click();
            Thread.sleep(2000);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static boolean checkdeatils(WebDriver driver, WebElement ele, String moviectegory) {

        boolean status = false;
        String actualtext = ele.getText();
        System.out.println(actualtext);
        if (actualtext.contains(moviectegory)) {
            status = true;
            System.out.println(status);
        }
        return status;
    }

    public static boolean moveRightextrem(WebDriver driver, WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        boolean status = element.isDisplayed();
        boolean returnvalue = false;
        int count = 0;
        try {
            while (status) {
                element.click();
                Thread.sleep(2000);
                status = element.isDisplayed();
                returnvalue = true;
                count++;
            }
            System.out.println("rightarrow clicked " + count);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return returnvalue;
    }

    public static boolean likecount(WebDriver driver, WebElement ele, int count) {
        boolean status = false;
        try {
            String str = ele.getText();
            System.out.println(str);
            int likecount = Integer.parseInt(str.replaceAll("[^0-9]", "").trim());
            System.out.println("intgert count is :" + likecount);
            if (likecount <= count) {
                status = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
            status = false;
        }
        return status;
    }

    public static void Titleoflikesinlatestpost(WebDriver driver, int count) {
        String str = null;

        try {

            // int len=ele.size();
            // System.out.println("length ---"+len);
            for (int i = 1; i <= count; i++) {

                str =  driver.findElement(By.xpath("(//ytd-post-renderer//yt-formatted-string[@id='home-content-text'])//span["+i+"]")).getText();
                System.out.println(str);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static int sumlikecout(WebDriver driver, int count) {
        int sum = 0;
        try {

            for (int i = 1; i <= count; i++) {
                // (//span[text()='Latest news
                // posts']/ancestor::div[@id="dismissible"]//span[@id="vote-count-middle"])[2]
                Thread.sleep(3000);
                String vote = driver
                        .findElement(By.xpath("(//ytd-post-renderer//span[@id='vote-count-middle'])[" + i + "]"))
                        .getText();
                System.out.println(vote);
                String s = vote.replaceAll("[0-9]", "");
                System.out.println("string is "+vote);
                String valuestirng=vote.replaceAll("[^0-9]", "");
                System.out.println("---length is :"+valuestirng.length());
                
                int value = Integer.parseInt(valuestirng==null || valuestirng.isEmpty() ? "0":valuestirng);
                System.out.println("value is: "+value);
                switch (s) {
                    case "k":
                        sum += value * 1000;
                        break;

                    case "M": 
                        sum += value * 10000;
                        break;

                    default:
                        sum += value;
                        break;

                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return sum;
    }
}
