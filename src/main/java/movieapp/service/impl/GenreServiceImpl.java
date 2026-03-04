/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package movieapp.service.impl;

import java.util.ArrayList;
import movieapp.dao.GenreDao;
import movieapp.dao.impl.GenreDaoImpl;
import movieapp.dao.model.Genre;
import movieapp.service.GenreService;

/**
 *
 * @author 2250499
 */
public class GenreServiceImpl implements GenreService{
    
    GenreDao dao = new GenreDaoImpl();

    @Override
    public ArrayList<Genre> getAllGenres() {
        return this.dao.getAllGenre();
    }

    @Override
    public void addGenre(String name) {
      this.dao.addGenre(name);
    }

    @Override
    public void deleteGenreById(int id) {
        this.dao.deleteGenreById(id);
    }

    @Override
    public void updateGenre(Genre genre) {
        this.dao.updateGenre(genre);
    }

    @Override
    public ArrayList<Genre> getAllGenresByMovieId(int id) {
        return this.dao.getAllGenresByMovieId(id);
    }
    
}
