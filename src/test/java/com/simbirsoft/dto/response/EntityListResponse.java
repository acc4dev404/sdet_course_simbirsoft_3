package com.simbirsoft.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;

/**
 * DTO для ответа со списком сущностей
 * Используется для эндпоинта /getAll
 *
 * @param entity Список сущностей
 */
@Schema(description = "DTO для ответа со списком сущностей")
public record EntityListResponse(
        @Schema(description = "Список сущностей")
        List<EntityResponse> entity
) {
    /**
     * Создает новый экземпляр EntityListResponse с помощью builder pattern
     *
     * @return builder для создания EntityListResponse
     */
    public static EntityListResponseBuilder builder() {
        return new EntityListResponseBuilder();
    }

    /**
     * Builder для создания EntityListResponse
     */
    public static class EntityListResponseBuilder {
        private List<EntityResponse> entity;

        /**
         * Устанавливает список сущностей
         *
         * @param entity список сущностей
         * @return текущий builder
         */
        public EntityListResponseBuilder entity(List<EntityResponse> entity) {
            this.entity = entity;
            return this;
        }

        /**
         * Создает объект EntityListResponse
         *
         * @return новый экземпляр EntityListResponse
         */
        public EntityListResponse build() {
            return new EntityListResponse(entity);
        }
    }
}