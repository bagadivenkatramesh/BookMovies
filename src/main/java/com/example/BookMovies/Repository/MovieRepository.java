package com.example.BookMovies.Repository;

import com.example.BookMovies.Entity.Movie;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface MovieRepository extends JpaRepository<Movie, Long> {
    public Page<Movie> findByGenreIgnoreCase(String genre, Pageable pageable);
    public Page<Movie> findByLanguageIgnoreCase(String language, Pageable pageable);
    public Page<Movie> findByNameContainingIgnoreCase(String name, Pageable pageable);

    // Combined search and filtering with optional parameters
    @Query(
            value = """
                SELECT m FROM Movie m
                WHERE (:keyword IS NULL OR
                       LOWER(m.name) LIKE LOWER(CONCAT('%', :keyword, '%')))
                AND (:genre IS NULL OR
                     LOWER(m.genre) = LOWER(:genre))
                AND (:language IS NULL OR
                     LOWER(m.language) = LOWER(:language))
                """,
            countQuery = """
                SELECT COUNT(m) FROM Movie m
                WHERE (:keyword IS NULL OR
                       LOWER(m.name) LIKE LOWER(CONCAT('%', :keyword, '%')))
                AND (:genre IS NULL OR
                     LOWER(m.genre) = LOWER(:genre))
                AND (:language IS NULL OR
                     LOWER(m.language) = LOWER(:language))
                """
    )
    Page<Movie> findMoviesByFilters(
            @Param("keyword") String keyword,
            @Param("genre") String genre,
            @Param("language") String language,
            Pageable pageable
    );
}
