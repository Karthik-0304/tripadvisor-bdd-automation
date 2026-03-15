package pages;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LandingPage extends BaseTest
{
//    WebDriver driver;
//
//    public LandingPage(WebDriver driver){
//        this.driver=driver;
//    }

    By searchFiled = By.xpath("//input[@placeholder='Places to go, things to do, hotels...']");
    By framecloseing=By.xpath("//button[@aria-label='Close']//*[name()='svg']");



    public void openTripAdvisor() {
//        driver.get("https://www.tripadvisor.in/");
        load("https://www.tripadvisor.in/");
    }

    public void searchfield(){
        type(searchFiled,"Club Mahindra");
//        driver.findElement(searchFiled).sendKeys("Club Mahindra");
        driver.findElement(searchFiled).submit();
    }

    public ReviewWriting switchtoiframe(){
        driver.switchTo().frame("iframe-content");
        clickBy(framecloseing);
//        driver.findElement(framecloseing).click();
        driver.switchTo().defaultContent();
        return new ReviewWriting();
    }

}