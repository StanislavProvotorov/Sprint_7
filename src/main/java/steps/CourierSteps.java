package steps;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import model.CourierModel;

import static data.CourierData.*;
import static io.restassured.RestAssured.given;

public class CourierSteps {

    @Step("Создаем курьера")
    public static Response createCourier(CourierModel courier) {
        return given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(courier)
                .when()
                .post(CREATE_COURIER_PATH)
                .then()
                .extract().response();
    }

    @Step("Получаем id курьера")
    public static Response idCourier(String LOGIN, String PASSWORD) {
        String jsonBody = String.format("{\"login\": \"%s\", \"password\": \"%s\"}", LOGIN, PASSWORD);
        return given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(jsonBody)
                .when()
                .post(ID_COURIER_PATH)
                .then()
                .extract().response();
    }

    @Step("Удаляем курьера")
    public static void deleteCourier(int id) {
        given()
                .log().all()
                .delete(DELETE_COURIER_PATH + id);
    }
}