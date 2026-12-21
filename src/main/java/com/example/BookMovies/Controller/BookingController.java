package com.example.BookMovies.Controller;

import com.example.BookMovies.DTO.BookingDTO;
import com.example.BookMovies.DTO.BookingResponseDTO;
import com.example.BookMovies.Entity.Booking;
import com.example.BookMovies.Entity.BookingStatus;
import com.example.BookMovies.Entity.User;
import com.example.BookMovies.Service.BookingService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/booking")
@Validated
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @PostMapping("/create_booking")
    public ResponseEntity<String> createBooking(
            @Valid @RequestBody BookingDTO bookingDto,
            @AuthenticationPrincipal User user) {
        return ResponseEntity.status(HttpStatus.CREATED).body(bookingService.createBooking(bookingDto, user));
    }

    @GetMapping("/my_bookings")
    public ResponseEntity<List<BookingResponseDTO>> getMyBookings(
            @AuthenticationPrincipal User user) {

        return ResponseEntity.ok(
                bookingService.getBookingsForUser(user.getId())
        );
    }

    @GetMapping("/get_bookings_for_show/{show_id}")
    public ResponseEntity<List<BookingResponseDTO>> getBookingsForShow(@Positive(message = "Show ID must be greater than zero") @PathVariable Long show_id){
        return ResponseEntity.ok(bookingService.getBookingsForShow(show_id));
    }

    @PutMapping("/confirm_booking/{booking_id}")
    public ResponseEntity<String> confirmBooking(@Positive(message = "Booking ID must be greater than zero") @PathVariable Long booking_id){
        return ResponseEntity.ok(bookingService.confirmBooking(booking_id));
    }

    @PutMapping("/cancel_booking/{booking_id}")
    public ResponseEntity<String> cancelBooking(@Positive(message = "Booking ID must be greater than zero") @PathVariable Long booking_id){
        return ResponseEntity.ok(bookingService.cancelBooking(booking_id));
    }

    @GetMapping("/get_bookings_by_status/{booking_status}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<BookingResponseDTO>> getBookingsByStatus(@PathVariable BookingStatus booking_status){
        return ResponseEntity.ok(bookingService.getBookingsByStatus(booking_status));
    }
}
