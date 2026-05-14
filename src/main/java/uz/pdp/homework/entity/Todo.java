package uz.pdp.homework.entity;

import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class Todo {
    public String id = UUID.randomUUID().toString();
    private String title;
    private Boolean isCompleted;
    private LocalDateTime createdAt;

}
