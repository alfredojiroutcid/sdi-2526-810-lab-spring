package com.uniovi.sdi.sdi2526810labspring;

import com.uniovi.sdi.sdi2526810labspring.pageobjects.PO_LoginView;
import com.uniovi.sdi.sdi2526810labspring.pageobjects.PO_View;
import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ComplementariosTest {
    static String PathFirefox = "C:\\Program Files\\Mozilla Firefox\\firefox.exe";
    //static String Geckodriver = "C:\\Path\\geckodriver-v0.30.0-win64.exe";
    static String Geckodriver = "C:\\Users\\fredo\\Desktop\\UNIOVI\\4\\2o cuatri\\SDI\\LAB\\sesion06\\PL-SDI-Sesión6-material\\geckodriver-v0.30.0-win64.exe";

    //Común a Windows y a MACOSX
    static WebDriver driver = getDriver(PathFirefox, Geckodriver);
    static String URL = "http://localhost:8090";

    public static WebDriver getDriver(String PathFirefox, String Geckodriver) {
        System.setProperty("webdriver.firefox.bin", PathFirefox);
        System.setProperty("webdriver.gecko.driver", Geckodriver);
        driver = new FirefoxDriver();
        return driver;
    }

    @BeforeEach
    public void setUp(){
        driver.navigate().to(URL);
    }
    //Después de cada prueba se borran las cookies del navegador
    @AfterEach
    public void tearDown(){
        driver.manage().deleteAllCookies();
    }
    //Antes de la primera prueba
    @BeforeAll
    static public void begin() {}
    //Al finalizar la última prueba
    @AfterAll
    static public void end() {
        //Cerramos el navegador al finalizar las pruebas
        driver.quit();
    }
    /*
    Comprobamos que pueda acceder el ADMIN al endpoint
     */
    @Test
    @Order(1)
    public void PruebaComplementaria1() {
        PO_LoginView.loginAndCheck(driver, "99999988F", "123456", "99999988F");
        driver.get("http://localhost:8090/departments/add");
        driver.findElement(By.cssSelector("a[href='/logout']")).click();
        assertTrue(driver.findElement(By.xpath("//*[contains(text(),'Identifícate')]")).isDisplayed());
    }
    /*
        Comprobamos que no pueda acceder el alumndo al endpoint
         */
    @Test
    @Order(2)
    public void PruebaComplementaria2() {
        PO_LoginView.loginAndCheck(driver, "99999990A", "123456", "99999990A");

        driver.get("http://localhost:8090/departments/add");

        PO_View.checkElementBy(driver, "text", "403");
    }
    /*
        Comprobamos que pueda meter un departamento valido
         */
    @Test
    @Order(3)
    public void PruebaComplementaria3() {
        PO_LoginView.loginAndCheck(driver, "99999988F", "123456", "99999988F");

        driver.get("http://localhost:8090/departments/add");

        driver.findElement(By.id("code")).clear();
        driver.findElement(By.id("code")).sendKeys("DEP999");

        driver.findElement(By.id("name")).clear();
        driver.findElement(By.id("name")).sendKeys("Matematicas");

        driver.findElement(By.id("faculty")).clear();
        driver.findElement(By.id("faculty")).sendKeys("Facultad Ciencia");

        driver.findElement(By.id("phone")).clear();
        driver.findElement(By.id("phone")).sendKeys("123456789");

        driver.findElement(By.id("professors")).clear();
        driver.findElement(By.id("professors")).sendKeys("10");

        driver.findElement(By.cssSelector("button[type='submit']")).click();

        PO_View.checkElementBy(driver, "text", "DEP999");
        driver.findElement(By.cssSelector("a[href='/logout']")).click();
        assertTrue(driver.findElement(By.xpath("//*[contains(text(),'Identifícate')]")).isDisplayed());

    }
    /*
        Comprobamos que no pueda meter un departamento invalido
         */
    @Test
    @Order(4)
    public void PruebaComplementaria4() {
        PO_LoginView.loginAndCheck(driver, "99999988F", "123456", "99999988F");

        driver.get("http://localhost:8090/departments/add");

        driver.findElement(By.id("code")).sendKeys("AB");
        driver.findElement(By.id("name")).sendKeys("In");
        driver.findElement(By.id("faculty")).sendKeys("EII");
        driver.findElement(By.id("phone")).sendKeys("-1");
        driver.findElement(By.id("professors")).sendKeys("-3");

        driver.findElement(By.cssSelector("button[type='submit']")).click();

        PO_View.checkElementBy(driver, "text", "El código debe tener al menos 3 caracteres");
        PO_View.checkElementBy(driver, "text", "El nombre debe tener al menos 3 caracteres");
        PO_View.checkElementBy(driver, "text", "La facultad debe tener al menos 5 caracteres");
        PO_View.checkElementBy(driver, "text", "El teléfono debe ser un número positivo");
        PO_View.checkElementBy(driver, "text", "El número de profesores no puede ser negativo");

        driver.findElement(By.cssSelector("a[href='/logout']")).click();
        assertTrue(driver.findElement(By.xpath("//*[contains(text(),'Identifícate')]")).isDisplayed());

    }
    /*
        Comprobamos que no se pueda añadir un departamento con campos vacíos
         */
    @Test
    @Order(5)
    public void PruebaComplementaria5() {
        PO_LoginView.loginAndCheck(driver, "99999988F", "123456", "99999988F");

        driver.get("http://localhost:8090/departments/add");

        driver.findElement(By.id("phone")).sendKeys("-1");
        driver.findElement(By.id("professors")).sendKeys("-2");

        driver.findElement(By.cssSelector("button[type='submit']")).click();

        PO_View.checkElementBy(driver, "text", "Este campo no puede ser vacío.");
        PO_View.checkElementBy(driver, "text", "El teléfono debe ser un número positivo");
        PO_View.checkElementBy(driver, "text", "El número de profesores no puede ser negativo");
        driver.findElement(By.cssSelector("a[href='/logout']")).click();
        assertTrue(driver.findElement(By.xpath("//*[contains(text(),'Identifícate')]")).isDisplayed());

    }
}
