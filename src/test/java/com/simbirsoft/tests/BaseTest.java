package com.simbirsoft.tests;

import com.simbirsoft.config.TestConfig;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.aeonbits.owner.ConfigFactory;
import org.junit.jupiter.api.BeforeAll;

/**
 * Базовый класс для всех API тестов
 * Содержит общую конфигурацию и настройки
 */
public abstract class BaseTest {

    /**
     * Загрузка конфигурации из properties файла
     */
    protected static final TestConfig config = ConfigFactory.create(TestConfig.class);

    /**
     * Спецификация для REST assured запросов
     */
    protected static RequestSpecification spec;

    @BeforeAll
    static void setUp() {
        spec = new RequestSpecBuilder()
                .setBaseUri(config.getUrl())
                .setBasePath(config.getPath())
                .setContentType(ContentType.JSON)
                .build();

        System.out.println("Настройка тестового окружения:");
        System.out.println("URL: " + config.getUrl());
        System.out.println("Path: " + config.getPath());
    }
}