package api;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class AnaBookingPutTest {

    private String token;
    private int bookingId;

    @BeforeClass
    public void setUp() {
        RestAssured.baseURI = "https://restful-booker.herokuapp.com";

        // 1. Obtener token de autenticación
        token = given()
                .contentType(ContentType.JSON)
                .body("{ \"username\": \"admin\", \"password\": \"password123\" }")
                .when()
                .post("/auth")
                .then()
                .statusCode(200)
                .extract()
                .path("token");

        // 2. Crear una reserva para tener un ID válido que luego actualizaremos
        bookingId = given()
                .contentType(ContentType.JSON)
                .body("{ \"firstname\": \"Ana\", \"lastname\": \"Cusi\", \"totalprice\": 100, " +
                        "\"depositpaid\": true, \"bookingdates\": { \"checkin\": \"2026-01-01\", " +
                        "\"checkout\": \"2026-01-05\" }, \"additionalneeds\": \"Breakfast\" }")
                .when()
                .post("/booking")
                .then()
                .statusCode(200)
                .extract()
                .path("bookingid");
    }

    @Test
    public void actualizarReserva_conDatosValidos_retornaReservaActualizada() {
        // 3. Actualizar la reserva creada (PUT) con datos nuevos
        Response respuesta = given()
                .contentType(ContentType.JSON)
                .header("Cookie", "token=" + token)
                .body("{ \"firstname\": \"Ana Actualizada\", \"lastname\": \"Cusi\", " +
                        "\"totalprice\": 250, \"depositpaid\": false, " +
                        "\"bookingdates\": { \"checkin\": \"2026-02-01\", \"checkout\": \"2026-02-10\" }, " +
                        "\"additionalneeds\": \"Lunch\" }")
                .when()
                .put("/booking/" + bookingId)
                .then()
                .statusCode(200)
                .extract()
                .response();

        // 4. Verificar que los datos se actualizaron correctamente
        Assert.assertEquals(respuesta.path("firstname"), "Ana Actualizada",
                "El nombre debería haberse actualizado");
        Assert.assertEquals((int) respuesta.path("totalprice"), 250,
                "El precio total debería haberse actualizado a 250");
        Assert.assertEquals(respuesta.path("additionalneeds"), "Lunch",
                "Las necesidades adicionales deberían haberse actualizado");
    }

    // Caso generado con IA
    @Test
    public void actualizarParcialReserva_conPatchDatosValidos_retornaReservaActualizada() {
        // Actualizar parcialmente la reserva (PATCH) solo firstname y totalprice
        Response respuesta = given()
                .contentType(ContentType.JSON)
                .header("Cookie", "token=" + token)
                .body("{ \"firstname\": \"Ana Parcial\", \"totalprice\": 350 }")
                .when()
                .patch("/booking/" + bookingId)
                .then()
                .statusCode(200)
                .extract()
                .response();

        // Verificar que los datos parciales se actualizaron correctamente
        Assert.assertEquals(respuesta.path("firstname"), "Ana Parcial",
                "El nombre debería haberse actualizado con PATCH");
        Assert.assertEquals((int) respuesta.path("totalprice"), 350,
                "El precio total debería haberse actualizado a 350 con PATCH");
    }
}