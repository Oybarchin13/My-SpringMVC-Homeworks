package uz.pdp.homework.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import uz.pdp.homework.service.TodoServices;
import uz.pdp.homework.entity.Todo;

import java.util.List;

@Controller
public class TodoController {

    private final TodoServices service;

    public TodoController(TodoServices service) {
        this.service = service;
    }

    @GetMapping("/")
    public ModelAndView todoPage() {
        List<Todo> todos = service.getAll();
        ModelAndView mav = new ModelAndView("todos");
        mav.addObject("todos", todos);
        return mav;
    }
    @GetMapping("/add")
    public String addPage() {
        return "todo-add";
    }
    @PostMapping("/add")
    public String create(@ModelAttribute Todo dto) {
        service.create(dto);
        return "redirect:/";
    }
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") String id){
        service.delete(id);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public ModelAndView editPage(@PathVariable(name = "id") String id){
        Todo todo = service.get(id);
        ModelAndView modelAndView = new ModelAndView("todo-edit");
        modelAndView.addObject("todo",todo);
        return modelAndView;
    }
    @PostMapping("/edit")
    public String update( @ModelAttribute Todo todo){
        service.update(todo);
        return "redirect:/";
    }











}
