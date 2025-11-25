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
    public static void gotourl(WebDriver driver, String url) {
        driver.get(url);
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(
                webDriver -> ((JavascriptExecutor) webDriver).executeScript("return document.readyState")
                        .equals("complete"));
    }

    public static String getText(WebElement ele) {
        return ele.getText();
    }

    public static void visisblityOfElement(WebDriver driver, By locator) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
            WebElement status = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            if (status.isDisplayed()) {
                WebElement ele = driver.findElement(locator);
                ele.click();

            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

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

    public static List<String> checkdeatils(WebDriver driver, WebElement ele) {
        WebElement movietype = ele.findElement(By.xpath(
                ".//div[starts-with(@class,'badge-shape ')]//badge-shape[not (contains(@aria-label,'Buy or rent'))]"));
        WebElement moviecategory = ele
                .findElement(By.xpath(".//span[contains(@class,'grid-movie-renderer-metadata')]"));

        System.out.println(movietype.getText());
        String moviectegorystr = moviecategory.getText().split("[^A-Za-z]")[0].toLowerCase();
        System.out.println(moviectegorystr);
        String movietypestr = movietype.getText();
        return Arrays.asList(moviectegorystr, movietypestr);

    }

    public static void moveRightextrem(WebDriver driver, WebElement element) {

        int count = 0;
        try {
            while (element.isDisplayed()) {
                element.click();
                Thread.sleep(2000);
                count++;

            }
            System.out.println("count is------" + count);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public static int musicDetails(WebDriver driver, List<WebElement> ele) {
        int likecount = 0;
        try {

            WebElement playlistcount = ele.get(ele.size() - 1)
                    .findElement(By.xpath(".//a[contains(@class,'content-image')]"));
            System.out.println(playlistcount.getText());
            WebElement title = ele.get(ele.size() - 1)
                    .findElement(By.xpath(".//a[contains(@class,'model__title')]/span"));
            String Actualtitle = title.getText();
            System.out.println(Actualtitle);
            likecount = Integer.parseInt(playlistcount.getText().replaceAll("[^0-9]", "").trim());
            System.out.println("intgert count is :" + likecount);

        } catch (Exception e) {
            e.printStackTrace();

        }
        return likecount;
    }

    public static long sumoflikesforfisrt3posts(WebDriver driver, List<WebElement> ele,int count) {
        long sum = 0;
        try {

            for (int i = 1; i <= count; i++) {
                 WebElement text=ele.get(i).findElement(By.xpath(".//div[@id='header']"));
                 System.out.println("title of element is "+i+" "+text.getText());
                 String valuestirng=ele.get(i).findElement(By.xpath(".//span[@id='vote-count-middle']")).getText();
                 char lastchar=valuestirng.charAt(valuestirng.length()-1);
                 System.out.println(lastchar);
                long value = Integer.parseInt(valuestirng == null || valuestirng.isEmpty() ? "0" : valuestirng);
                System.out.println("value is: " + value);
                switch (lastchar) {
                    case 'k':
                        sum += value * 1000;
                        break;

                    case 'M':
                        sum += value * 100000;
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
