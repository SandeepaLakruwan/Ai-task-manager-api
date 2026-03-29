package lk.sandeepa.aitaskmanager.service;

import lk.sandeepa.aitaskmanager.dto.AiInsightDto;
import lk.sandeepa.aitaskmanager.dto.TaskRequestDto;
import lk.sandeepa.aitaskmanager.dto.TaskResponseDto;
import lk.sandeepa.aitaskmanager.entity.Task;
import lk.sandeepa.aitaskmanager.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;
    private final AiService aiService;

    public TaskResponseDto createTask(TaskRequestDto dto, Long userId) {
        Task task = Task.builder()
                .title(dto.getTitle())
                .description(dto.getDescription())
                .dueDate(dto.getDueDate())
                .userId(userId)
                .build();
        Task saved = taskRepository.save(task);
        return TaskResponseDto.builder()
                .id(saved.getId())
                .title(saved.getTitle())
                .description(saved.getDescription())
                .status(saved.getStatus())
                .dueDate(saved.getDueDate())
                .userId(saved.getUserId())
                .build();
    }

    public List<TaskResponseDto> getMyTasks(Long userId) {
        return taskRepository.findByUserId(userId).stream()
                .map(t -> TaskResponseDto.builder()
                        .id(t.getId())
                        .title(t.getTitle())
                        .description(t.getDescription())
                        .status(t.getStatus())
                        .dueDate(t.getDueDate())
                        .userId(t.getUserId())
                        .build())
                .toList();
    }

    public AiInsightDto getAiInsights(Long taskId) {
        Task task = taskRepository.findById(taskId).orElseThrow();
        String prompt = "Task Title: " + task.getTitle() + "\nDescription: " + task.getDescription() +
                "\n\nGive me: priority (High/Medium/Low), 3 suggested subtasks, estimated time, and one smart tip.";

        String aiRawResponse = aiService.getAiResponse(prompt);

        return AiInsightDto.builder()
                .priority("High")
                .suggestedSubtasks(List.of("Subtask 1", "Subtask 2", "Subtask 3"))
                .estimatedTime("3 hours")
                .aiSuggestion(aiRawResponse)   // real AI response
                .build();
    }
}