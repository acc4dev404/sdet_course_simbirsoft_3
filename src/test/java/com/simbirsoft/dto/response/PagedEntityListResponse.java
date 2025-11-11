package com.simbirsoft.dto.response;

import java.util.List;

/**
 * DTO для ответа с пагинированным списком сущностей
 * Используется для эндпоинта /getAll с фильтрами
 */
public class PagedEntityListResponse {

    /**
     * Список сущностей
     */
    private List<EntityResponse> entity;

    /**
     * Текущая страница
     */
    private Integer page;

    /**
     * Количество элементов на странице
     */
    private Integer perPage;

    // Конструкторы
    public PagedEntityListResponse() {}

    public PagedEntityListResponse(List<EntityResponse> entity, Integer page, Integer perPage) {
        this.entity = entity;
        this.page = page;
        this.perPage = perPage;
    }

    // Геттеры и сеттеры
    public List<EntityResponse> getEntity() { return entity; }
    public void setEntity(List<EntityResponse> entity) { this.entity = entity; }

    public Integer getPage() { return page; }
    public void setPage(Integer page) { this.page = page; }

    public Integer getPerPage() { return perPage; }
    public void setPerPage(Integer perPage) { this.perPage = perPage; }

    // Builder методы
    public static PagedEntityListResponseBuilder builder() {
        return new PagedEntityListResponseBuilder();
    }

    public static class PagedEntityListResponseBuilder {
        private List<EntityResponse> entity;
        private Integer page;
        private Integer perPage;

        public PagedEntityListResponseBuilder entity(List<EntityResponse> entity) {
            this.entity = entity;
            return this;
        }

        public PagedEntityListResponseBuilder page(Integer page) {
            this.page = page;
            return this;
        }

        public PagedEntityListResponseBuilder perPage(Integer perPage) {
            this.perPage = perPage;
            return this;
        }

        public PagedEntityListResponse build() {
            return new PagedEntityListResponse(entity, page, perPage);
        }
    }

    @Override
    public String toString() {
        return "PagedEntityListResponse{" +
                "entity=" + entity +
                ", page=" + page +
                ", perPage=" + perPage +
                '}';
    }
}