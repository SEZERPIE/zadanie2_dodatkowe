package pl.merito.course.introduction.app.repository;

import org.springframework.data.repository.CrudRepository;
import pl.merito.course.introduction.app.model.Movie;

import java.util.UUID;

public interface MovieRepository extends CrudRepository<Movie, UUID> {
}
