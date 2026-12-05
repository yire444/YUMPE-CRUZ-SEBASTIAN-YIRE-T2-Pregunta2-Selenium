package com.cibertec;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.nio.file.Paths;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LoginAcmeBankTest {

    private WebDriver driver;

    @BeforeEach
    void configurarWebDriver() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        String urlPagina = Paths.get("src/main/resources/login_acmebank.html").toUri().toString();
        driver.get(urlPagina);
    }

    @Test
    void escenario1_loginExitoso() {
        driver.findElement(By.id("username")).sendKeys("admin");
        driver.findElement(By.id("password")).sendKeys("12345");
        driver.findElement(By.id("loginBtn")).click();

        WebElement mensaje = driver.findElement(By.id("mensaje"));
        assertEquals("Bienvenido, admin", mensaje.getText());
    }

    @Test
    void escenario2_credencialesInvalidas() {
        driver.findElement(By.id("username")).sendKeys("usuario_incorrecto");
        driver.findElement(By.id("password")).sendKeys("clave_incorrecta");
        driver.findElement(By.id("loginBtn")).click();

        WebElement mensaje = driver.findElement(By.id("mensaje"));
        assertEquals("Credenciales inválidas", mensaje.getText());
    }

    @Test
    void escenario3_camposVacios() {
        driver.findElement(By.id("loginBtn")).click();

        WebElement mensaje = driver.findElement(By.id("mensaje"));
        assertEquals("Todos los campos son obligatorios", mensaje.getText());
    }

    @AfterEach
    void cerrarSesion() throws InterruptedException {
        if (driver != null) {
            Thread.sleep(5000);
            driver.quit();
        }
    }
}
