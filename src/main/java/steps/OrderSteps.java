package steps;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import model.OrderModel;

import static data.OrderData.*;
import static io.restassured.RestAssured.given;

public class OrderSteps {
    @Step("Создаем заказ")
    public static Response createOrder(OrderModel order) {
        return given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(order)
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

    @Step("Отменяем заказ")
    public static void cancelOrder(int actual){
        String track = String.valueOf(actual);
        given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(track)
                .when()
                .put(CANCEL_ORDER);
    }
}