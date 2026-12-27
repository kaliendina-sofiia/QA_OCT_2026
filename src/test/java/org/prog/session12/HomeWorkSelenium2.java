package org.prog.session12;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import  org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class HomeWorkSelenium2 {
    private final String OPEN_TO_FULL_SCREEN = "start-maximized";
    private final String DISABLE_NOTIFICATION = "disable-notifications";
    private final String STRING_SEARCH = "//*[@id=\"search-form__input\"]";
    private final String THIS_PHONE = "Samsung Galaxy S25 12/256GB Navy (SM-S931BDBGEUC)";
    public ChromeOptions chromeOptions = new ChromeOptions();

    public void openToFullScreen(){
        chromeOptions.addArguments(OPEN_TO_FULL_SCREEN);}
    public void disableNotifications(){
        chromeOptions.addArguments(DISABLE_NOTIFICATION);
    }
    private WebDriver driver;

    public HomeWorkSelenium2(WebDriver driver) {
        this.driver = driver;
    }

    public void loadPage(){
        driver.get("https://allo.ua/");
     }
    public void searchPhones(){
      WebElement stringSearch = driver.findElement(By.xpath(STRING_SEARCH));
        stringSearch.click();
        stringSearch.sendKeys("Samsung s25");
        stringSearch.sendKeys(Keys.ENTER);
    }
     public Actions action;
      public void chooseAndClickPhone() {
          WebElement choosePhone = driver.findElement(By.linkText(
                  THIS_PHONE));
        action.moveToElement(choosePhone);
        action.pause(Duration.ofSeconds(5));
        action.click();
        action.perform();
    }

}
