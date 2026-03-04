/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package movieapp.dao.impl;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import movieapp.dao.MovieGenreDao;

/**
 *
 * @author 2250499
 */
public class MovieGenreDaoImpl extends BaseDao implements MovieGenreDao{

    @Override
    public void saveMovieGenre(int movieId, int genreId) {
        String sql = "INSERT INTO movie_genres(movie_id,genre_id) "
                + "VALUES(?,?);";
       
        try( PreparedStatement stmt = con.prepareStatement(sql);)
        {
           stmt.setInt(1,movieId);
           stmt.setInt(2,genreId);
           stmt.executeUpdate();
          
        } catch (SQLException ex) {
            ex.printStackTrace();
           
        }
    }
    
}
