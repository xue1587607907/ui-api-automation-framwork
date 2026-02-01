package com.guiji.pages;

import com.guiji.base.BasePage;
import org.openqa.selenium.By;
import org.springframework.stereotype.Component;

/**
 * @description:
 * @author: Jodie
 * @time: 2025/1/3
 */

@Component
public class NavigatePage extends BasePage {

    By backendManagement = By.xpath("//li[contains(text(),'后台管理')]");

    public void clickBackendManagement(){
        click(backendManagement);
        sleep(5000);
    }

}
