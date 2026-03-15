package base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.LandingPage;

import java.nio.file.WatchEvent;
import java.time.Duration;

public class BaseTest {
    public static WebDriver driver;
//    public LandingPage landingPage;

    public WebDriver initalize(){
        WebDriverManager.chromedriver().setup();
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        return driver;
    }

    public void setup(){
        driver=initalize();
    }

    public void waitelem(By by){
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOfElementLocated(by));
    }

    public void load(String txt){
        driver.get(txt);
    }

    public void clickBy(By by){
        waitelem(by);
        driver.findElement(by).click();
    }

    public void type(By by,String text){
        waitelem(by);
        driver.findElement(by).sendKeys("text");
    }

    public void tearDown(){
        driver.quit();
    }
}
