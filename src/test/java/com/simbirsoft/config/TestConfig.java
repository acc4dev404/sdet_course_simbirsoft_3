package com.simbirsoft.config;

import org.aeonbits.owner.Config;

/**
 * Конфигурационный интерфейс для настроек тестирования
 * Загружает настройки из файла config/local.properties
 */
@Config.Sources({"classpath:config/local.properties"})
public interface TestConfig extends Config {

    /**
     * @return Базовый URL API
     */
    @Key("url")
    String getUrl();

    /**
     * @return Базовый путь API
     */
    @Key("path")
    String getPath();
}