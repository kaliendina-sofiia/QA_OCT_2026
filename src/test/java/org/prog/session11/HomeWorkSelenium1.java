package org.prog.session11;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.sql.Driver;

public class HomeWorkSelenium1 {
        @Test
    public void testAlloUa(){

            WebDriver driver = new ChromeDriver();
            driver.get("https://allo.ua/");
         //   String alertText =  driver.switchTo().alert().getText();
           // System.out.println(alertText);
           // if(alertText.contains("")){}
            //driver.switchTo().alert().accept();
           // driver.switchTo().alert().dismiss();

            WebElement search = driver.findElement(By.xpath("//*[@id=\"search-form__input\"]"));
            search.click();
            search.sendKeys("Samsung s25");
            search.sendKeys(Keys.ENTER);
            driver.quit();
    }
}

