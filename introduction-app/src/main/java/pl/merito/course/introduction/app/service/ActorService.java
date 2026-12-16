package pl.merito.course.introduction.app.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.merito.course.introduction.app.model.Actor;
import pl.merito.course.introduction.app.repository.ActorRepository;

import java.util.UUID;

@Service
@Transactional
public class ActorService {

    private final ActorRepository actorRepository;

    public ActorService(ActorRepository actorRepository) {
        this.actorRepository = actorRepository;
    }

    public Iterable<Actor> listAll() {
        return actorRepository.findAll();
    }

    public void save(Actor actor) {
        actorRepository.save(actor);
    }

    public Actor find(UUID id) {
        return actorRepository.findById(id).orElse(null);
    }

    public void delete(UUID id) {
        actorRepository.deleteById(id);
    }

}
