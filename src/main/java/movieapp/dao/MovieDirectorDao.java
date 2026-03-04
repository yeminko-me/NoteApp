/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package movieapp.dao;

import java.util.ArrayList;
import movieapp.dao.model.Director;
import movieapp.dao.model.Movie;

/**
 *
 * @author 2250499
 */
public interface MovieDirectorDao {
    void addDirectorToMovie(int movieId,int directorId);
    ArrayList<Director> getAllDirectorForMovie(int movieId);
    ArrayList<Movie> getAllMovieByDirector(int directorId);
    
}
