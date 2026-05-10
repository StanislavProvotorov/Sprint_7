package steps;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static data.OrderData.CREATE_ORDER;
import static data.OrderData.LIST_ORDER;
import static io.restassured.RestAssured.given;

public class OrderSteps {
    @Step("Создаем заказ")
    public static Response createOrder(String json) {
        return given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(json)
                .when()
                .post(CREATE_ORDER)
                .then()
                .extract().response();
    }

    @Step("Получаем список заказов")
    public static Response listOrder() {
        return given()
                .log().all()
                .get(LIST_ORDER)
                .then()
                .extract().response();
    }
}