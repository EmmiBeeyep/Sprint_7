package steps;

import io.qameta.allure.Step;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class BaseSteps {

    @Step("Создание предустановленной конфигурации запроса - log + contentType")
    public static RequestSpecification getSpec() {
        return given()
                //.log().all()
                .contentType(ContentType.JSON);
    }
}
