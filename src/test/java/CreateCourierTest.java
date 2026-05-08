import static data.CourierData.*;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import model.CourierModel;
import org.junit.Test;

import static java.net.HttpURLConnection.*;
import static org.hamcrest.CoreMatchers.equalTo;
import static steps.CourierSteps.*;

public class CreateCourierTest extends BaseApiTest {

    @Test
    @DisplayName("Создание курьера с валидными данными")
    @Description("Проверяем, что при передаче всех обязательных полей с валидными данными курьер создается успешно - 201 Created и ok")
    public void testCreateCourierSuccess() {
        CourierModel courier = new CourierModel(generateLogin(), generatePassword(), generateFirstName());

        Response response = createCourier(courier);
        courierId = getCourierId(courier);

        response.then()
                .statusCode(HTTP_CREATED)
                .body("ok", equalTo(true));
    }

    @Test
    @DisplayName("Создание двух одинаковых курьеров")
    @Description("Проверяем, что при создании двух одинаковых курьеров система выдает ошибку - 409 Conflict и сообщение \"Этот логин уже используется\"")
    public void testCreateDuplicateCourier() {
        CourierModel courier = new CourierModel(generateLogin(), generatePassword(), generateFirstName());

        createCourier(courier);
        courierId = getCourierId(courier);

        createCourier(courier)
                .then()
                .statusCode(HTTP_CONFLICT)
                .body("message", equalTo("Этот логин уже используется"));
    }

    @Test
    @DisplayName("Создание курьера без логина")
    @Description("Проверяем, что при создании курьера без логина система выдает ошибку - 400 Bad Request и сообщение \"Недостаточно данных для создания учетной записи\"")
    public void testCreateCourierWithoutLogin() {
        CourierModel courier = new CourierModel(null, generatePassword(), generateFirstName());

        createCourier(courier)
                .then()
                .statusCode(HTTP_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для создания учетной записи"));
    }

    @Test
    @DisplayName("Создание курьера без пароля")
    @Description("Проверяем, что при создании курьера без пароля система выдает ошибку - 400 Bad Request и сообщение \"Недостаточно данных для создания учетной записи\"")
    public void testCreateCourierWithoutPassword() {
        CourierModel courier = new CourierModel(generateLogin(), null, generateFirstName());

        createCourier(courier)
                .then()
                .statusCode(HTTP_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для создания учетной записи"));
    }

    @Test
    @DisplayName("Создание курьера без обязательных полей")
    @Description("Проверяем, что при создании курьера без обязательных полей система выдает ошибку - 400 Bad Request и сообщение \"Недостаточно данных для создания учетной записи\"")
    public void testCreateCourierWithoutRequiredFields() {
        CourierModel courier = new CourierModel(null, null, generateFirstName());

        createCourier(courier)
                .then()
                .statusCode(HTTP_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для создания учетной записи"));
    }

}