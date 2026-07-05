package movil;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.net.URL;
import java.time.Duration;
import java.util.List;

public class AnaGeneralStoreTotalTest {

    private AndroidDriver driver;
    private WebDriverWait wait;

    @BeforeClass
    public void setUp() throws Exception {
        UiAutomator2Options options = new UiAutomator2Options();
        options.setDeviceName("HONOR");
        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");
        options.setAppPackage("com.androidsample.generalstore");
        options.setAppActivity("com.androidsample.generalstore.SplashActivity");
        options.setNoReset(true);
        // Evitar que Appium recurra al chromedriver para el WebView
        options.setCapability("appium:autoWebview", false);
        options.setCapability("appium:ensureWebviewsHavePages", false);
        options.setCapability("appium:chromedriverAutodownload", false);
        options.setCapability("appium:recreateChromeDriverSessions", false);
        options.setCapability("appium:nativeWebScreenshot", true);
        options.setCapability("appium:newCommandTimeout", 300);

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723/"), options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    @Test
    public void validarTotalDelCarrito_sumaCorrecta() {
        // 1. Pantalla inicial: ingresar nombre
        WebElement campoNombre = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.id("com.androidsample.generalstore:id/nameField")));
        campoNombre.sendKeys("Ana");

        // 2. Seleccionar género (radio button Female)
        driver.findElement(By.id("com.androidsample.generalstore:id/radioFemale")).click();

        // 3. Botón "Let's Shop"
        driver.findElement(By.id("com.androidsample.generalstore:id/btnLetsShop")).click();

        // 4. Agregar los dos primeros productos al carrito
        List<WebElement> botonesAgregar = wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(
                        By.id("com.androidsample.generalstore:id/productAddCart")));
        botonesAgregar.get(0).click();
        botonesAgregar.get(1).click();

        // 5. Ir al carrito
        driver.findElement(By.id("com.androidsample.generalstore:id/appbar_btn_cart")).click();

        // 6. Obtener los precios de los productos en el carrito
        List<WebElement> precios = wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(
                        By.id("com.androidsample.generalstore:id/productPrice")));

        double sumaEsperada = 0;
        for (WebElement precio : precios) {
            String textoPrecio = precio.getText().replace("$", "").trim();
            sumaEsperada += Double.parseDouble(textoPrecio);
        }

        // 7. Obtener el total mostrado en el carrito
        WebElement totalElemento = driver.findElement(
                By.id("com.androidsample.generalstore:id/totalAmountLbl"));
        String textoTotal = totalElemento.getText().replace("$", "").trim();
        double totalMostrado = Double.parseDouble(textoTotal);

        // 8. Verificar que el total coincide con la suma de los precios
        Assert.assertEquals(totalMostrado, sumaEsperada, 0.01,
                "El total del carrito debería ser igual a la suma de los precios de los productos");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}s