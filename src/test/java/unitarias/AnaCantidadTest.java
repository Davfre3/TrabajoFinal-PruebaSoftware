package unitarias;

import esan.ps.CalculadoraCarrito;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AnaCantidadTest {

    private CalculadoraCarrito calculadora;

    @BeforeMethod
    public void setUp() {
        // Se crea una instancia nueva antes de cada test
        calculadora = new CalculadoraCarrito();
    }

    @Test
    public void validarCantidad_conCantidadValida_retornaTrue() {
        // Cantidad dentro del rango permitido (1 a 99)s
        boolean resultado = calculadora.validarCantidad(50);
        Assert.assertTrue(resultado, "Una cantidad de 50 debería ser válida");
    }

    // Caso generado con IA
    @Test
    public void validarCantidad_casosBordeYValoresInvalidos() {
        // Límite válido inferior
        Assert.assertTrue(calculadora.validarCantidad(1), "Cantidad 1 debería ser válida (límite inferior)");

        // Límite válido superior
        Assert.assertTrue(calculadora.validarCantidad(99), "Cantidad 99 debería ser válida (límite superior)");

        // Límite inválido inferior (fuera de rango)
        Assert.assertFalse(calculadora.validarCantidad(0), "Cantidad 0 debería ser inválida (fuera de rango)");

        // Límite inválido superior (fuera de rango)
        Assert.assertFalse(calculadora.validarCantidad(100), "Cantidad 100 debería ser inválida (fuera de rango)");

        // Valor negativo
        Assert.assertFalse(calculadora.validarCantidad(-5), "Cantidad negativa -5 debería ser inválida");
    }
}