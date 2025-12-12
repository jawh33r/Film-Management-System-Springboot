package com.jawher.filmmanagement.repository;

import com.jawher.filmmanagement.entity.Film;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface FilmRepository extends JpaRepository<Film, Long> {
    List<Film> findByCategoryId(Long categoryId);
    List<Film> findByTitleContainingIgnoreCase(String title);
    List<Film> findByDirectorContainingIgnoreCase(String director);

    @Query("SELECT f FROM Film f ORDER BY f.createdAt DESC")
    List<Film> findAllOrderByCreatedAtDesc();

    List<Film> findByReleaseYearBetween(Integer startYear, Integer endYear);
    List<Film> findByRatingGreaterThanEqual(Double minRating);
}


