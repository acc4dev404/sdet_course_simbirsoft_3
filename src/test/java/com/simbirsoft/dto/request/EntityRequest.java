package com.simbirsoft.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * DTO для запроса создания/обновления сущности
 * Соответствует dto.EntityRequest из Swagger
 */
public class EntityRequest {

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
    private AdditionRequest addition;

    // Конструкторы
    public EntityRequest() {}

    public EntityRequest(String title, Boolean verified, List<Integer> importantNumbers, AdditionRequest addition) {
        this.title = title;
        this.verified = verified;
        this.importantNumbers = importantNumbers;
        this.addition = addition;
    }

    // Геттеры и сеттеры
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public Boolean getVerified() { return verified; }
    public void setVerified(Boolean verified) { this.verified = verified; }

    public List<Integer> getImportantNumbers() { return importantNumbers; }
    public void setImportantNumbers(List<Integer> importantNumbers) { this.importantNumbers = importantNumbers; }

    public AdditionRequest getAddition() { return addition; }
    public void setAddition(AdditionRequest addition) { this.addition = addition; }

    // Builder методы
    public static EntityRequestBuilder builder() {
        return new EntityRequestBuilder();
    }

    public static class EntityRequestBuilder {
        private String title;
        private Boolean verified;
        private List<Integer> importantNumbers;
        private AdditionRequest addition;

        public EntityRequestBuilder title(String title) {
            this.title = title;
            return this;
        }

        public EntityRequestBuilder verified(Boolean verified) {
            this.verified = verified;
            return this;
        }

        public EntityRequestBuilder importantNumbers(List<Integer> importantNumbers) {
            this.importantNumbers = importantNumbers;
            return this;
        }

        public EntityRequestBuilder addition(AdditionRequest addition) {
            this.addition = addition;
            return this;
        }

        public EntityRequest build() {
            return new EntityRequest(title, verified, importantNumbers, addition);
        }
    }

    @Override
    public String toString() {
        return "EntityRequest{" +
                "title='" + title + '\'' +
                ", verified=" + verified +
                ", importantNumbers=" + importantNumbers +
                ", addition=" + addition +
                '}';
    }
}