package com.simbirsoft.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * DTO для ответа с дополнительной информацией о сущности
 * Соответствует dto.AdditionResponse из Swagger
 *
 * @param id Идентификатор дополнительной информации
 * @param additionalInfo Дополнительные сведения о сущности
 * @param additionalNumber Дополнительное число для сущности
 */
@Schema(description = "DTO для ответа с дополнительной информацией о сущности")
public record AdditionResponse(
        @Schema(description = "Идентификатор дополнительной информации", example = "1")
        Integer id,

        @Schema(description = "Дополнительные сведения о сущности", example = "Пример дополнительной информации")
        @JsonProperty("additional_info")
        String additionalInfo,

        @Schema(description = "Дополнительное число для сущности", example = "42")
        @JsonProperty("additional_number")
        Integer additionalNumber
) {
    /**
     * Создает новый экземпляр AdditionResponse с помощью builder pattern
     *
     * @return builder для создания AdditionResponse
     */
    public static AdditionResponseBuilder builder() {
        return new AdditionResponseBuilder();
    }

    /**
     * Builder для создания AdditionResponse
     */
    public static class AdditionResponseBuilder {
        private Integer id;
        private String additionalInfo;
        private Integer additionalNumber;

        /**
         * Устанавливает идентификатор
         *
         * @param id идентификатор дополнительной информации
         * @return текущий builder
         */
        public AdditionResponseBuilder id(Integer id) {
            this.id = id;
            return this;
        }

        /**
         * Устанавливает дополнительную информацию
         *
         * @param additionalInfo дополнительная информация
         * @return текущий builder
         */
        public AdditionResponseBuilder additionalInfo(String additionalInfo) {
            this.additionalInfo = additionalInfo;
            return this;
        }

        /**
         * Устанавливает дополнительное число
         *
         * @param additionalNumber дополнительное число
         * @return текущий builder
         */
        public AdditionResponseBuilder additionalNumber(Integer additionalNumber) {
            this.additionalNumber = additionalNumber;
            return this;
        }

        /**
         * Создает объект AdditionResponse
         *
         * @return новый экземпляр AdditionResponse
         */
        public AdditionResponse build() {
            return new AdditionResponse(id, additionalInfo, additionalNumber);
        }
    }
}