package pl.merito.course.introduction.app.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.merito.course.introduction.app.model.Movie;
import pl.merito.course.introduction.app.repository.MovieRepository;

import java.util.UUID;

@Service
@Transactional
public class MovieService {

    private final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    public Iterable<Movie> listAll() {
        return movieRepository.findAll();
    }

    public void save(Movie movie) {
        movieRepository.save(movie);
    }

    public Movie find(UUID id) {
        return movieRepository.findById(id).orElse(null);
    }

    public void delete(UUID id) {
        movieRepository.deleteById(id);
    }

}
