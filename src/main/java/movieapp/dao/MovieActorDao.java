/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package movieapp.dao;

import java.awt.List;
import java.util.ArrayList;
import movieapp.dao.model.Actor;
import movieapp.dao.model.Movie;

/**
 *
 * @author 2250499
 */
public interface MovieActorDao {
    void addActorToMovie(int movieId,int actorId);
    ArrayList<Actor> getAllActorForMovie(int movieId);
    ArrayList<Movie> getAllMovieWithActor(int actorId);
}
