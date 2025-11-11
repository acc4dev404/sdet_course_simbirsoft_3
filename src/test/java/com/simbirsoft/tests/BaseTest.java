package com.simbirsoft.tests;

import com.simbirsoft.config.TestConfig;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.aeonbits.owner.ConfigFactory;
import org.junit.jupiter.api.BeforeAll;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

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
        Logger logger = LoggerFactory.getLogger(BaseTest.class);

        spec = new RequestSpecBuilder()
                .setBaseUri(config.getUrl())
                .setBasePath(config.getPath())
                .setContentType(ContentType.JSON)
                .build();

        logger.info("Настройка тестового окружения:");
        logger.info("URL: {}", config.getUrl());
        logger.info("Path: {}", config.getPath());
        logger.debug("Создана RequestSpecification: {}", spec);
    }
}