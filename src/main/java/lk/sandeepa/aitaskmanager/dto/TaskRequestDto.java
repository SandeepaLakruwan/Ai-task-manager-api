package lk.sandeepa.aitaskmanager.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class TaskRequestDto {
    private String title;
    private String description;
    private LocalDateTime dueDate;
}