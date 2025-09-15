package com.devsuperior.movieflix.repositories;

import com.devsuperior.movieflix.entities.Movie;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface MovieRepository extends JpaRepository<Movie, Long> {

    @Query(value = """
            SELECT obj FROM Movie obj JOIN FETCH obj.genre
            WHERE :genreId IS NULL or obj.genre.id = :genreId
            """, countQuery = """
            SELECT COUNT(obj) FROM Movie obj JOIN obj.genre
            WHERE :genreId IS NULL OR obj.genre.id = :genreId
            """)
    Page<Movie> searchMoviesByGenre(Long genreId, Pageable pageable);



}
