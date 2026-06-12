package com.lms.domain.exam.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateExamSubmissionRequest {
    @NotNull
    private Integer examId;
    private List<ExamAnswerRequest> answers;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ExamAnswerRequest {
        @NotNull
        private Integer questionId;
        private String answerText;
        private String fileUrl;
    }
}
