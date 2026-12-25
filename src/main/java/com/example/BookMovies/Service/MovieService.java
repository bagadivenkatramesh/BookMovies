package com.example.BookMovies.Service;

import com.example.BookMovies.DTO.MovieDTO;
import com.example.BookMovies.DTO.MovieResponseDTO;
import com.example.BookMovies.Entity.Movie;
import com.example.BookMovies.Exception.ResourceNotFoundException;
import com.example.BookMovies.Repository.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class MovieService {

    @Autowired
    private MovieRepository movieRepository;

    public String addMovie(MovieDTO movieDto){
        Movie movie = new Movie();
        movie.setName(movieDto.getName());
        movie.setDescription(movieDto.getDescription());
        movie.setGenre(movieDto.getGenre());
        movie.setLanguage(movieDto.getLanguage());
        movie.setReleaseDate(movieDto.getReleaseDate());
        movie.setDuration(movieDto.getDuration());
        movie.setPosterUrl(movieDto.getPosterUrl());

        movieRepository.save(movie);
        return "Movie created successfully";
    }

    public Page<MovieResponseDTO> getAllMovies(Pageable pageable) {
        Page<Movie> movies = movieRepository.findAll(pageable);
        return movies.map(this::convertToDTO);
    }

    public Page<MovieResponseDTO> getMoviesByGenre(String genre, Pageable pageable){
        Page<Movie> movies = movieRepository.findByGenreIgnoreCase(genre, pageable);
        return movies.map(this::convertToDTO);
    }

    public Page<MovieResponseDTO> getMoviesByLanguage(String language, Pageable pageable){
        Page<Movie> movies = movieRepository.findByLanguageIgnoreCase(language, pageable);
        return movies.map(this::convertToDTO);
    }

    public MovieResponseDTO getMovieById(Long id){
        Movie movie = movieRepository.findById(id).orElseThrow(
                ()->new ResourceNotFoundException("No movie with the id:"+id+" found.")
        );
        return convertToDTO(movie);
    }

    public Page<MovieResponseDTO> getMovieByTitle(String name, Pageable pageable){
        Page<Movie> movies = movieRepository.findByNameContainingIgnoreCase(name, pageable);
        return movies.map(this::convertToDTO);
    }

    // Combined search, filtering, pagination and sorting
    public Page<MovieResponseDTO> getMovies(
            String keyword,
            String genre,
            String language,
            Pageable pageable) {

        // Convert blank parameters to null
        keyword = normalizeParameter(keyword);
        genre = normalizeParameter(genre);
        language = normalizeParameter(language);

        Page<Movie> movies = movieRepository.findMoviesByFilters(
                keyword,
                genre,
                language,
                pageable
        );
        return movies.map(this::convertToDTO);
    }

    public String updateMovie(Long id, MovieDTO movieDto){
        Optional<Movie> movieOptional = movieRepository.findById(id);
        if(movieOptional.isPresent()){
            Movie movie = movieOptional.get();
            movie.setName(movieDto.getName());
            movie.setDescription(movieDto.getDescription());
            movie.setGenre(movieDto.getGenre());
            movie.setLanguage(movieDto.getLanguage());
            movie.setReleaseDate(movieDto.getReleaseDate());
            movie.setDuration(movieDto.getDuration());
            movie.setPosterUrl(movieDto.getPosterUrl());
            movieRepository.save(movie);
            return "Movie updated successfully";
        }else{
            throw new ResourceNotFoundException("No such movie found");
        }
    }

    public void deleteMovie(Long id){
        movieRepository.deleteById(id);
    }

    //helper method
    private MovieResponseDTO convertToDTO(Movie movie) {
        return new MovieResponseDTO(
                movie.getId(),
                movie.getName(),
                movie.getDescription(),
                movie.getGenre(),
                movie.getLanguage(),
                movie.getReleaseDate(),
                movie.getDuration(),
                movie.getPosterUrl()
        );
    }

    //helper method
    private String normalizeParameter(String parameter) {
        if (parameter == null || parameter.isBlank()) {
            return null;
        }
        return parameter.trim();
    }
}
