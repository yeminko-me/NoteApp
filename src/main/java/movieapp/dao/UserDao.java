/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package movieapp.dao;

import java.util.Optional;
import movieapp.dao.model.User;

/**
 *
 * @author 2250499
 */
public interface UserDao {
    Optional <User> getUserByUserName(String username);
    void register(String username,String password);
    void login(String username,String password);
    
}
