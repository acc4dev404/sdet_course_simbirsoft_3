package com.simbirsoft.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * DTO для ответа с дополнительной информацией о сущности
 * Соответствует dto.AdditionResponse из Swagger
 */
public class AdditionResponse {

    /**
     * Идентификатор дополнительной информации
     */
    private Integer id;

    /**
     * Дополнительные сведения о сущности
     */
    @JsonProperty("additional_info")
    private String additionalInfo;

    /**
     * Дополнительное число для сущности
     */
    @JsonProperty("additional_number")
    private Integer additionalNumber;

    // Конструкторы
    public AdditionResponse() {}

    public AdditionResponse(Integer id, String additionalInfo, Integer additionalNumber) {
        this.id = id;
        this.additionalInfo = additionalInfo;
        this.additionalNumber = additionalNumber;
    }

    // Геттеры и сеттеры
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getAdditionalInfo() { return additionalInfo; }
    public void setAdditionalInfo(String additionalInfo) { this.additionalInfo = additionalInfo; }

    public Integer getAdditionalNumber() { return additionalNumber; }
    public void setAdditionalNumber(Integer additionalNumber) { this.additionalNumber = additionalNumber; }

    // Builder методы
    public static AdditionResponseBuilder builder() {
        return new AdditionResponseBuilder();
    }

    public static class AdditionResponseBuilder {
        private Integer id;
        private String additionalInfo;
        private Integer additionalNumber;

        public AdditionResponseBuilder id(Integer id) {
            this.id = id;
            return this;
        }

        public AdditionResponseBuilder additionalInfo(String additionalInfo) {
            this.additionalInfo = additionalInfo;
            return this;
        }

        public AdditionResponseBuilder additionalNumber(Integer additionalNumber) {
            this.additionalNumber = additionalNumber;
            return this;
        }

        public AdditionResponse build() {
            return new AdditionResponse(id, additionalInfo, additionalNumber);
        }
    }

    @Override
    public String toString() {
        return "AdditionResponse{" +
                "id=" + id +
                ", additionalInfo='" + additionalInfo + '\'' +
                ", additionalNumber=" + additionalNumber +
                '}';
    }
}