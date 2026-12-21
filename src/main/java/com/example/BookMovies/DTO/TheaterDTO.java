package com.example.BookMovies.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TheaterDTO {
    @Positive(message = "Theater ID must be greater than 0")
    private Long id;

    @NotBlank(message = "Theater name is required")
    @Size(max = 150, message = "Theater name cannot exceed 150 characters")
    private String name;

    @NotBlank(message = "Theater location is required")
    @Size(max = 255, message = "Theater location cannot exceed 255 characters")
    private String location;

    @NotNull(message = "Seat capacity is required")
    @Positive(message = "Seat capacity must be greater than zero")
    private Integer seatCapacity;

    @NotBlank(message = "Screen type is required")
    @Size(max = 50, message = "Screen type cannot exceed 50 characters")
    private String screenType;
}
