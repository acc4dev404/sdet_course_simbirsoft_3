package com.simbirsoft.utils;

import io.qameta.allure.Allure;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

/**
 * Утилитарный класс для логирования в Allure отчеты
 */
public class AllureLogger {

    /**
     * Логирует запрос в Allure отчет
     * @param requestSpecification спецификация запроса
     */
    public static void logRequest(RequestSpecification requestSpecification) {
        Allure.addAttachment("Request",
                "Method: " + requestSpecification.toString() + "\n" +
                        "Headers: " + requestSpecification.toString() + "\n" +
                        "Body: " + (requestSpecification.toString().contains("body") ?
                        requestSpecification.toString() : "No body"));
    }

    /**
     * Логирует ответ в Allure отчет
     * @param response объект ответа
     */
    public static void logResponse(Response response) {
        Allure.addAttachment("Response",
                "Status: " + response.getStatusCode() + "\n" +
                        "Headers: " + response.getHeaders() + "\n" +
                        "Body: " + response.getBody().asString());
    }

    /**
     * Логирует произвольное сообщение в Allure отчет
     * @param message сообщение для логирования
     */
    public static void logInfo(String message) {
        Allure.addAttachment("Info", message);
    }
}