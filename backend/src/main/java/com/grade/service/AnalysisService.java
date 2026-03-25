package com.grade.service;

import java.util.List;
import java.util.Map;

public interface AnalysisService {
    Map<String, Object> getStudentAnalysis(Long studentId);
    Map<String, Object> getClassAnalysis(Long classId);
    Map<String, Object> getGradeAnalysis();
    Map<String, Object> getDataScreen();
}
