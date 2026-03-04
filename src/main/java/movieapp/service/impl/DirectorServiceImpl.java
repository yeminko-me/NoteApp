/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package movieapp.service.impl;

import java.util.ArrayList;
import movieapp.dao.DirectorDao;
import movieapp.dao.impl.DirectorDaoImpl;
import movieapp.dao.model.Director;
import movieapp.service.DirectorService;

/**
 *
 * @author 2250499
 */
public class DirectorServiceImpl implements DirectorService{

    DirectorDao dao = new DirectorDaoImpl();
    @Override
    public ArrayList<Director> getAllDirector() {
        return this.dao.getAllDirectors();
    }

    @Override
    public ArrayList<Director> getAllDirectorByName(String name) {
        return this.dao.getAllDirectorsByName(name);
    }

    @Override
    public void saveDirector(Director director) {
         this.dao.saveDirector(director);
    }

    @Override
    public void deleteDirectorById(int id) {
        this.dao.deleteDirectorById(id);
    }

    @Override
    public void updateDirector(Director director) {
        this.dao.updateDirector(director);
        
    }

    
}
