package com.example.BookMovies.Controller;

import com.example.BookMovies.DTO.ShowDTO;
import com.example.BookMovies.DTO.ShowResponseDTO;
import com.example.BookMovies.DTO.ShowDetailsDTO;
import com.example.BookMovies.Service.ShowService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/show")
@Validated
public class ShowController {

    @Autowired
    private ShowService showService;

    @PostMapping("/create_show")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ShowResponseDTO> createShow(@Valid @RequestBody ShowDTO showDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(showService.createShow(showDto));
    }

    @PutMapping("/update_show/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> updateShow(@Positive(message = "Show ID must be a positive value") @PathVariable Long id, @Valid @RequestBody ShowDTO showDto){
        return ResponseEntity.ok(showService.updateShow(id, showDto));
    }

    @DeleteMapping("/delete_show/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteShow(@Positive(message = "Show ID must be a positive value") @PathVariable Long id){
        showService.deleteShow(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/get_all_shows")
    public ResponseEntity<List<ShowResponseDTO>> getAllShows(){
        return ResponseEntity.ok(showService.getAllShows());
    }

    @GetMapping("/get_shows_by_movie/{movieId}")
    public ResponseEntity<List<ShowDetailsDTO>> getShowsByMovie(@Positive(message = "Movie ID must be a positive value") @PathVariable Long movieId){
        return ResponseEntity.ok(showService.getShowsByMovie(movieId));
    }

    @GetMapping("/get_shows_by_theater/{theaterId}")
    public ResponseEntity<List<ShowDetailsDTO>> getShowsByTheater(@Positive(message = "Theater ID must be a positive value") @PathVariable Long theaterId){
        return ResponseEntity.ok(showService.getShowsByTheater(theaterId));
    }

}
