package com.simbirsoft.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;

/**
 * DTO для ответа с пагинированным списком сущностей
 * Используется для эндпоинта /getAll с фильтрами
 *
 * @param entity Список сущностей
 * @param page Текущая страница
 * @param perPage Количество элементов на странице
 */
@Schema(description = "DTO для ответа с пагинированным списком сущностей")
public record PagedEntityListResponse(
        @Schema(description = "Список сущностей")
        List<EntityResponse> entity,

        @Schema(description = "Текущая страница", example = "1")
        Integer page,

        @Schema(description = "Количество элементов на странице", example = "10")
        Integer perPage
) {
    /**
     * Создает новый экземпляр PagedEntityListResponse с помощью builder pattern
     *
     * @return builder для создания PagedEntityListResponse
     */
    public static PagedEntityListResponseBuilder builder() {
        return new PagedEntityListResponseBuilder();
    }

    /**
     * Builder для создания PagedEntityListResponse
     */
    public static class PagedEntityListResponseBuilder {
        private List<EntityResponse> entity;
        private Integer page;
        private Integer perPage;

        /**
         * Устанавливает список сущностей
         *
         * @param entity список сущностей
         * @return текущий builder
         */
        public PagedEntityListResponseBuilder entity(List<EntityResponse> entity) {
            this.entity = entity;
            return this;
        }

        /**
         * Устанавливает номер страницы
         *
         * @param page номер страницы
         * @return текущий builder
         */
        public PagedEntityListResponseBuilder page(Integer page) {
            this.page = page;
            return this;
        }

        /**
         * Устанавливает количество элементов на странице
         *
         * @param perPage количество элементов на странице
         * @return текущий builder
         */
        public PagedEntityListResponseBuilder perPage(Integer perPage) {
            this.perPage = perPage;
            return this;
        }

        /**
         * Создает объект PagedEntityListResponse
         *
         * @return новый экземпляр PagedEntityListResponse
         */
        public PagedEntityListResponse build() {
            return new PagedEntityListResponse(entity, page, perPage);
        }
    }
}