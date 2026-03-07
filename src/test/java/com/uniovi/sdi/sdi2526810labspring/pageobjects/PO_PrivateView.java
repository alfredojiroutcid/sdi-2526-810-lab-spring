package com.uniovi.sdi.sdi2526810labspring.pageobjects;

import com.uniovi.sdi.sdi2526810labspring.util.SeleniumUtils;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class PO_PrivateView extends PO_NavView{
    static public void fillFormAddMark(WebDriver driver, int userOrder, String descriptionp, String scorep)
    {
//Esperamos 5 segundo a que carge el DOM porque en algunos equipos falla
        SeleniumUtils.waitSeconds(driver, 5);
//Seleccionamos el alumnos userOrder
        new Select(driver.findElement(By.id("user"))).selectByIndex(userOrder);
//Rellenemos el campo de descripción
        WebElement description = driver.findElement(By.name("description"));
        description.clear();
        description.sendKeys(descriptionp);
        WebElement score = driver.findElement(By.name("score"));
        score.click();
        score.clear();
        score.sendKeys(scorep);
        By boton = By.className("btn");
        driver.findElement(boton).click();
    }
    static public void fillProfessor(WebDriver driver,String dnip,String namep, String surnamep, String categoryp){
        SeleniumUtils.waitSeconds(driver, 5);
        WebElement dni = driver.findElement(By.name("dni"));
        dni.clear();
        dni.sendKeys(dnip);
        WebElement nombre = driver.findElement(By.name("name"));
        nombre.clear();
        nombre.sendKeys(namep);
        WebElement apellido = driver.findElement(By.name("surname"));
        apellido.clear();
        apellido.sendKeys(surnamep);
        WebElement categoria = driver.findElement(By.name("category"));
        categoria.clear();
        categoria.sendKeys(categoryp);
        By boton = By.className("btn");
        driver.findElement(boton).click();
    }
    static public void findAndClick(WebDriver driver,String type, String Xpad,int position) {
        List<WebElement> elements = PO_View.checkElementBy(driver, type,Xpad);
        elements.get(position).click();
    }

    static public void checkElement(WebDriver driver,String checkText,int position){
        List<WebElement> elements = PO_View.checkElementBy(driver, "text", checkText);
        Assertions.assertEquals(checkText, elements.get(position).getText());

    }
}