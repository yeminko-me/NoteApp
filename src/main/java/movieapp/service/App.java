/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package movieapp.service;
import movieapp.service.impl.ActorServiceImpl;
import movieapp.service.impl.AuthServiceImpl;
import movieapp.service.impl.DirectorServiceImpl;
import movieapp.service.impl.GenreServiceImpl;
import movieapp.service.impl.MovieServiceImpl;
import movieapp.service.impl.RatingServiceImpl;

/**
 *
 * @author 2250499
 */
public class App {
    private static App singleton;
    
    MovieService movieService;
    GenreService genreService;
    ActorService actorService;
    DirectorService directorService;
    AuthService authService;
    private final RatingServiceImpl ratingService;
    private App()
    {
        this.movieService=new MovieServiceImpl();
        this.genreService=new GenreServiceImpl();
        this.actorService=new ActorServiceImpl();
        this.directorService=new DirectorServiceImpl();
        this.authService= new AuthServiceImpl();
        this.ratingService = new RatingServiceImpl();
    }
    public static  App getSingleton()
    {
        if(singleton==null)
        {
            singleton =new App();
        }
        return singleton;
    }

    public MovieService getMovieService() {
        return movieService;
    }
    public GenreService getGenreService() {
        return genreService;
    }

    public ActorService getActorService() {
        return actorService;
    }

    public DirectorService getDirectorService() {
        return directorService;
    }

    public AuthService getAuthService() {
        return authService;
    }
     public RatingService getRatingService() {
        return ratingService;
    }
    
}
