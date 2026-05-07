import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import model.OrderModel;
import org.junit.After;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import io.restassured.response.Response;

import static java.net.HttpURLConnection.HTTP_CREATED;
import static org.hamcrest.CoreMatchers.notNullValue;
import static steps.OrderSteps.cancelOrder;
import static steps.OrderSteps.createOrder;

@RunWith(Parameterized.class)
public class CreateOrderTest extends BaseApiTest {

    private final String[] color;
    private int track;

    @After
    public void cancelOrderAfterTest() {
        if (track != 0) {
            cancelOrder(track);
        }
    }

    public CreateOrderTest(String[] color) {
        this.color = color;
    }

    @Parameterized.Parameters
    public static Object[][] getColorData() {
        return new Object[][] {
                {new String[]{"BLACK"}},
                {new String[]{"GREY"}},
                {new String[]{"BLACK", "GREY"}},
                {null},
        };
    }

    @Test
    @DisplayName("Создание заказа с разными комбинациями цветов")
    @Description("Проверка создания заказа со всеми возможными вариантами цветов (\"BLACK\", \"GREY\", \"BLACK, GREY\", null) - 201 Created и track")
    public void testCreateOrderWithDifferentColors() {
        OrderModel order = new OrderModel(
                "Ivan",
                "Ivanov",
                "Ivanovski",
                1,
                "+77777777777",
                1,
                "2000-01-01",
                "test",
                color);

        Response response = createOrder(order);

        track = response.then()
                .extract()
                .path("track");

        response.then()
                .statusCode(HTTP_CREATED)
                .body("track", notNullValue());
    }

}