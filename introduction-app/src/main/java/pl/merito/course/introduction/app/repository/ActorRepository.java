package pl.merito.course.introduction.app.repository;

import org.springframework.data.repository.CrudRepository;
import pl.merito.course.introduction.app.model.Actor;

import java.util.UUID;

public interface ActorRepository extends CrudRepository<Actor, UUID> {
}
