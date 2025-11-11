package com.simbirsoft.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * DTO для запроса дополнительной информации о сущности
 * Соответствует dto.AdditionRequest из Swagger
 *
 * @param additionalInfo Дополнительные сведения о сущности
 * @param additionalNumber Дополнительное число для сущности
 */
@Schema(description = "DTO для запроса дополнительной информации о сущности")
public record AdditionRequest(
        @Schema(description = "Дополнительные сведения о сущности")
        @JsonProperty("additional_info")
        String additionalInfo,

        @Schema(description = "Дополнительное число для сущности")
        @JsonProperty("additional_number")
        Integer additionalNumber
) {
    /**
     * Создает новый экземпляр AdditionRequest с помощью builder pattern
     *
     * @return builder для создания AdditionRequest
     */
    public static AdditionRequestBuilder builder() {
        return new AdditionRequestBuilder();
    }

    /**
     * Builder для создания AdditionRequest
     */
    public static class AdditionRequestBuilder {
        private String additionalInfo;
        private Integer additionalNumber;

        /**
         * Устанавливает дополнительную информацию
         *
         * @param additionalInfo дополнительная информация
         * @return текущий builder
         */
        public AdditionRequestBuilder additionalInfo(String additionalInfo) {
            this.additionalInfo = additionalInfo;
            return this;
        }

        /**
         * Устанавливает дополнительное число
         *
         * @param additionalNumber дополнительное число
         * @return текущий builder
         */
        public AdditionRequestBuilder additionalNumber(Integer additionalNumber) {
            this.additionalNumber = additionalNumber;
            return this;
        }

        /**
         * Создает объект AdditionRequest
         *
         * @return новый экземпляр AdditionRequest
         */
        public AdditionRequest build() {
            return new AdditionRequest(additionalInfo, additionalNumber);
        }
    }
}