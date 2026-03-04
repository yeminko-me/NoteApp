/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package movieapp.service;

import java.util.ArrayList;
import movieapp.dao.model.Director;

/**
 *
 * @author 2250499
 */
public interface DirectorService {
    ArrayList<Director> getAllDirector();
    ArrayList<Director> getAllDirectorByName(String name);
    void saveDirector(Director director);
    void deleteDirectorById(int id);
    void updateDirector(Director director);
    
}
