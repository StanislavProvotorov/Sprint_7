import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import model.CourierModel;
import org.junit.After;
import org.junit.Test;

import static data.CourierData.*;
import static java.net.HttpURLConnection.*;
import static org.hamcrest.core.IsEqual.equalTo;
import static org.junit.Assert.assertTrue;
import static steps.CourierSteps.*;

public class CourierLoginSystemTest extends BaseApiTest {
    private CourierModel courier;

    @Test
    @DisplayName("Успешная авторизация курьера")
    @Description("Запрос возвращает id при передаче параметров: \"логин\", \"пароль\", 200 ок")
    public void testCourierLoginRegisteredSystem() {
        courier = new CourierModel(LOGIN, PASSWORD);
        createCourier(courier);

        Integer actual = idCourier(courier)
                .then()
                .log().all()
                .statusCode(HTTP_OK)
                .extract()
                .path("id");
        assertTrue(actual > 0);
    }

    @Test
    @DisplayName("Система отработала ошибкой при авторизации курьера без логина")
    @Description("Запрос возвращает ошибку при передаче параметра: \"пароль\", 400 Bad Request, message: Недостаточно данных для входа")
    public void testCourierRegisteredSystemNoLogin() {
        courier = new CourierModel(null, PASSWORD, FIRSTNAME);
        createCourier(courier);

        idCourier(courier)
                .then()
                .log().all()
                .statusCode(HTTP_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для входа"));
    }

    @Test
    @DisplayName("Система отработала ошибкой при авторизации курьера без пароля")
    @Description("Запрос возвращает ошибку при передаче параметра: \"логин\", 400 Bad Request, message: Недостаточно данных для входа")
    public void testCourierRegisteredSystemNoPassword() {
        courier = new CourierModel(LOGIN, null, FIRSTNAME);
        createCourier(courier);

        idCourier(courier)
                .then()
                .log().all()
                .statusCode(HTTP_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для входа"));
    }

    @Test
    @DisplayName("Система отработала ошибкой при авторизации курьера с несуществующем паролем")
    @Description("Запрос возвращает ошибку при авторизации курьера с несуществующем паролем: 400 Bad Request, message: Учетная запись не найдена")
    public void testCourierRegisteredSystemNonExistentPassword() {
        courier = new CourierModel(LOGIN, PASSWORD, FIRSTNAME);
        createCourier(courier);
       CourierModel courier2 = new CourierModel(LOGIN,PASSWORD + "455");

        idCourier(courier2)
                .then()
                .log().all()
                .statusCode(HTTP_NOT_FOUND)
                .body("message", equalTo("Учетная запись не найдена"));
    }

    @Test
    @DisplayName("Система отработала ошибкой при авторизации курьера с несуществующем паролем")
    @Description("Запрос возвращает ошибку при авторизации курьера с несуществующем паролем: 400 Bad Request, message: Учетная запись не найдена")
    public void testCourierRegisteredSystemNonExistentLogin() {
        courier = new CourierModel(LOGIN, PASSWORD, FIRSTNAME);
        createCourier(courier);
        CourierModel courier2 = new CourierModel(LOGIN + "455",PASSWORD);

        idCourier(courier2)
                .then()
                .log().all()
                .statusCode(HTTP_NOT_FOUND)
                .body("message", equalTo("Учетная запись не найдена"));
    }
    @After
    public void cleanUp() {
        try {
            int id = idCourier(courier).body().path("id");
            if (id > 0) {
                deleteCourier(id);
            }
        } catch (Exception e) {
            System.out.println("Ошибка при очистке: " + e.getMessage());
        }
    }
}