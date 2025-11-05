package com.Exam.MidTerm.dto;


import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;


public record ProductDTO(
    @NotBlank(message = "Name is required")
    String name,


    @NotBlank
    String model,


    @Min(1900)
    @Max(2025)
    int year,


    @NotBlank
    String color
) {
}
