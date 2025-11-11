package com.simbirsoft.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;

/**
 * DTO для ответа с информацией о сущности
 * Соответствует dto.EntityResponse из Swagger
 *
 * @param id Идентификатор сущности
 * @param title Заголовок сущности
 * @param verified Статус верификации сущности
 * @param importantNumbers Массив важных чисел для сущности
 * @param addition Дополнительная информация о сущности
 */
@Schema(description = "DTO для ответа с информацией о сущности")
public record EntityResponse(
        @Schema(description = "Идентификатор сущности", example = "123")
        Integer id,

        @Schema(description = "Заголовок сущности", example = "Тестовая сущность")
        String title,

        @Schema(description = "Статус верификации сущности", example = "true")
        Boolean verified,

        @Schema(description = "Массив важных чисел для сущности")
        @JsonProperty("important_numbers")
        List<Integer> importantNumbers,

        @Schema(description = "Дополнительная информация о сущности")
        AdditionResponse addition
) {
    /**
     * Создает новый экземпляр EntityResponse с помощью builder pattern
     *
     * @return builder для создания EntityResponse
     */
    public static EntityResponseBuilder builder() {
        return new EntityResponseBuilder();
    }

    /**
     * Builder для создания EntityResponse
     */
    public static class EntityResponseBuilder {
        private Integer id;
        private String title;
        private Boolean verified;
        private List<Integer> importantNumbers;
        private AdditionResponse addition;

        /**
         * Устанавливает идентификатор сущности
         *
         * @param id идентификатор сущности
         * @return текущий builder
         */
        public EntityResponseBuilder id(Integer id) {
            this.id = id;
            return this;
        }

        /**
         * Устанавливает заголовок сущности
         *
         * @param title заголовок сущности
         * @return текущий builder
         */
        public EntityResponseBuilder title(String title) {
            this.title = title;
            return this;
        }

        /**
         * Устанавливает статус верификации
         *
         * @param verified статус верификации
         * @return текущий builder
         */
        public EntityResponseBuilder verified(Boolean verified) {
            this.verified = verified;
            return this;
        }

        /**
         * Устанавливает список важных чисел
         *
         * @param importantNumbers список важных чисел
         * @return текущий builder
         */
        public EntityResponseBuilder importantNumbers(List<Integer> importantNumbers) {
            this.importantNumbers = importantNumbers;
            return this;
        }

        /**
         * Устанавливает дополнительную информацию
         *
         * @param addition дополнительная информация
         * @return текущий builder
         */
        public EntityResponseBuilder addition(AdditionResponse addition) {
            this.addition = addition;
            return this;
        }

        /**
         * Создает объект EntityResponse
         *
         * @return новый экземпляр EntityResponse
         */
        public EntityResponse build() {
            return new EntityResponse(id, title, verified, importantNumbers, addition);
        }
    }
}