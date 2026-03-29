package lk.sandeepa.aitaskmanager.dto;

import lombok.*;

import java.util.List;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class AiInsightDto {
    private String priority;
    private List<String> suggestedSubtasks;
    private String estimatedTime;
    private String aiSuggestion;
}