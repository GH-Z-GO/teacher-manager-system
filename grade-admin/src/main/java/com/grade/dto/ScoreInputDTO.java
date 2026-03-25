package com.grade.dto;

import lombok.Data;

/**
 * 成绩录入DTO
 */
@Data
public class ScoreInputDTO {
    private Long studentId;
    private Long examId;
    private Long subjectId;
    private Double score;
}
