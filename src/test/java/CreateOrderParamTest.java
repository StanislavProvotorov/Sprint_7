import com.google.gson.Gson;
import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import model.OrderModel;
import org.junit.After;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import static java.net.HttpURLConnection.HTTP_CREATED;
import static org.junit.Assert.assertTrue;
import static steps.OrderSteps.cancelOrder;
import static steps.OrderSteps.createOrder;

@RunWith(Parameterized.class)
public class CreateOrderParamTest extends BaseApiTest {
    private Integer actual;
    private final String firstName;
    private final String lastName;
    private final String address;
    private final String metroStation;
    private final String phone;
    private final int rentTime;
    private final String deliveryDate;
    private final String comment;
    private final String[] color;

    public CreateOrderParamTest(String firstName, String lastName, String address, String metroStation, String phone, int rentTime, String deliveryDate, String comment, String[] color) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.metroStation = metroStation;
        this.phone = phone;
        this.rentTime = rentTime;
        this.deliveryDate = deliveryDate;
        this.comment = comment;
        this.color = color;
    }

    @Parameterized.Parameters(name = "Тестовые данные: {0} {1} {2} {3} {4} {5} {6} {7} {8}")
    public static Object[][] getTest() {
        return new Object[][]{
                {"Иван", "Иванов", "Дзержинского 10", "Сокол", "+79995556666", 1, "2026-06-06", "ок", new String[]{"BLACK"}},
                {"Мария", "Петрова", "Ленина 5", "ВДНХ", "+79112223333", 3, "2026-07-15", "тихо", new String[]{"GREY"}},
                {"Алексей", "Сидоров", "Мира 20", "Курская", "+79001112222", 7, "2026-08-01", "звонок за час", new String[]{"BLACK", "GREY"}},
                {"Елена", "Козлова", "Пушкинская 15", "Таганская", "+79887776655", 2, "2026-06-20", "не беспокоить", new String[]{}},
                {"Дмитрий", "Волков", "Советская 8", "Белорусская", "+79554443322", 5, "2026-07-10", "смс-напоминание", null},
        };
    }

    @Test
    @DisplayName("Успешное создание заказа")
    @Description("Можно указать один из цветов — BLACK или GREY, оба цвета или совсем не указывать цвет, тело ответа содержит track, 201 Created")
    public void testCreateOrder() {
        Gson gson = new Gson();
        OrderModel order = new OrderModel(firstName, lastName, address, metroStation, phone,
                rentTime, deliveryDate, comment, color);
        String json = gson.toJson(order);

        actual = createOrder(json)
                .then()
                .log().all()
                .statusCode(HTTP_CREATED)
                .extract()
                .path("track");
        assertTrue(actual > 0);
    }

    @After
    public void cleanUp() {
        try {if(actual > 0){
            cancelOrder(actual);
            }
        } catch (Exception e) {
            System.out.println("Ошибка при отмене заказа: " + e.getMessage());
        }
    }
}