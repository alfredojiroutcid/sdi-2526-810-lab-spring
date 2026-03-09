package com.uniovi.sdi.sdi2526810labspring.pageobjects;

import com.uniovi.sdi.sdi2526810labspring.pageobjects.PO_NavView;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class PO_LoginView extends PO_NavView {
    static public void fillLoginForm(WebDriver driver, String dnip,  String passwordp) {
        WebElement dni = driver.findElement(By.name("username"));
        dni.click();
        dni.clear();
        dni.sendKeys(dnip);
        WebElement password = driver.findElement(By.name("password"));
        password.click();
        password.clear();
        password.sendKeys(passwordp);


        //Pulsar el boton de Alta.
        By boton = By.className("btn");
        driver.findElement(boton).click();
    }

    static public void loginAndCheck(WebDriver driver, String dnip,  String passwordp,String checkText) {
        PO_HomeView.
                clickOption(driver, "login", "class", "btn btn-primary");
        PO_LoginView.
                fillLoginForm(driver, dnip, passwordp);

        List<WebElement> result = PO_View.checkElementBy(driver, "text", checkText);

    }
    static public void logoutAndCheck(WebDriver driver) {
        String loginText = PO_HomeView
                .getP()
                    .getString("signup.message", PO_Properties.getSPANISH());
        PO_PrivateView
                .clickOption(driver, "logout", "text", loginText);
    }
}