package com.uniovi.sdi.sdi2526810labspring;

import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class Sdi2526810LabSpringApplicationTests {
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
    @Test
    @Order(1)
    void PR01() {
        Assertions.assertTrue(true);
    }

    @Test
    @Order(2)
    void PR02() {
        Assertions.assertTrue(true);
    }

    @Test
    @Order(3)
    void PR03() {
        Assertions.assertTrue(true);
    }

    @Test
    @Order(4)
    void PR04() {
        Assertions.assertTrue(true);
    }

    @Test
    @Order(5)
    void PR05() {
        Assertions.assertTrue(true);
    }

    @Test
    @Order(6)
    void PR06() {
        Assertions.assertTrue(true);
    }

    @Test
    @Order(7)
    void PR07() {
        Assertions.assertTrue(true);
    }

    @Test
    @Order(8)
    void PR08() {
        Assertions.assertTrue(true);
    }

    @Test
    @Order(9)
    void PR09() {
        Assertions.assertTrue(true);
    }

    @Test
    @Order(10)
    void PR10() {
        Assertions.assertTrue(true);
    }

}
