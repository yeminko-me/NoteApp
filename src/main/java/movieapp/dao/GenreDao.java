/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package movieapp.dao;

import java.util.ArrayList;
import movieapp.dao.model.Genre;

/**
 *
 * @author 2250499
 */
public interface GenreDao {
    ArrayList<Genre> getAllGenre();
    ArrayList<Genre> getAllGenresByMovieId(int id);
    void addGenre(String name);
    void deleteGenreById(int id);
    void updateGenre(Genre genre);
    
}
