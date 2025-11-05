package com.MidTerm.Exam.dto;


import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;



public record ProductDTO(
    @NotBlank(message = "Name is required")
    String name,


    @NotBlank
    String description,
    @Min(1)
    int stock,

    @NotBlank(message = "Unit is required")
    int unit,

    @NotBlank(message = "Price is required")
    @Min(1)
    double price
) {

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public int getStock() {
        return stock;
    }


    public int getUnit() {
        return unit;
    }

    public double getPrice() {
        return price;
    }

}
