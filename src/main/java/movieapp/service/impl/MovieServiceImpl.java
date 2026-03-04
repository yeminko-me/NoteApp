/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package movieapp.service.impl;
import movieapp.dao.MovieDao;
import movieapp.dao.impl.MovieDaoDummyImpl;
import movieapp.dao.model.Movie;
import java.util.ArrayList;
import movieapp.dao.MovieActorDao;
import movieapp.dao.MovieDirectorDao;
import movieapp.dao.MovieGenreDao;
import movieapp.dao.impl.MovieActorDaoImpl;
import movieapp.dao.impl.MovieDaoImpl;
import movieapp.dao.impl.MovieDirectorDaoImpl;
import movieapp.dao.impl.MovieGenreDaoImpl;
import movieapp.dao.model.Actor;
import movieapp.dao.model.Director;
import movieapp.service.MovieService;
/**
 *
 * @author 2250499
 */
public class MovieServiceImpl implements MovieService {
    MovieDao dao=new MovieDaoImpl();
    MovieGenreDao movieGenreDao = new MovieGenreDaoImpl();
    MovieActorDao movieActorDao = new  MovieActorDaoImpl();
    MovieDirectorDao movieDirectorDao = new  MovieDirectorDaoImpl();
    
    @Override
    public ArrayList<Movie> getAllMovie() {
        return dao.getAllMovie();
    }

    @Override
    public void addMovie(String title,int year) {
        Movie movie = new Movie(0,title,year);
        this.dao.addMovie(movie);
    }

    @Override
    public void deleteMovieById(int id) {
       this.dao.deleteMovieById(id);
    }

    @Override
    public void updateMovie(Movie movie) {
        this.dao.updateMovie(movie);
    }

    @Override
    public void addGenreToMovie(int movieId, int genreId) {
        this.movieGenreDao.saveMovieGenre(movieId, genreId);
    }

    @Override
    public void addActorToMovie(int movieId, int actorId) {
        this.movieActorDao.addActorToMovie(movieId, actorId);
    }

    @Override
    public ArrayList<Actor> getAllActorForMovie(int movieId) {
        return this.movieActorDao.getAllActorForMovie(movieId);
    }

    @Override
    public void addDirectorToMovie(int movieId, int directorId) {
       this.movieDirectorDao.addDirectorToMovie(movieId, directorId);
    }

    @Override
    public ArrayList<Director> getAllDirectorForMovie(int movieId) {
        return this.movieDirectorDao.getAllDirectorForMovie(movieId);
    }

    @Override
    public ArrayList<Movie> getAllMovieWhichIncludeActor(int actorId) {
         return this.movieActorDao.getAllMovieWithActor(actorId);
    }

    @Override
    public ArrayList<Movie> getAllMovieByDirector(int directorId) {
        return this.movieDirectorDao.getAllMovieByDirector(directorId);
    }
}
