import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;

import static java.net.HttpURLConnection.HTTP_OK;
import static org.hamcrest.CoreMatchers.notNullValue;
import static steps.OrderSteps.getOrders;

public class GetOrdersListTest extends BaseApiTest {

    @Test
    @DisplayName("Получение списка заказов")
    @Description("Проверяем, что список заказов возвращается - 200 OK и orders")
    public void testGetOrdersList() {
        getOrders()
                .then()
                .statusCode(HTTP_OK)
                .body("orders", notNullValue());
    }
}
