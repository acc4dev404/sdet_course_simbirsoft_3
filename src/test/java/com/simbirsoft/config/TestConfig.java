package com.simbirsoft.config;

import org.aeonbits.owner.Config;

/**
 * Конфигурационный интерфейс для настроек тестирования API.
 * Загружает настройки из файла config/local.properties.
 * Использует библиотеку Owner для управления конфигурацией.
 *
 */
@Config.Sources({"classpath:config/local.properties"})
public interface TestConfig extends Config {

    /**
     * Возвращает базовый URL API для тестирования.
     * Соответствует свойству 'url' в конфигурационном файле.
     *
     * @return базовый URL API в формате строки
     */
    @Key("url")
    String getUrl();

    /**
     * Возвращает базовый путь API для тестирования.
     * Соответствует свойству 'path' в конфигурационном файле.
     * Путь добавляется к базовому URL для формирования полного эндпоинта.
     *
     * @return базовый путь API в формате строки
     */
    @Key("path")
    String getPath();
}