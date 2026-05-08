package steps;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import model.OrderModel;

import static data.CourierData.CANCEL_ORDER_PATH;
import static data.CourierData.ORDERS_PATH;
import static io.restassured.RestAssured.given;
import static steps.BaseSteps.getSpec;

public class OrderSteps {

    @Step("Создание заказа")
    public static Response createOrder(OrderModel order) {
        return getSpec()
                .body(order)
                .when()
                .post(ORDERS_PATH)
                .then()
                .extract().response();
    }

    @Step("Получение заказа")
    public static Response getOrders() {
        return getSpec()
                .when()
                .get(ORDERS_PATH)
                .then()
                .extract().response();
    }

    @Step("Отмена заказа")
    public static Response cancelOrder(int track) {
        return getSpec()
                .queryParam("track", track)
                .when()
                .put(CANCEL_ORDER_PATH)
                .then()
                .extract().response();
    }
}
