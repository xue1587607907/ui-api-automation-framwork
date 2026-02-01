package com.guiji.base;

import com.guiji.constants.Constant;
import com.guiji.utils.DateUtils;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;

/**
 * @description:
 * @author: Jodie
 * @time: 2025/1/3
 */

@Slf4j
public class BasePage {

    public static WebDriver driver;
    public static JavascriptExecutor js ;

    public void initDriver() {
        System.setProperty("webdriver.chrome.driver", Constant.CHROME_DRIVER);
        driver = new ChromeDriver();
        log.info("Maximizing browser....");
        driver.manage().window().maximize();
    }

    public void get(String url){
        driver.get(url);
        log.info("goto -->"+ url);
    }

    public WebElement findElement(By by) {
        WebDriverWait wait;
        WebElement ele;
        try {
             wait = new WebDriverWait(driver, 10);
            ele=  wait.until(ExpectedConditions.elementToBeClickable(by));
            log.info("succeed to find : " + by.toString());
            return ele;
        }catch (Exception e) {
            e.printStackTrace();
            log.error("No Found Element");
        }
        return null;
    }

    public void input(By by, String content){
        findElement(by).sendKeys(content);
        log.info("input content: "+ content);
    }

    public void click(By by){
        sleep(500);
        findElement(by).click();
        log.info("click element: "+ by.toString());
    }

    public void clear(By by){
        findElement(by).clear();
    }

    public void refreshPage(){
        driver.navigate().refresh();
    }

    public void closeBrowser(){
        driver.quit();
    }

    @SneakyThrows
    public void sleep(long s){
        Thread.sleep(s);
    }

    public void callJsScrollScreen(WebElement element){
        js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView()", element);
    }

    public void executeJsClick(WebElement element){
        js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click()", element);
    }

    @SneakyThrows
    public void getScreenshot(String screenName, String caseID){
        String time = DateUtils.getCurrentDataTime();
        File source = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
        File target = new File("screenshot/"+ caseID + "/" + screenName +"_"+ time +".png");
        FileUtils.copyFile(source, target);
    }


}
