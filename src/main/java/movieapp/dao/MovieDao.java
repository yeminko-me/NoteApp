/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package movieapp.dao;

import java.util.ArrayList;
import movieapp.dao.model.*;

/**
 *
 * @author 2250499
 */
public interface MovieDao {
    ArrayList<Movie> getAllMovie();
    void addMovie(Movie movie);
    void deleteMovieById(int movieId);
    void updateMovie(Movie movie);
}
