package data;

import com.github.javafaker.Faker;

public class CourierData {

    public static final String BASE_URI = "https://qa-scooter.praktikum-services.ru";

    static Faker user = new Faker();

    public static final String CREATE_COURIER_PATH = "/api/v1/courier";
    public static final String LOGIN_COURIER_PATH = "/api/v1/courier/login";
    public static final String DELETE_COURIER_PATH = "/api/v1/courier/";

    public static final String ORDERS_PATH = "/api/v1/orders";
    public static final String CANCEL_ORDER_PATH = "/api/v1/orders/cancel";


    public static String generateLogin() {
        return user.name().lastName() + user.regexify("[0-9]{4}");
    }
    public static String generatePassword() {
        return user.regexify("[0-9]{4}");
    }
    public static String generateFirstName() {
        return user.name().firstName();
    }

    public static String generateNonExistingLogin() {
        return "nonExisting_" + generateLogin();
    }
}
