package com.guiji.testcase;

import com.guiji.base.UIBaseTest;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.Test;

/**
 * @description:
 * @author: Jodie
 * @time: 2025/1/3
 */

@Slf4j
public class UITest extends UIBaseTest {

    @Test(description = "add new class",enabled = true )
    public void addNewClass(){
        navigatePage.clickBackendManagement();
        backendManagementPage.clickAddClass()
                .inputClassName("test")
                .inputSerialNum("2")
                .clickOptionalCourseInput()
                .clickCourseBtn()
                .clickConfirmBtn();
        backendManagementPage.getScreenshot("demo", "add_new_class");

    }

    @Test(description = "add new student", enabled = true)
    public void addNewStudent(){
        navigatePage.clickBackendManagement();
        addNewStudentPage.clickFirstClass1()
                .clickAddNewStudent()
                .inputStudentName("test1")
                .clickGenderOption(1)
                .inputAccount("123")
                .inputTicketNum("123321")
                .inputStudentID("stuId123")
                .inputStudentCode("stuCode123")
                .clickConfirm();
        backendManagementPage.getScreenshot("demo", "add_new_student");
    }

    @Test(description = "delete Student")
    public void deleteStudent(){
        navigatePage.clickBackendManagement();
        addNewStudentPage.clickFirstClass1();
        addNewStudentPage.deleteStudent();
        addNewStudentPage.getScreenshot("delete student", "delete_1");
    }

}
