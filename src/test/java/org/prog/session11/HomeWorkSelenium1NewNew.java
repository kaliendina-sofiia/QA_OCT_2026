package org.prog.session11;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class HomeWorkSelenium1NewNew {
        @Test
    public void testAlloUa() {

            ChromeOptions chromeOptions = new ChromeOptions();
            chromeOptions.addArguments("start-maximized");
            chromeOptions.addArguments("disable-notifications");
            WebDriver driver = new ChromeDriver(chromeOptions);
            driver.get("https://allo.ua/");
            //   String alertText =  driver.switchTo().alert().getText();
            // System.out.println(alertText);
            // if(alertText.contains("")){}
            //driver.switchTo().alert().accept();
            // driver.switchTo().alert().dismiss();


            //      WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
            //    wait.until(

            WebElement search = driver.findElement(By.xpath("//*[@id=\"search-form__input\"]"));
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
            wait.until(ExpectedConditions.elementToBeClickable(search));
            search.click();
            search.sendKeys("Samsung s25");
            search.sendKeys(Keys.ENTER);
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.partialLinkText("Samsung")));

            List<String> code = new ArrayList<String>();
            code.add("//*[@id=\"__layout\"]/div/main/div[1]/div/div/div[2]/div[2]/div[1]/div/div[1]");
            code.add("//*[@id=\"__layout\"]/div/main/div[1]/div/div/div[2]/div[2]/div[2]/div/div[1]/span[2]");
            code.add("//*[@id=\"__layout\"]/div/main/div[1]/div/div/div[2]/div[2]/div[3]/div/div[1]");
            List<String> processor = new ArrayList<>();
            processor.add("//*[@id=\"__layout\"]/div/main/div[1]/div/div/div[2]/div[2]/div[1]/div/div[4]/dl[4]/dd");
            processor.add("//*[@id=\"__layout\"]/div/main/div[1]/div/div/div[2]/div[2]/div[2]/div/div[4]/dl[4]/dd");
            processor.add("//*[@id=\"__layout\"]/div/main/div[1]/div/div/div[2]/div[2]/div[3]/div/div[4]/dl[4]/dd");

            List<String> Samsung = new ArrayList<>();
            Samsung.add("//*[@id=\"__layout\"]/div/main/div[1]/div/div/div[2]/div[2]/div[1]/div/div[2]/div[1]/a/div[1]/div/picture/img");
            Samsung.add("//*[@id=\"__layout\"]/div/main/div[1]/div/div/div[2]/div[2]/div[2]/div/div[2]/div[1]/a/div[1]/div/picture/img");
            Samsung.add("//*[@id=\"__layout\"]/div/main/div[1]/div/div/div[2]/div[2]/div[3]/div/div[2]/div[1]/a/div[1]/div/picture/img");

            List<String> getCode = new ArrayList<>();
            List<String> getProcessor = new ArrayList<>();

            for (int i = 1; i < processor.size(); i++) {
                System.out.println("step"+i);

       List<WebElement> findPhones = driver.findElements(By.xpath(Samsung.get(i)));
          WebElement phone = findPhones.get(i);
                Actions action = new Actions(driver);
               action.moveToElement(phone);
                action.pause(Duration.ofSeconds(5));
                action.perform();
                WebElement findCode = phone.findElement(By.xpath (code.get(i)));
                action.moveToElement(findCode);
                action.pause(Duration.ofSeconds(5));
                action.perform();
               String GetCode = findCode.getText();
               Assert.assertFalse(GetCode.isEmpty());
               getCode.add(GetCode);

               WebElement findProcessor = phone.findElement(By.xpath(processor.get(i)));
                        action.moveToElement(findProcessor);
                        action.pause(Duration.ofSeconds(5));
                        action.perform();
                        String GetProcessor = findProcessor.getText();
                        Assert.assertFalse(GetProcessor.isEmpty());
                        getProcessor.add(GetProcessor);

}
                System.out.println( getCode);
                System.out.println(getProcessor);











//                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
//                        "")));
//              String code = phone.findElement(By.xpath(
//                      "")).getText();
//                System.out.println(code);


                //   }


//            Actions action = new Actions(driver);
//            action.moveToElement(findPhone);
//            action.pause(Duration.ofSeconds(5));
//            action.click();
//            action.perform();
//            wait.until(ExpectedConditions.visibilityOfElementLocated(By.partialLinkText("//*[@id=\"js-tabs\"]/div/div[2]/span[2]")));
//            WebElement findCode = driver.findElement(By.xpath(
//                    "//*[@id=\"js-tabs\"]/div/div[2]/span[2]"));
//            String code = findCode.getText();
//                System.out.println(code);

//            WebElement findSpecs = driver.findElement(By.xpath(
//                    "//*[@id=\"js-tabs\"]/div/div[1]/nav/ul/li[4]/a/p"));
//                    findSpecs.click();
//            WebElement findProcess = driver.findElement(By.xpath(
//                    "//*[@id=\"p-tab-specs\"]/section/div/table[4]/tbody/tr[1]/td[2]"));
//                 String processName = findProcess.getText();
//                System.out.println(findProcess);
                // driver.quit();
            }
        }

