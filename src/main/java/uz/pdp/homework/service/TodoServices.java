package uz.pdp.homework.service;

import org.springframework.stereotype.Service;
import uz.pdp.homework.repository.TodoRepository;
import uz.pdp.homework.entity.Todo;

import java.util.List;
import java.util.Optional;

@Service
public class TodoServices {

    private final TodoRepository repository;


    public TodoServices(TodoRepository repository) {
        this.repository = repository;
    }

    public List<Todo> getAll() {
        return repository.getAll();
    }


    public Todo get(String id) {
        Optional<Todo> byId = repository.findById(id);
        return byId.orElseThrow(() -> new RuntimeException("Todo topilmadi!"));
    }

    public Todo create(Todo todo) {
        return repository.save(todo);
    }

    public Todo update(Todo todo) {
        return repository.save(todo);
    }


    public void delete(String id) {
        Todo todo = repository.findById(id).orElseThrow(
                () -> new RuntimeException("Todo not found")
        );
        repository.deleteById(todo);
    }


}
