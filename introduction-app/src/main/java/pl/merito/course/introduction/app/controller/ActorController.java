package pl.merito.course.introduction.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import pl.merito.course.introduction.app.model.Actor;
import pl.merito.course.introduction.app.service.ActorService;

import java.util.UUID;

@Controller
@RequestMapping("/actor")
public class ActorController {

    private final ActorService actorService;

    public ActorController(ActorService actorService) {
        this.actorService = actorService;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("listActors", actorService.listAll());
        return "actor/index";
    }

    @RequestMapping("/new")
    public String create(Model model) {
        Actor actor = new Actor();
        model.addAttribute("actor", actor);
        return "actor/new";
    }

    @PostMapping("/save")
    public String saveActor(@ModelAttribute("actor") Actor actor) {
        actorService.save(actor);
        return "redirect:/actor/";
    }

    @RequestMapping("/edit/{id}")
    public String edit(@PathVariable(name = "id") UUID id, Model model) {
        Actor actor = actorService.find(id);
        model.addAttribute("actor", actor);
        return "actor/edit";
    }

    @RequestMapping("/delete/{id}")
    public String deleteActor(@PathVariable(name = "id") UUID id) {
        actorService.delete(id);
        return "redirect:/actor/";
    }

}
