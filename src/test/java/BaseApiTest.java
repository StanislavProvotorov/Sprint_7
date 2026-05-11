import io.restassured.RestAssured;
import org.junit.BeforeClass;

import static data.CourierData.*;

public class BaseApiTest {
    @BeforeClass
    public static void setup() {
        RestAssured.baseURI = BASE_URL;
    }
}