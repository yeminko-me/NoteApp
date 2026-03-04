/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package movieapp.service.impl;

import java.util.Optional;
import movieapp.dao.UserDao;
import movieapp.dao.impl.UserDaoImpl;
import movieapp.dao.model.User;
import movieapp.service.AuthService;

/**
 *
 * @author 2250499
 */
public class AuthServiceImpl implements AuthService{
 
    UserDao userDao = new UserDaoImpl();
    User user = null;
    @Override
    public void register(String username, String password) {
        Optional<User> result = this.userDao.getUserByUserName(username);
        if(result.isPresent())
        {
            throw new RuntimeException("User already exist");
        }
        else
        {
            this.userDao.register(username, password);
        }
     
    }

    @Override
    public boolean login(String username, String passward) {
        try{
            this.user = null;
            this.userDao.login(username, passward);
            Optional<User> authUser = this.userDao.getUserByUserName(username);
            this.setAuthUser(authUser.get());
            return true;
        }
        catch(Exception e)
        {
            return false;
        }
    }

    @Override
    public void setAuthUser(User user) {
        this.user = user;
    }

    @Override
    public User getAuthUser() {
       return this.user;
    }
    
}
