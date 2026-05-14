package uz.pdp.homework.mapper;

import org.springframework.jdbc.core.RowMapper;
import uz.pdp.homework.entity.Todo;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;


public class TodoRowMapper implements RowMapper<Todo> {
    @Override
    public Todo mapRow(ResultSet rs, int rowNum) throws SQLException {
        return Todo.builder()
                .id(rs.getString("id"))
                .title(rs.getString("title"))
                .isCompleted(rs.getBoolean("is_completed"))
                .createdAt(rs.getObject("created_at", LocalDateTime.class))
                .build();
    }
}
