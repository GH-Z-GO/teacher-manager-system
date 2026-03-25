package com.grade.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.grade.entity.ClassInfo;
import java.util.List;
import java.util.Map;

public interface ClassInfoService extends IService<ClassInfo> {
    List<Map<String, Object>> getClassList();
    boolean addClass(ClassInfo classInfo);
    boolean updateClass(ClassInfo classInfo);
}
