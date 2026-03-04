/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package movieapp.service;

import movieapp.dao.model.User;

/**
 *
 * @author 2250499
 */
public interface AuthService {
    void register(String username,String password);
    boolean login(String username,String passward);
    void setAuthUser(User user);
    User getAuthUser();
}
