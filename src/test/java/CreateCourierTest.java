import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import model.CourierModel;
import org.junit.After;
import org.junit.Test;

import static data.CourierData.*;
import static java.net.HttpURLConnection.*;
import static org.hamcrest.core.IsEqual.equalTo;
import static steps.CourierSteps.*;

public class CreateCourierTest extends BaseApiTest {

    @Test
    @DisplayName("Успешное создание учетной записи")
    @Description("Курьера можно создать с параметрами: \"логин\", \"пароль\", \"имя\", 201 Created, ok: true")
    public void testCreateCourierSuccess() {
        CourierModel courier = new CourierModel(LOGIN, PASSWORD, FIRSTNAME);

        createCourier(courier)
                .then()
                .log().all()
                .statusCode(HTTP_CREATED)
                .body("ok", equalTo(true));
    }

    @Test
    @DisplayName("Успешное создание учетной записи курьера без FirstName")
    @Description("Курьера можно создать используя параметры: \"логин\",\"пароль\", 201 Created, ok: true")
    public void testCreateCourierNoFirstName() {
        CourierModel courier = new CourierModel(LOGIN, PASSWORD, null);

        createCourier(courier)
                .then()
                .log().all()
                .statusCode(HTTP_CREATED)
                .body("ok", equalTo(true));
    }

    @Test
    @DisplayName("Не возможно создать курьера с занятым логином")
    @Description("Создаем курьера с ранее созданым логином, 409 Сonflict, message: Этот логин уже используется")
    public void testCreateTwoIdenticalCouriers() {
        CourierModel courier = new CourierModel(LOGIN, PASSWORD, FIRSTNAME);

        createCourier(courier);

        createCourier(courier)
                .then()
                .log().all()
                .statusCode(HTTP_CONFLICT)
                .body("message", equalTo("Этот логин уже используется"));
    }

    @Test
    @DisplayName("Система отработала ошибкой на создание курьера без Login")
    @Description("Создаем курьера без Login, 400 Bad Request, message: Недостаточно данных для создания учетной записи")
    public void testCreateCourierNoLogin() {
        CourierModel courier = new CourierModel(null, PASSWORD, FIRSTNAME);

        createCourier(courier)
                .then()
                .log().all()
                .statusCode(HTTP_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для создания учетной записи"));
    }

    @Test
    @DisplayName("Система отработала ошибкой на создание курьера без Password")
    @Description("Создаем курьера без Password, 400 Bad Request, message: Недостаточно данных для создания учетной записи")
    public void testCreateCourierNoPassword() {
        CourierModel courier = new CourierModel(LOGIN, null, FIRSTNAME);

        createCourier(courier)
                .then()
                .log().all()
                .statusCode(HTTP_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для создания учетной записи"));
    }

    @After
    public void cleanUp() {
        try {
            int id = idCourier(LOGIN, PASSWORD).getBody().path("id");
            if (id > 0) {
                deleteCourier(id);
            }
        } catch (Exception e) {
            System.out.println("Ошибка при очистке: " + e.getMessage());
        }
    }
}