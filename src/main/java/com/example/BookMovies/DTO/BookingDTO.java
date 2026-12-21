package com.example.BookMovies.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.util.List;

@Data
public class BookingDTO {
    @NotNull(message = "Number of seats is required")
    @Positive(message = "Number of seats must be greater than zero")
    private Integer numberOfSeats;

    @NotEmpty(message = "Seat numbers are required")
    private List<@NotBlank(message = "Seat number cannot be blank") String> seatNumbers;

    @NotNull(message = "Show ID is required")
    @Positive(message = "Show ID must be greater than zero")
    private Long showId;
}
