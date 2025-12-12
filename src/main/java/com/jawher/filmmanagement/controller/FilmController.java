package com.jawher.filmmanagement.controller;

import com.jawher.filmmanagement.entity.Film;
import com.jawher.filmmanagement.service.FilmService;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@Path("/api/films")
public class FilmController {

    @Autowired
    private FilmService filmService;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Film> getAllFilms() {
        return filmService.getAllFilms();
    }

    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getFilmById(@PathParam("id") Long id) {
        Optional<Film> film = filmService.getFilmById(id);
        if (film.isPresent()) {
            return Response.ok(film.get()).build();
        } else {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Film createFilm(@Valid Film film) {
        return filmService.createFilm(film);
    }

    @PUT
    @Path("/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response updateFilm(@PathParam("id") Long id, @Valid Film filmDetails) {
        try {
            Film updatedFilm = filmService.updateFilm(id, filmDetails);
            return Response.ok(updatedFilm).build();
        } catch (RuntimeException e) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
    }

    @DELETE
    @Path("/{id}")
    public Response deleteFilm(@PathParam("id") Long id) {
        try {
            filmService.deleteFilm(id);
            return Response.ok().build();
        } catch (Exception e) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
    }

    @GET
    @Path("/category/{categoryId}")
    @Produces(MediaType.APPLICATION_JSON)
    public List<Film> getFilmsByCategory(@PathParam("categoryId") Long categoryId) {
        return filmService.getFilmsByCategory(categoryId);
    }

    @GET
    @Path("/search/title")
    @Produces(MediaType.APPLICATION_JSON)
    public List<Film> searchFilmsByTitle(@QueryParam("title") String title) {
        return filmService.searchFilmsByTitle(title);
    }

    @GET
    @Path("/search/director")
    @Produces(MediaType.APPLICATION_JSON)
    public List<Film> searchFilmsByDirector(@QueryParam("director") String director) {
        return filmService.searchFilmsByDirector(director);
    }

    @GET
    @Path("/year-range")
    @Produces(MediaType.APPLICATION_JSON)
    public List<Film> getFilmsByYearRange(
            @QueryParam("startYear") Integer startYear,
            @QueryParam("endYear") Integer endYear) {
        return filmService.getFilmsByYearRange(startYear, endYear);
    }

    @GET
    @Path("/rating")
    @Produces(MediaType.APPLICATION_JSON)
    public List<Film> getFilmsByMinRating(@QueryParam("minRating") Double minRating) {
        return filmService.getFilmsByMinRating(minRating);
    }
}


