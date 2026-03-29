package lk.sandeepa.aitaskmanager.controller;

import lk.sandeepa.aitaskmanager.dto.AiInsightDto;
import lk.sandeepa.aitaskmanager.dto.TaskRequestDto;
import lk.sandeepa.aitaskmanager.dto.TaskResponseDto;
import lk.sandeepa.aitaskmanager.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @PostMapping
    public ResponseEntity<TaskResponseDto> create(@RequestBody TaskRequestDto dto, Authentication auth) {
        Long userId = 1L; // For demo (in real project you extract from auth)
        return ResponseEntity.ok(taskService.createTask(dto, userId));
    }

    @GetMapping
    public ResponseEntity<List<TaskResponseDto>> getMyTasks(Authentication auth) {
        Long userId = 1L;
        return ResponseEntity.ok(taskService.getMyTasks(userId));
    }

    @PostMapping("/{taskId}/ai-insights")
    public ResponseEntity<AiInsightDto> aiInsights(@PathVariable Long taskId) {
        return ResponseEntity.ok(taskService.getAiInsights(taskId));
    }
}