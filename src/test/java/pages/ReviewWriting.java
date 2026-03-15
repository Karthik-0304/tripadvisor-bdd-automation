package pages;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.bidi.Command;
import org.openqa.selenium.interactions.Actions;

import java.util.List;
import java.util.Set;

public class ReviewWriting extends BaseTest {

//    WebDriver driver;
//
//    public ReviewWriting(WebDriver driver){
//        this.driver=driver;
//    }

    By firstelement=By.xpath("//a[normalize-space()='Club Mahindra Puducherry']");
    By wrtreviewBtn=By.xpath("//div[@class='lvTWv f K u k']//span[contains(text(),'Write a review')]");
    By laststar=By.xpath("//span[@class='HYSjf u']//label[5]//*[name()='svg']");
    By reviewBox=By.xpath("//textarea[@id='review-text']");
    By titleBox=By.xpath("//input[@id='review-title']");
    By agreetocondi=By.xpath("//input[contains(@id,'_lithium')]");
    By cntButton=By.xpath("//button[@data-automation='submit']");
    By whodidgo=By.xpath("//span[contains(text(),'Solo')]");


    String reviewtxt="Had a wonderful stay at Club Mahindra. The rooms were clean, staff was friendly, and the overall experience was relaxing and enjoyable.";
    String titletxt="Great Stay Here";

    public void clickfristele(){
        clickBy(firstelement);
    }

    public void windowhandleing(){
        Set<String> windows=driver.getWindowHandles();
        for(String window:windows){
            driver.switchTo().window(window);
        }
    }

    public void clickonreview(){
        clickBy(wrtreviewBtn);
        Set<String> windows=driver.getWindowHandles();
        for(String window:windows){
            driver.switchTo().window(window);
        }
    }

    public void starhover(){
        Actions actions=new Actions(driver);
        WebElement element=driver.findElement(laststar);
        actions.moveToElement(element).perform();
        actions.moveToElement(element).click().perform();
        clickBy(whodidgo);
    }

    public void titleandDes(){
        type(reviewBox,reviewtxt);
        type(titleBox,titletxt);
    }

    public void cntBtn(){
        clickBy(agreetocondi);
        clickBy(cntButton);
    }




}
