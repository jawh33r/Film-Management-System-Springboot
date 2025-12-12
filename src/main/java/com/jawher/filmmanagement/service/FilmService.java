package com.jawher.filmmanagement.service;

import com.jawher.filmmanagement.entity.Film;
import com.jawher.filmmanagement.repository.FilmRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class FilmService {

    @Autowired
    private FilmRepository filmRepository;

    @Autowired
    private CategoryService categoryService;

    public List<Film> getAllFilms() {
        return filmRepository.findAllOrderByCreatedAtDesc();
    }

    public Optional<Film> getFilmById(Long id) {
        return filmRepository.findById(id);
    }

    public Film createFilm(Film film) {
        // Verify category exists
        categoryService.getCategoryById(film.getCategory().getId())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        return filmRepository.save(film);
    }

    public Film updateFilm(Long id, Film filmDetails) {
        Film film = filmRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Film not found"));

        film.setTitle(filmDetails.getTitle());
        film.setDescription(filmDetails.getDescription());
        film.setDirector(filmDetails.getDirector());
        film.setReleaseYear(filmDetails.getReleaseYear());
        film.setDuration(filmDetails.getDuration());
        film.setRating(filmDetails.getRating());

        if (filmDetails.getCategory() != null) {
            categoryService.getCategoryById(filmDetails.getCategory().getId())
                    .orElseThrow(() -> new RuntimeException("Category not found"));
            film.setCategory(filmDetails.getCategory());
        }

        return filmRepository.save(film);
    }

    public void deleteFilm(Long id) {
        filmRepository.deleteById(id);
    }

    public List<Film> getFilmsByCategory(Long categoryId) {
        return filmRepository.findByCategoryId(categoryId);
    }

    public List<Film> searchFilmsByTitle(String title) {
        return filmRepository.findByTitleContainingIgnoreCase(title);
    }

    public List<Film> searchFilmsByDirector(String director) {
        return filmRepository.findByDirectorContainingIgnoreCase(director);
    }

    public List<Film> getFilmsByYearRange(Integer startYear, Integer endYear) {
        return filmRepository.findByReleaseYearBetween(startYear, endYear);
    }

    public List<Film> getFilmsByMinRating(Double minRating) {
        return filmRepository.findByRatingGreaterThanEqual(minRating);
    }
}


