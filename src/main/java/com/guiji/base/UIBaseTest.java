package com.guiji.base;

import com.guiji.Application;
import com.guiji.entity.PropParams;
import com.guiji.pages.AddNewStudentPage;
import com.guiji.pages.BackendManagementPage;
import com.guiji.pages.LoginPage;
import com.guiji.pages.NavigatePage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.test.context.testng.AbstractTestNGSpringContextTests;
import org.testng.IHookCallBack;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

/**
 * @description:
 * @author: Jodie
 * @time: 2025/1/3
 */

@Slf4j
@SpringBootTest(classes = Application.class)
public class UIBaseTest extends AbstractTestNGSpringContextTests {

    @Autowired
    public LoginPage loginPage;

    @Autowired
    public NavigatePage navigatePage;

    @Autowired
    public BackendManagementPage backendManagementPage;

    @Autowired
    public AddNewStudentPage addNewStudentPage;

    @Override
    public void run(IHookCallBack callBack, ITestResult testResult) {
        String testName = testResult.getMethod().getMethodName();
        log.info("start run test method --> " + testName);
        // 这一步是去调用具体实现方法
        callBack.runTestMethod(testResult);
        handleTestResult(testResult);
    }

    private void handleTestResult(ITestResult testResult) {
        if (testResult.getThrowable() != null) {
            log.error("case run failed....");
        } else {
            log.info("case run  pass...");
        }
    }

    @BeforeMethod
    public void before() {
        loginPage.initDriver();
        loginPage.get(PropParams.sit);
        loginPage.login(PropParams.username, PropParams.password);
    }

    @AfterMethod
    public void after(){
        loginPage.closeBrowser();
    }

    public static void main(String[] args) {
        ApplicationContext ioc  = new AnnotationConfigApplicationContext(Application.class);
        LoginPage bean = ioc.getBean(LoginPage.class);
        System.out.println(bean);
    }
}
