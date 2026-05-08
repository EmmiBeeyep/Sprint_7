import io.restassured.RestAssured;
import org.junit.After;
import org.junit.BeforeClass;
import io.qameta.allure.restassured.AllureRestAssured;

import static data.CourierData.BASE_URI;
import static steps.CourierSteps.deleteCourier;

public class BaseApiTest {

    protected int courierId;

    @BeforeClass
    public static void setUp() {
        RestAssured.baseURI = BASE_URI;
        RestAssured.filters(new AllureRestAssured());
    }

    @After
    public void deleteCourierAfterTest() {
        if (courierId != 0) {
            deleteCourier(courierId);
        }
    }

}