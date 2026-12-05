package com.cibertec;

import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.nio.file.Paths;
import java.time.Duration;

public class LoginAcmeBankTest {

    private WebDriver driver;

    @BeforeEach
    void configurarWebDriver() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        String urlPagina = Paths.get("src/test/resources/login_acmebank.html").toUri().toString();
        driver.get(urlPagina);
    }
}
