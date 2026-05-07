import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import model.CourierModel;
import org.junit.Test;

import static data.CourierData.*;
import static java.net.HttpURLConnection.*;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.notNullValue;
import static steps.CourierSteps.*;

public class LoginCourierTest extends BaseApiTest {

    private CourierModel courier;

    @Test
    @DisplayName("Курьер может авторизоваться")
    @Description("Проверяем, что при передаче корректных логина и пароля возвращается id - 200 OK и id")
    public void testCourierLoginSuccess() {
        courier = new CourierModel(generateLogin(), generatePassword(), generateFirstName());
        createCourier(courier);
        courierId = getCourierId(courier);

        loginCourier(courier)
                .then()
                .statusCode(HTTP_OK)
                .body("id", notNullValue());
    }

    @Test
    @DisplayName("Система возвращает ошибку, если не указать логин")
    @Description("Проверяем, что при передаче данных без логина система возвращает ошибку - 400 Bad Request и \"Недостаточно данных для входа\"")
    public void testLoginWithoutLogin() {
        CourierModel courierWithoutLogin = new CourierModel(null, generatePassword(), generateFirstName());

        loginCourier(courierWithoutLogin)
                .then()
                .statusCode(HTTP_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для входа"));
    }

    @Test
    @DisplayName("Система возвращает ошибку, если не указать пароль")
    @Description("Проверяем, что при передаче данных без пароля система возвращает ошибку - 400 Bad Request и \"Недостаточно данных для входа\"")
    public void testLoginWithoutPassword() {
        CourierModel courierWithoutPassword = new CourierModel(generateLogin(), null, generateFirstName());

        loginCourier(courierWithoutPassword)
                .then()
                .statusCode(HTTP_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для входа"));
    }

    @Test
    @DisplayName("Система возвращает ошибку, если указать несуществующий логин/пароль")
    @Description("Проверяем, что при передаче несуществующего логина/пароля система возвращает ошибку - 404 Not Found и \"Учетная запись не найдена\"")
    public void testLoginWithWrongData() {
        CourierModel nonExistingCourier = new CourierModel(generateNonExistingLogin(), generatePassword(), generateFirstName());

        loginCourier(nonExistingCourier)
                .then()
                .statusCode(HTTP_NOT_FOUND)
                .body("message", equalTo("Учетная запись не найдена"));
    }
}
