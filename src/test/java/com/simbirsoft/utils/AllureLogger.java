package com.simbirsoft.utils;

import io.qameta.allure.Allure;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

/**
 * Утилитарный класс для логирования запросов и ответов в Allure отчеты.
 * Предоставляет методы для добавления детальной информации о HTTP запросах и ответах в отчеты Allure.
 *
 * @author SimbirSoft
 * @version 1.0
 */
public final class AllureLogger {

    /**
     * Приватный конструктор для предотвращения создания экземпляров утилитного класса.
     */
    private AllureLogger() {
        throw new UnsupportedOperationException("Утилитный класс не может быть инстанциирован");
    }

    /**
     * Логирует информацию о HTTP запросе в Allure отчет.
     * Включает метод запроса, заголовки и тело запроса (если присутствует).
     *
     * @param requestSpecification спецификация запроса RestAssured для логирования
     * @throws NullPointerException если requestSpecification равен null
     */
    public static void logRequest(RequestSpecification requestSpecification) {
        if (requestSpecification == null) {
            throw new IllegalArgumentException("RequestSpecification не может быть null");
        }

        Allure.addAttachment("Request",
                "Method: " + requestSpecification.toString() + "\n" +
                        "Headers: " + requestSpecification.toString() + "\n" +
                        "Body: " + (requestSpecification.toString().contains("body") ?
                        requestSpecification.toString() : "No body"));
    }

    /**
     * Логирует информацию о HTTP ответе в Allure отчет.
     * Включает статус код, заголовки и тело ответа.
     *
     * @param response объект ответа RestAssured для логирования
     * @throws NullPointerException если response равен null
     */
    public static void logResponse(Response response) {
        if (response == null) {
            throw new IllegalArgumentException("Response не может быть null");
        }

        Allure.addAttachment("Response",
                "Status: " + response.getStatusCode() + "\n" +
                        "Headers: " + response.getHeaders() + "\n" +
                        "Body: " + response.getBody().asString());
    }

    /**
     * Логирует произвольное информационное сообщение в Allure отчет.
     * Может использоваться для добавления любой текстовой информации в отчет.
     *
     * @param message сообщение для логирования
     * @throws NullPointerException если message равен null
     */
    public static void logInfo(String message) {
        if (message == null) {
            throw new IllegalArgumentException("Message не может быть null");
        }

        Allure.addAttachment("Info", message);
    }
}