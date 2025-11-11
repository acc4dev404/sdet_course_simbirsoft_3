package com.simbirsoft.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;

/**
 * DTO для запроса создания/обновления сущности
 * Соответствует dto.EntityRequest из Swagger
 *
 * @param title Заголовок сущности
 * @param verified Статус верификации сущности
 * @param importantNumbers Массив важных чисел для сущности
 * @param addition Дополнительная информация о сущности
 */
@Schema(description = "DTO для запроса создания/обновления сущности")
public record EntityRequest(
        @Schema(description = "Заголовок сущности", example = "Тестовая сущность")
        String title,

        @Schema(description = "Статус верификации сущности", example = "true")
        Boolean verified,

        @Schema(description = "Массив важных чисел для сущности")
        @JsonProperty("important_numbers")
        List<Integer> importantNumbers,

        @Schema(description = "Дополнительная информация о сущности")
        AdditionRequest addition
) {
    /**
     * Создает новый экземпляр EntityRequest с помощью builder pattern
     *
     * @return builder для создания EntityRequest
     */
    public static EntityRequestBuilder builder() {
        return new EntityRequestBuilder();
    }

    /**
     * Builder для создания EntityRequest
     */
    public static class EntityRequestBuilder {
        private String title;
        private Boolean verified;
        private List<Integer> importantNumbers;
        private AdditionRequest addition;

        /**
         * Устанавливает заголовок сущности
         *
         * @param title заголовок сущности
         * @return текущий builder
         */
        public EntityRequestBuilder title(String title) {
            this.title = title;
            return this;
        }

        /**
         * Устанавливает статус верификации
         *
         * @param verified статус верификации
         * @return текущий builder
         */
        public EntityRequestBuilder verified(Boolean verified) {
            this.verified = verified;
            return this;
        }

        /**
         * Устанавливает список важных чисел
         *
         * @param importantNumbers список важных чисел
         * @return текущий builder
         */
        public EntityRequestBuilder importantNumbers(List<Integer> importantNumbers) {
            this.importantNumbers = importantNumbers;
            return this;
        }

        /**
         * Устанавливает дополнительную информацию
         *
         * @param addition дополнительная информация
         * @return текущий builder
         */
        public EntityRequestBuilder addition(AdditionRequest addition) {
            this.addition = addition;
            return this;
        }

        /**
         * Создает объект EntityRequest
         *
         * @return новый экземпляр EntityRequest
         */
        public EntityRequest build() {
            return new EntityRequest(title, verified, importantNumbers, addition);
        }
    }
}