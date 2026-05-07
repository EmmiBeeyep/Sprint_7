package steps;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import model.CourierModel;

import static data.CourierData.*;
import static steps.BaseSteps.getSpec;

public class CourierSteps {

    @Step("Создание курьера")
    public static Response createCourier(CourierModel courier) {
        return getSpec()
                .body(courier)
                .when()
                .post(CREATE_COURIER_PATH)
                .then()
                .extract().response();
    }

    @Step("Логин курьера")
    public static Response loginCourier(CourierModel courier) {
        return getSpec()
                .body(courier)
                .when()
                .post(LOGIN_COURIER_PATH)
                .then()
                .extract().response();
    }

    @Step("Удаление курьера по id")
    public static Response deleteCourier(int id) {
        return getSpec()
                .when()
                .delete(DELETE_COURIER_PATH + id)
                .then()
                .extract().response();
    }

    @Step("Получение id курьера")
    public static int getCourierId(CourierModel courier) {
        return loginCourier(courier)
                .then()
                .extract()
                .path("id");
    }
}