package org.prog.session12;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import java.time.Duration;

public class TestAlloUa {
   private WebDriver driver;
   private HomeWorkSelenium2 homeWorkSelenium2;
@BeforeSuite
public void beforeSuite(){
  driver = new ChromeDriver();
  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
HomeWorkSelenium2 homeWorkSelenium2 = new HomeWorkSelenium2(driver);}
@AfterSuite
public void afterSuite(){driver.quit();}
@Test
public void testAlloUa() {
    homeWorkSelenium2.openToFullScreen();
    homeWorkSelenium2.disableNotifications();
    homeWorkSelenium2.loadPage();
    homeWorkSelenium2.searchPhones();
    homeWorkSelenium2.chooseAndClickPhone();
}
}
