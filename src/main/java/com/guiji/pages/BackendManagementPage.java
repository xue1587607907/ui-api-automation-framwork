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
public class BackendManagementPage extends BasePage {

    By addClassBtn = By.xpath("(//span[text()='新增班级'])[1]");

    By classNameInput = By.xpath("//input[@placeholder='请输入班级']");

    By serialNumInput = By.xpath("//i[@class='el-icon-plus']/parent::*//following-sibling::*/input");

    By optionalCourseInput = By.xpath("//input[@placeholder='请选择']");

    By courseBtn = By.xpath("//span[text()='语文']");

    By confirmBtn =  By.xpath("(//span[text()='确 定'])[1]");

    By blankArea = By.xpath("(//span[text()='新增班级'])[2]/parent::*");


    public BackendManagementPage clickAddClass(){
        click(addClassBtn);
        return this;
    }

    public BackendManagementPage inputClassName(String className){
        input(classNameInput, className);
        return this;
    }

    public BackendManagementPage inputSerialNum(String serialNum){
        input(serialNumInput, serialNum);
        return this;
    }

    public BackendManagementPage clickOptionalCourseInput(){
        click(optionalCourseInput);
        return this;
    }

    public BackendManagementPage clickCourseBtn(){
        click(courseBtn);
        clickBlankArea();
        return this;
    }

    public void clickConfirmBtn(){
        sleep(1000);
        click(confirmBtn);
    }

    public void clickBlankArea(){
        click(blankArea);
    }

}
