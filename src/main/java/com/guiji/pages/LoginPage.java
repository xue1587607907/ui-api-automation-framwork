package com.guiji.pages;

import com.guiji.base.BasePage;
import org.openqa.selenium.By;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;

/**
 * @description:
 * @author: Jodie
 * @time: 2025/1/3
 */

@Component
public class LoginPage extends BasePage {

    By usernameInput = By.xpath("//input[@placeholder='请输入账户名称']");

    By passwordInput = By.xpath("//input[@placeholder='请输入密码']");

    By loginBtn = By.xpath("//span[text()='立即登录']");


    public void login(String username, String password){
        input(usernameInput, username);
        input(passwordInput, password);
        click(loginBtn);

    }

}
