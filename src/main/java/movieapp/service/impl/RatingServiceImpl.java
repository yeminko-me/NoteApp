/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package movieapp.service.impl;

import java.util.ArrayList;
import movieapp.dao.RatingDao;
import movieapp.dao.impl.RatingDaoImpl;
import movieapp.dao.model.Rating;
import movieapp.service.RatingService;

/**
 *
 * @author 2250499
 */
public class RatingServiceImpl implements RatingService {

     RatingDao dao = new RatingDaoImpl();
    @Override
    public void addRating(int userId, int movieId, int rating) {
         this.dao.addRating(userId, movieId, rating);
    }

    @Override
    public ArrayList<Rating> getAllRatingByUser(int userId) {
        return this.dao.getAllRatingByUser(userId);
    }
    
}
