package com.simbirsoft.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * DTO для ответа с информацией о сущности
 * Соответствует dto.EntityResponse из Swagger
 */
public class EntityResponse {

    /**
     * Идентификатор сущности
     */
    private Integer id;

    /**
     * Заголовок сущности
     */
    private String title;

    /**
     * Статус верификации сущности
     */
    private Boolean verified;

    /**
     * Массив важных чисел для сущности
     */
    @JsonProperty("important_numbers")
    private List<Integer> importantNumbers;

    /**
     * Дополнительная информация о сущности
     */
    private AdditionResponse addition;

    // Конструкторы
    public EntityResponse() {}

    public EntityResponse(Integer id, String title, Boolean verified, List<Integer> importantNumbers, AdditionResponse addition) {
        this.id = id;
        this.title = title;
        this.verified = verified;
        this.importantNumbers = importantNumbers;
        this.addition = addition;
    }

    // Геттеры и сеттеры
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public Boolean getVerified() { return verified; }
    public void setVerified(Boolean verified) { this.verified = verified; }

    public List<Integer> getImportantNumbers() { return importantNumbers; }
    public void setImportantNumbers(List<Integer> importantNumbers) { this.importantNumbers = importantNumbers; }

    public AdditionResponse getAddition() { return addition; }
    public void setAddition(AdditionResponse addition) { this.addition = addition; }

    // Builder методы
    public static EntityResponseBuilder builder() {
        return new EntityResponseBuilder();
    }

    public static class EntityResponseBuilder {
        private Integer id;
        private String title;
        private Boolean verified;
        private List<Integer> importantNumbers;
        private AdditionResponse addition;

        public EntityResponseBuilder id(Integer id) {
            this.id = id;
            return this;
        }

        public EntityResponseBuilder title(String title) {
            this.title = title;
            return this;
        }

        public EntityResponseBuilder verified(Boolean verified) {
            this.verified = verified;
            return this;
        }

        public EntityResponseBuilder importantNumbers(List<Integer> importantNumbers) {
            this.importantNumbers = importantNumbers;
            return this;
        }

        public EntityResponseBuilder addition(AdditionResponse addition) {
            this.addition = addition;
            return this;
        }

        public EntityResponse build() {
            return new EntityResponse(id, title, verified, importantNumbers, addition);
        }
    }

    @Override
    public String toString() {
        return "EntityResponse{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", verified=" + verified +
                ", importantNumbers=" + importantNumbers +
                ", addition=" + addition +
                '}';
    }
}