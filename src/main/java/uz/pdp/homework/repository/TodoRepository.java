package uz.pdp.homework.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import uz.pdp.homework.entity.Todo;
import uz.pdp.homework.mapper.TodoRowMapper;
import java.util.List;
import java.util.Optional;

@Repository
public class TodoRepository {

    private final JdbcTemplate jdbcTemplate;


    public TodoRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Todo> getAll(){
        var sql = "select * from todos;";
        return jdbcTemplate.query(sql, new TodoRowMapper());
    }


    public Optional<Todo> findById(String id){
        var sql = "select * from todos where id = ?";
        List<Todo> todo = jdbcTemplate.query(sql, new TodoRowMapper(), id);
        return todo.stream().findFirst();

    }


    public Todo save(Todo todo){
        Optional<Todo> byId = findById(todo.getId());
        if (byId.isPresent()){
            var sql = "update todos set title = ? where id = ?;";
            jdbcTemplate.update(sql, todo.getTitle(), todo.getId());

        }
        else {
            var sql = "insert into todos(id, title) values(?, ?)";
            jdbcTemplate.update(sql,
                    todo.getId(),
                    todo.getTitle());
        }
        return todo;

    }
    public void deleteById(Todo todo){
        String sql = "DELETE FROM todos WHERE id = ?";

        jdbcTemplate.update(sql, todo.getId());
    }



}
