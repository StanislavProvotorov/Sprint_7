import org.junit.Test;

import java.util.List;

import static java.net.HttpURLConnection.HTTP_OK;
import static org.hamcrest.CoreMatchers.instanceOf;
import static org.hamcrest.CoreMatchers.notNullValue;
import static org.hamcrest.Matchers.greaterThanOrEqualTo;
import static steps.OrderSteps.listOrder;

public class ListOrderTest extends BaseApiTest {

    @Test
    public void listOrderReturned() {
        listOrder()
                .then()
                .log().all()
                .statusCode(HTTP_OK)
                .body("orders", notNullValue())  // Проверяем, что поле orders существует и не null
                .body("orders", instanceOf(List.class))  // Проверяем, что orders — это список
                .body("orders.size()", greaterThanOrEqualTo(0)); // Проверяем, что размер массива >= 0
    }
}