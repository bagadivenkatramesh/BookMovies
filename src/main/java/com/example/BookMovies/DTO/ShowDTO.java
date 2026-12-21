package com.example.BookMovies.DTO;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ShowDTO {
    @NotNull(message = "Show time is required")
    @Future(message = "Show time must be in the future")
    private LocalDateTime time;

    @NotNull(message = "Ticket price is required")
    @DecimalMin(value = "0.0", inclusive = false,
            message = "Ticket price must be greater than 0")
    private Double price;

    @NotNull(message = "Movie ID is required")
    @Positive(message = "Movie ID must be greater than 0")
    private Long movieId;

    @NotNull(message = "Theater ID is required")
    @Positive(message = "Theater ID must be greater than 0")
    private Long theaterId;
}
