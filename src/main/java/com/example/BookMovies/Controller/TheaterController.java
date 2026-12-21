package com.example.BookMovies.Controller;


import com.example.BookMovies.DTO.TheaterDTO;
import com.example.BookMovies.Service.TheaterService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/theater")
@Validated
public class TheaterController {
    @Autowired
    private TheaterService theaterService;

    @GetMapping("/get_theaters_by_location")
    public ResponseEntity<List<TheaterDTO>> getTheatersByLocation(@NotBlank(message = "location is required.") @RequestParam String location){
        return ResponseEntity.ok(theaterService.getTheatersByLocation(location));
    }

    @PostMapping("/add_theater")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> addTheater(@Valid @RequestBody TheaterDTO theaterDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(theaterService.addTheater(theaterDto));
    }

    @PutMapping("/update_theater/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> updateTheater(@Positive(message = "Theater ID must be a positive value") @PathVariable Long id,@Valid @RequestBody TheaterDTO theaterDto){
        return ResponseEntity.ok(theaterService.updateTheater(id, theaterDto));
    }

    @DeleteMapping("/delete_theater/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteTheater(@Positive(message = "Theater ID must be a positive value") @PathVariable Long id){
        theaterService.deleteTheater(id);
        return ResponseEntity.noContent().build();
    }
}
