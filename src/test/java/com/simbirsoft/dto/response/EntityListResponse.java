package com.simbirsoft.dto.response;

import java.util.List;

/**
 * DTO для ответа со списком сущностей
 * Используется для эндпоинта /getAll
 */
public class EntityListResponse {

    /**
     * Список сущностей
     */
    private List<EntityResponse> entity;

    // Конструкторы
    public EntityListResponse() {}

    public EntityListResponse(List<EntityResponse> entity) {
        this.entity = entity;
    }

    // Геттеры и сеттеры
    public List<EntityResponse> getEntity() { return entity; }
    public void setEntity(List<EntityResponse> entity) { this.entity = entity; }

    // Builder методы
    public static EntityListResponseBuilder builder() {
        return new EntityListResponseBuilder();
    }

    public static class EntityListResponseBuilder {
        private List<EntityResponse> entity;

        public EntityListResponseBuilder entity(List<EntityResponse> entity) {
            this.entity = entity;
            return this;
        }

        public EntityListResponse build() {
            return new EntityListResponse(entity);
        }
    }

    @Override
    public String toString() {
        return "EntityListResponse{" +
                "entity=" + entity +
                '}';
    }
}