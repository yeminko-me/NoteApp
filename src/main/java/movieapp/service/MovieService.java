/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package movieapp.service;

import java.util.ArrayList;
import movieapp.dao.model.Actor;
import movieapp.dao.model.Director;
import movieapp.dao.model.Movie;

/**
 *
 * @author 2250499
 */
public interface MovieService {
    ArrayList<Movie> getAllMovie();
    void addMovie(String title,int year);
    void deleteMovieById(int id);
    void updateMovie(Movie movie);
    void addGenreToMovie(int movieId,int genreId);
    void addActorToMovie(int movieId,int actorId);
    void addDirectorToMovie(int movieId,int directorId);
    ArrayList<Actor>getAllActorForMovie(int movieId);
    ArrayList<Director>getAllDirectorForMovie(int movieId);
    ArrayList<Movie>getAllMovieWhichIncludeActor(int actorId);
    ArrayList<Movie>getAllMovieByDirector(int directorId);
}
