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
public class AddNewStudentPage extends BasePage {

    By class1First = By.xpath("(//span[text()='1班'])[1]");

    By addStudent = By.xpath("(//span[text()='新增学生'])[1]");

    By addStudentNameInput = By.xpath("//input[@placeholder='真实姓名']");

    By male = By.xpath("(//label[text()='性别：']/following-sibling::div/div/label[1]/span[1])");

    By female = By.xpath("(//label[text()='性别：']/following-sibling::div/div/label[2]/span[1])");

    By account = By.xpath("//input[@placeholder='系统随机生成']");

    // 准考证号
    By ticketID = By.xpath("//input[@placeholder='准考证号（系统唯一）']");

    By studentID = By.xpath("//input[@placeholder='学号（校内唯一）']");

    // 学籍号
    By studentCode = By.xpath("//input[@placeholder='学籍号（系统唯一）']");

    By confirmBtn = By.xpath("(//span[text()='确 定'])[2]");

    By deleteBtn = By.xpath("(//span[text()='删除'])[1]");

    By deleteConfirmBtn = By.xpath("(//p[contains(text(), '确定要删除此学生吗')])[20]/following-sibling::div//button[2]");

    public AddNewStudentPage clickAddNewStudent() {
        click(addStudent);
        return this;
    }

    public AddNewStudentPage inputStudentName(String name) {
        input(addStudentNameInput, name);
        return this;
    }

    /**
     *
     * @param gender 1 == 男，0 == 女
     */
    public AddNewStudentPage clickGenderOption(Integer gender) {
        click(gender == 1 ? male : female);
        return this;
    }

    public AddNewStudentPage inputAccount(String content) {
        input(account, content);
        return this;
    }

    public AddNewStudentPage inputTicketNum(String content) {
        input(ticketID, content);
        return this;
    }

    public AddNewStudentPage inputStudentID(String content) {
        input(studentID, content);
        return this;
    }

    public AddNewStudentPage inputStudentCode(String content) {
        input(studentCode, content);
        return this;
    }

    public void clickConfirm() {
        click(confirmBtn);
    }

    public void deleteStudent(){
        // selenium 无法处理此处的删除按钮，需要借助js去处理点击
        executeJsClick(driver.findElement(deleteBtn));
        sleep(500);
        click(deleteConfirmBtn);
    }

    public void addNewStudent(String stuName, Integer gender, String account,
                              String ticketNum, String stuID, String stuCode) {
        click(class1First);
        clickAddNewStudent();
        inputStudentName(stuName);
        clickGenderOption(gender);
        inputAccount(account);
        inputTicketNum(ticketNum);
        inputStudentID(stuID);
        inputStudentCode(stuCode);
        clickConfirm();
    }


    public AddNewStudentPage clickFirstClass1() {
        click(class1First);
        sleep(2000);
        return this;
    }
}
