package com.simbirsoft.tests;

import com.simbirsoft.dto.request.AdditionRequest;
import com.simbirsoft.dto.request.EntityRequest;
import com.simbirsoft.dto.response.EntityListResponse;
import com.simbirsoft.dto.response.EntityResponse;
import com.simbirsoft.dto.response.PagedEntityListResponse;
import com.simbirsoft.utils.AllureLogger;
import io.qameta.allure.*;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.apache.http.HttpStatus;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;

import java.util.Arrays;
import java.util.List;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Тесты для API сущностей
 * Проверяет все основные CRUD операции
 * Параллельный запуск тестов закомментирован т.к. данный набор тестов должнен запускаться последовательно
 */
@Epic("API Tests for Entity Service")
@Feature("Entity CRUD Operations")
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
//@Execution(ExecutionMode.CONCURRENT)
public class EntityApiTests extends BaseTest {

    private Integer createdEntityId;

    @Test
    @Order(1)
    @DisplayName("1. Создание сущности - POST /create")
    @Description("Тестирование успешного создания новой сущности")
    @Severity(SeverityLevel.BLOCKER)
    @Story("Create Entity Functionality")
    public void testCreateEntity() {
        // Подготовка тестовых данных
        EntityRequest entityRequest = EntityRequest.builder()
                .title("Тестовая сущность")
                .verified(true)
                .importantNumbers(Arrays.asList(1, 2, 3, 4, 5))
                .build();

        AllureLogger.logInfo("Создание сущности с данными: " + entityRequest.toString());

        // Выполнение запроса и проверки
        createdEntityId = given(spec)
                .body(entityRequest)
                .when()
                .post("/create")
                .then()
                .log().body()
                .statusCode(HttpStatus.SC_OK)
                .extract()
                .body()
                .asString()
                .transform(body -> Integer.parseInt(body.trim()));

        AllureLogger.logInfo("Создана сущность с ID: " + createdEntityId);

        // Проверки
        assertNotNull(createdEntityId, "ID созданной сущности не должен быть null");
        assertTrue(createdEntityId > 0, "ID созданной сущности должен быть положительным числом");
    }

    @Test
    @Order(2)
    @DisplayName("2. Получение сущности по ID - GET /get/{id}")
    @Description("Тестирование успешного получения сущности по идентификатору")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Get Entity Functionality")
    public void testGetEntity() {
        // Проверка предварительных условий
        Assumptions.assumeTrue(createdEntityId != null, "Сущность должна быть создана перед получением");

        AllureLogger.logInfo("Получение сущности с ID: " + createdEntityId);

        // Выполнение запроса и проверки
        EntityResponse entityResponse = given(spec)
                .when()
                .get("/get/{id}", createdEntityId)
                .then()
                .log().body()
                .statusCode(HttpStatus.SC_OK)
                .extract()
                .as(EntityResponse.class);

        AllureLogger.logInfo("Получена сущность: " + entityResponse.toString());

        // Проверки
        assertEquals(createdEntityId, entityResponse.getId(), "ID сущности должен совпадать");
        assertNotNull(entityResponse.getTitle(), "Заголовок сущности не должен быть null");
        assertNotNull(entityResponse.getVerified(), "Статус верификации не должен быть null");
    }

    @Test
    @Order(3)
    @DisplayName("3. Получение всех сущностей - GET /getAll")
    @Description("Тестирование успешного получения списка всех сущностей")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Get All Entities Functionality")
    public void testGetAllEntities() {
        AllureLogger.logInfo("Получение списка всех сущностей");

        // Выполнение запроса и проверки
        EntityListResponse entityListResponse = given(spec)
                .when()
                .get("/getAll")
                .then()
                .log().body()
                .statusCode(HttpStatus.SC_OK)
                .extract()
                .as(EntityListResponse.class);

        AllureLogger.logInfo("Получено сущностей: " +
                (entityListResponse.getEntity() != null ? entityListResponse.getEntity().size() : 0));

        // Проверки
        assertNotNull(entityListResponse, "Ответ не должен быть null");
        assertNotNull(entityListResponse.getEntity(), "Список сущностей не должен быть null");
    }

    @Test
    @Order(4)
    @DisplayName("4. Обновление сущности - PATCH /patch/{id}")
    @Description("Тестирование успешного обновления сущности")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Update Entity Functionality")
    public void testUpdateEntity() {
        // Проверка предварительных условий
        Assumptions.assumeTrue(createdEntityId != null, "Сущность должна быть создана перед обновлением");

        // Подготовка данных для обновления
        EntityRequest updateRequest = EntityRequest.builder()
                .title("Обновленный заголовок")
                .verified(false)
                .importantNumbers(Arrays.asList(10, 20, 30))
                .addition(AdditionRequest.builder()
                        .additionalInfo("Обновленная доп. информация")
                        .additionalNumber(999)
                        .build())
                .build();

        AllureLogger.logInfo("Обновление сущности ID: " + createdEntityId + " с данными: " + updateRequest.toString());

        // Выполнение запроса на обновление
        given(spec)
                .body(updateRequest)
                .when()
                .patch("/patch/{id}", createdEntityId)
                .then()
                .log().body()
                .statusCode(HttpStatus.SC_NO_CONTENT);

        AllureLogger.logInfo("Сущность успешно обновлена");

        // Проверка что обновление применилось
        EntityResponse updatedEntity = given(spec)
                .when()
                .get("/get/{id}", createdEntityId)
                .then()
                .log().body()
                .statusCode(HttpStatus.SC_OK)
                .extract()
                .as(EntityResponse.class);

        // Проверки
        assertEquals("Обновленный заголовок", updatedEntity.getTitle(), "Заголовок должен быть обновлен");
        assertFalse(updatedEntity.getVerified(), "Статус верификации должен быть обновлен");
    }

    @Test
    @Order(5)
    @DisplayName("5. Удаление сущности - DELETE /delete/{id}")
    @Description("Тестирование успешного удаления сущности")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Delete Entity Functionality")
    public void testDeleteEntity() {
        // Проверка предварительных условий
        Assumptions.assumeTrue(createdEntityId != null, "Сущность должна быть создана перед удалением");

        AllureLogger.logInfo("Удаление сущности с ID: " + createdEntityId);

        // Выполнение запроса на удаление
        given(spec)
                .when()
                .delete("/delete/{id}", createdEntityId)
                .then()
                .log().body()
                .statusCode(HttpStatus.SC_NO_CONTENT);

        AllureLogger.logInfo("Сущность успешно удалена");

        // Проверка что сущность действительно удалена
        Response getResponse = given(spec)
                .when()
                .get("/get/{id}", createdEntityId);

        int statusCode = getResponse.getStatusCode();
        assertTrue(statusCode >= 400, "После удаления запрос должен возвращать ошибку. Код: " + statusCode);

        AllureLogger.logInfo("Подтверждение удаления - GET запрос вернул статус: " + statusCode);
    }

    @Test
    @Order(6)
    @DisplayName("6. Дополнительный тест: Создание сущности с доп. информацией")
    @Description("Тестирование создания сущности с дополнительной информацией")
    @Severity(SeverityLevel.NORMAL)
    @Story("Create Entity with Addition")
    public void testCreateEntityWithAddition() {
        // Подготовка тестовых данных с дополнительной информацией
        EntityRequest entityRequest = EntityRequest.builder()
                .title("Сущность с доп. информацией")
                .verified(true)
                .importantNumbers(Arrays.asList(100, 200, 300))
                .addition(AdditionRequest.builder()
                        .additionalInfo("Тестовая дополнительная информация")
                        .additionalNumber(777)
                        .build())
                .build();

        AllureLogger.logInfo("Создание сущности с дополнительной информацией: " + entityRequest.toString());

        // Выполнение запроса
        Integer entityId = given(spec)
                .body(entityRequest)
                .when()
                .post("/create")
                .then()
                .log().body()
                .statusCode(HttpStatus.SC_OK)
                .extract()
                .body()
                .asString()
                .transform(body -> Integer.parseInt(body.trim()));

        AllureLogger.logInfo("Создана сущность с доп. информацией, ID: " + entityId);

        // Очистка
        given(spec)
                .when()
                .delete("/delete/{id}", entityId)
                .then()
                .statusCode(HttpStatus.SC_NO_CONTENT);
    }
}