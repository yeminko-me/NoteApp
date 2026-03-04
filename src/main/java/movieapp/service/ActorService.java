/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package movieapp.service;

import java.util.ArrayList;
import movieapp.dao.model.Actor;

/**
 *
 * @author 2250499
 */
public interface ActorService {
    ArrayList<Actor> getAllActors();
    ArrayList<Actor> getAllActorsByName(String name);
    void saveActor(Actor actor);
    void deleteActorById(int id);
    void updateActor(Actor actor);
}
