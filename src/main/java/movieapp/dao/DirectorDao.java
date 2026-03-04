/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package movieapp.dao;

import java.util.ArrayList;
import movieapp.dao.model.Actor;
import movieapp.dao.model.Director;

/**
 *
 * @author 2250499
 */
public interface DirectorDao {
    ArrayList<Director> getAllDirectors();
    ArrayList<Director> getAllDirectorsByName(String name);
    public void saveDirector(Director director);
    void deleteDirectorById(int id);
    void updateDirector(Director director);
    
}
