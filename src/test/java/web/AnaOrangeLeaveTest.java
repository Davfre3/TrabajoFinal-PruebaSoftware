package web;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class AnaOrangeLeaveTest {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-gpu");
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--window-size=1920,1080");
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(25));
    }

    @Test
    public void accederListaDePermisos_muestraModuloLeaveCorrectamente() throws InterruptedException {
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        WebElement campoUsuario = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.name("username"))
        );
        campoUsuario.sendKeys("Admin");
        Thread.sleep(1000); // pausa para grabación

        driver.findElement(By.name("password")).sendKeys("admin123");
        Thread.sleep(1000); // pausa para grabación

        driver.findElement(By.cssSelector("button[type='submit']")).click();
        wait.until(ExpectedConditions.urlContains("dashboard"));
        Thread.sleep(1500); // pausa para ver el dashboard

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/leave/viewLeaveList");
        Thread.sleep(1500); // pausa para ver la página cargada

        WebElement tituloLeave = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector("h6.oxd-topbar-header-breadcrumb-module"))
        );
        Assert.assertEquals(tituloLeave.getText().trim(), "Leave");
        Thread.sleep(1000);

        WebElement botonBuscar = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector("button[type='submit']"))
        );
        Assert.assertTrue(botonBuscar.isDisplayed());
        Thread.sleep(2000); // pausa final para que se vea el resultado antes de que Chrome se cierre
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}