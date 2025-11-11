package com.simbirsoft.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * DTO для запроса дополнительной информации о сущности
 * Соответствует dto.AdditionRequest из Swagger
 */
public class AdditionRequest {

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
    public AdditionRequest() {}

    public AdditionRequest(String additionalInfo, Integer additionalNumber) {
        this.additionalInfo = additionalInfo;
        this.additionalNumber = additionalNumber;
    }

    // Геттеры и сеттеры
    public String getAdditionalInfo() { return additionalInfo; }
    public void setAdditionalInfo(String additionalInfo) { this.additionalInfo = additionalInfo; }

    public Integer getAdditionalNumber() { return additionalNumber; }
    public void setAdditionalNumber(Integer additionalNumber) { this.additionalNumber = additionalNumber; }

    // Builder методы
    public static AdditionRequestBuilder builder() {
        return new AdditionRequestBuilder();
    }

    public static class AdditionRequestBuilder {
        private String additionalInfo;
        private Integer additionalNumber;

        public AdditionRequestBuilder additionalInfo(String additionalInfo) {
            this.additionalInfo = additionalInfo;
            return this;
        }

        public AdditionRequestBuilder additionalNumber(Integer additionalNumber) {
            this.additionalNumber = additionalNumber;
            return this;
        }

        public AdditionRequest build() {
            return new AdditionRequest(additionalInfo, additionalNumber);
        }
    }

    @Override
    public String toString() {
        return "AdditionRequest{" +
                "additionalInfo='" + additionalInfo + '\'' +
                ", additionalNumber=" + additionalNumber +
                '}';
    }
}