package com.example.BookMovies.Controller;

import com.example.BookMovies.DTO.MovieDTO;
import com.example.BookMovies.DTO.MovieResponseDTO;
import com.example.BookMovies.Service.MovieService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/movie")
@Validated
public class MovieController {

    @Autowired
    private MovieService movieService;

    @PostMapping("/add_movie")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> addMovie(@Valid @RequestBody MovieDTO movieDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(movieService.addMovie(movieDto));
    }

    @GetMapping("/get_all_movies")
    public ResponseEntity<Page<MovieResponseDTO>> getAllMovies(
            @PageableDefault(
                    size = 10,
                    sort = "name",
                    direction = Sort.Direction.ASC
            ) Pageable pageable){
        return ResponseEntity.ok(movieService.getAllMovies(pageable));
    }

    @GetMapping("/get_movies_by_genre")
    public ResponseEntity<Page<MovieResponseDTO>> getMoviesByGenre(@NotBlank(message = "genre is required.") @RequestParam String genre,
                                                                   @PageableDefault(
                                                                           size = 10,
                                                                           sort = "name",
                                                                           direction = Sort.Direction.ASC
                                                                   ) Pageable pageable){
        return ResponseEntity.ok(movieService.getMoviesByGenre(genre, pageable));
    }

    @GetMapping("/get_movies_by_language")
    public ResponseEntity<Page<MovieResponseDTO>> getMoviesByLanguage(@NotBlank(message = "language is required.") @RequestParam String language,
                                                                      @PageableDefault(
                                                                              size = 10,
                                                                              sort = "name",
                                                                              direction = Sort.Direction.ASC
                                                                      ) Pageable pageable){
        return ResponseEntity.ok(movieService.getMoviesByLanguage(language, pageable));
    }

    @GetMapping("/get_movie_by_title")
    public ResponseEntity<Page<MovieResponseDTO>> getMovieByTitle(@NotBlank(message = "title is required.") @RequestParam String title,
                                                                  @PageableDefault(
                                                                          size = 10,
                                                                          sort = "name",
                                                                          direction = Sort.Direction.ASC
                                                                  ) Pageable pageable){
        return ResponseEntity.ok(movieService.getMovieByTitle(title, pageable));
    }

    // Unified endpoint: search + filtering + pagination + sorting
    @GetMapping("/browse")
    public ResponseEntity<Page<MovieResponseDTO>> browseMovies(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String genre,
            @RequestParam(required = false) String language,

            @PageableDefault(
                    size = 10,
                    sort = "name",
                    direction = Sort.Direction.ASC
            ) Pageable pageable) {

        return ResponseEntity.ok(
                movieService.getMovies(
                        keyword,
                        genre,
                        language,
                        pageable
                )
        );
    }

    @GetMapping("/get_movie_by_id/{id}")
    public ResponseEntity<MovieResponseDTO> getMovieById(@Positive(message = "Movie ID must be greater than 0") @PathVariable Long id){
        return ResponseEntity.ok(movieService.getMovieById(id));
    }

    @PutMapping("/update_movie/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> updateMovie(@Positive(message = "Movie ID must be greater than 0") @PathVariable Long id, @Valid @RequestBody MovieDTO movieDto){
        return ResponseEntity.ok(movieService.updateMovie(id,movieDto));
    }

    @DeleteMapping("/delete_movie/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteMovie(@Positive(message = "Movie ID must be greater than 0") @PathVariable Long id){
        movieService.deleteMovie(id);
        return ResponseEntity.noContent().build();
    }
}
