package pl.merito.course.introduction.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import pl.merito.course.introduction.app.model.Movie;
import pl.merito.course.introduction.app.service.MovieService;

import java.util.UUID;

@Controller
@RequestMapping("/movie")
public class MovieController {

    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("listMovies", movieService.listAll());
        return "movie/index";
    }

    @RequestMapping("/new")
    public String create(Model model) {
        Movie movie = new Movie();
        model.addAttribute("movie", movie);
        return "movie/new";
    }

    @PostMapping("/save")
    public String saveMovie(@ModelAttribute("movie") Movie movie) {
        movieService.save(movie);
        return "redirect:/movie/";
    }

    @RequestMapping("/edit/{id}")
    public String edit(@PathVariable(name = "id") UUID id, Model model) {
        Movie movie = movieService.find(id);
        model.addAttribute("movie", movie);
        return "movie/edit";
    }

    @RequestMapping("/delete/{id}")
    public String deleteMovie(@PathVariable(name = "id") UUID id) {
        movieService.delete(id);
        return "redirect:/movie/";
    }

}
