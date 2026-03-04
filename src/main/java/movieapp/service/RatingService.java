/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package movieapp.service;

import java.util.ArrayList;
import movieapp.dao.model.Rating;

/**
 *
 * @author 2250499
 */
public interface RatingService {
     void addRating(int userId,int movieId, int rating);
    ArrayList<Rating> getAllRatingByUser(int userId);
    
}
