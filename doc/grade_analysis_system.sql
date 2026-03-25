-- 学生成绩分析系统数据库脚本
-- 创建数据库
CREATE DATABASE IF NOT EXISTS grade_analysis_system DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE grade_analysis_system;

-- ----------------------------
-- 1. 用户表
-- ----------------------------
DROP TABLE IF EXISTS sys_user;
CREATE TABLE sys_user (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '用户ID',
    username VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
    password VARCHAR(100) NOT NULL COMMENT '密码',
    name VARCHAR(50) NOT NULL COMMENT '姓名',
    role VARCHAR(20) NOT NULL COMMENT '角色: admin/admin, teacher/教师, student/学生, parent/家长',
    phone VARCHAR(20) COMMENT '手机号',
    email VARCHAR(100) COMMENT '邮箱',
    class_id BIGINT COMMENT '关联班级ID',
    student_id BIGINT COMMENT '关联学生ID',
    parent_id BIGINT COMMENT '关联家长ID',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_username (username),
    INDEX idx_role (role)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='系统用户表';

-- ----------------------------
-- 2. 学生表
-- ----------------------------
DROP TABLE IF EXISTS student;
CREATE TABLE student (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '学生ID',
    student_no VARCHAR(20) NOT NULL UNIQUE COMMENT '学号',
    name VARCHAR(50) NOT NULL COMMENT '姓名',
    class_id BIGINT COMMENT '班级ID',
    gender VARCHAR(10) COMMENT '性别',
    birth_date DATE COMMENT '出生日期',
    phone VARCHAR(20) COMMENT '联系电话',
    email VARCHAR(100) COMMENT '邮箱',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_student_no (student_no),
    INDEX idx_class_id (class_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='学生表';

-- ----------------------------
-- 3. 教师表
-- ----------------------------
DROP TABLE IF EXISTS teacher;
CREATE TABLE teacher (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '教师ID',
    teacher_no VARCHAR(20) NOT NULL UNIQUE COMMENT '工号',
    name VARCHAR(50) NOT NULL COMMENT '姓名',
    gender VARCHAR(10) COMMENT '性别',
    phone VARCHAR(20) COMMENT '联系电话',
    email VARCHAR(100) COMMENT '邮箱',
    subject VARCHAR(50) COMMENT '教授科目',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_teacher_no (teacher_no)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='教师表';

-- ----------------------------
-- 4. 家长表
-- ----------------------------
DROP TABLE IF EXISTS parent;
CREATE TABLE parent (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '家长ID',
    name VARCHAR(50) NOT NULL COMMENT '姓名',
    phone VARCHAR(20) NOT NULL COMMENT '联系电话',
    relation VARCHAR(20) COMMENT '与学生关系',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='家长表';

-- ----------------------------
-- 5. 班级表
-- ----------------------------
DROP TABLE IF EXISTS class_info;
CREATE TABLE class_info (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '班级ID',
    class_name VARCHAR(50) NOT NULL COMMENT '班级名称',
    grade VARCHAR(20) COMMENT '年级',
    teacher_id BIGINT COMMENT '班主任ID',
    student_count INT DEFAULT 0 COMMENT '学生人数',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_grade (grade)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='班级表';

-- ----------------------------
-- 6. 科目表
-- ----------------------------
DROP TABLE IF EXISTS subject;
CREATE TABLE subject (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '科目ID',
    subject_name VARCHAR(50) NOT NULL COMMENT '科目名称',
    subject_code VARCHAR(20) UNIQUE COMMENT '科目代码',
    credit INT DEFAULT 0 COMMENT '学分',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='科目表';

-- ----------------------------
-- 7. 考试表
-- ----------------------------
DROP TABLE IF EXISTS exam;
CREATE TABLE exam (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '考试ID',
    exam_name VARCHAR(100) NOT NULL COMMENT '考试名称',
    subject_id BIGINT COMMENT '考试科目ID',
    class_id BIGINT COMMENT '考试班级ID',
    exam_date DATETIME COMMENT '考试日期',
    total_score INT DEFAULT 100 COMMENT '总分',
    remark VARCHAR(500) COMMENT '备注',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_subject_id (subject_id),
    INDEX idx_class_id (class_id),
    INDEX idx_exam_date (exam_date)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='考试表';

-- ----------------------------
-- 8. 成绩表
-- ----------------------------
DROP TABLE IF EXISTS score;
CREATE TABLE score (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '成绩ID',
    student_id BIGINT NOT NULL COMMENT '学生ID',
    exam_id BIGINT NOT NULL COMMENT '考试ID',
    subject_id BIGINT NOT NULL COMMENT '科目ID',
    class_id BIGINT COMMENT '班级ID',
    score DECIMAL(5,2) NOT NULL COMMENT '成绩',
    `rank` VARCHAR(20) COMMENT '排名',
    remark VARCHAR(500) COMMENT '备注',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_student_id (student_id),
    INDEX idx_exam_id (exam_id),
    INDEX idx_subject_id (subject_id),
    INDEX idx_class_id (class_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='成绩表';

-- ----------------------------
-- 9. 公告表
-- ----------------------------
DROP TABLE IF EXISTS notice;
CREATE TABLE notice (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '公告ID',
    title VARCHAR(200) NOT NULL COMMENT '标题',
    content TEXT COMMENT '内容',
    type VARCHAR(20) DEFAULT 'general' COMMENT '类型: general/普通, important/重要, urgent/紧急',
    publisher_id BIGINT COMMENT '发布人ID',
    publish_time DATETIME COMMENT '发布时间',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='公告表';

-- ----------------------------
-- 10. 家长学生绑定表
-- ----------------------------
DROP TABLE IF EXISTS parent_student_binding;
CREATE TABLE parent_student_binding (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '绑定ID',
    parent_id BIGINT NOT NULL COMMENT '家长ID',
    student_id BIGINT NOT NULL COMMENT '学生ID',
    status VARCHAR(20) DEFAULT 'pending' COMMENT '状态: pending/待审核, approved/已通过, rejected/已拒绝',
    auditor_id BIGINT COMMENT '审核人ID',
    audit_time DATETIME COMMENT '审核时间',
    remark VARCHAR(500) COMMENT '备注',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_parent_id (parent_id),
    INDEX idx_student_id (student_id),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='家长学生绑定表';

-- ----------------------------
-- 初始数据
-- ----------------------------

-- 插入系统用户
INSERT INTO sys_user (username, password, name, role, phone, email) VALUES
('admin', '123456', '系统管理员', 'admin', '13800000000', 'admin@school.edu'),
('teacher1', '123456', '张老师', 'teacher', '13800000001', 'teacher1@school.edu'),
('teacher2', '123456', '李老师', 'teacher', '13800000002', 'teacher2@school.edu'),
('student1', '123456', '王小明', 'student', '13900000001', 'student1@school.edu'),
('student2', '123456', '李小红', 'student', '13900000002', 'student2@school.edu'),
('student3', '123456', '张小刚', 'student', '13900000003', 'student3@school.edu'),
('student4', '123456', '刘小花', 'student', '13900000004', 'student4@school.edu'),
('student5', '123456', '陈小强', 'student', '13900000005', 'student5@school.edu'),
('parent1', '123456', '王爸爸', 'parent', '13700000001', 'parent1@email.com'),
('parent2', '123456', '李妈妈', 'parent', '13700000002', 'parent2@email.com');

-- 插入教师
INSERT INTO teacher (teacher_no, name, gender, phone, email, subject) VALUES
('T001', '张老师', '男', '13800000001', 'teacher1@school.edu', '数学'),
('T002', '李老师', '女', '13800000002', 'teacher2@school.edu', '语文'),
('T003', '王老师', '女', '13800000003', 'teacher3@school.edu', '英语'),
('T004', '刘老师', '男', '13800000004', 'teacher4@school.edu', '物理'),
('T005', '陈老师', '女', '13800000005', 'teacher5@school.edu', '化学');

-- 插入班级
INSERT INTO class_info (class_name, grade, teacher_id, student_count) VALUES
('高一(1)班', '高一', 1, 5),
('高一(2)班', '高一', 2, 5);

-- 插入科目
INSERT INTO subject (subject_name, subject_code, credit) VALUES
('语文', 'CN', 5),
('数学', 'MA', 5),
('英语', 'EN', 4),
('物理', 'PH', 4),
('化学', 'CH', 4);

-- 插入学生
INSERT INTO student (student_no, name, class_id, gender, birth_date, phone, email) VALUES
('S2024001', '王小明', 1, '男', '2009-03-15', '13900000001', 'student1@school.edu'),
('S2024002', '李小红', 1, '女', '2009-05-20', '13900000002', 'student2@school.edu'),
('S2024003', '张小刚', 1, '男', '2009-07-08', '13900000003', 'student3@school.edu'),
('S2024004', '刘小花', 2, '女', '2009-02-28', '13900000004', 'student4@school.edu'),
('S2024005', '陈小强', 2, '男', '2009-09-12', '13900000005', 'student5@school.edu');

-- 更新用户关联的学生ID
UPDATE sys_user SET student_id = 1 WHERE username = 'student1';
UPDATE sys_user SET student_id = 2 WHERE username = 'student2';
UPDATE sys_user SET student_id = 3 WHERE username = 'student3';
UPDATE sys_user SET student_id = 4 WHERE username = 'student4';
UPDATE sys_user SET student_id = 5 WHERE username = 'student5';

-- 插入家长
INSERT INTO parent (name, phone, relation) VALUES
('王爸爸', '13700000001', '父亲'),
('李妈妈', '13700000002', '母亲'),
('张爸爸', '13700000003', '父亲'),
('刘妈妈', '13700000004', '母亲'),
('陈爸爸', '13700000005', '父亲');

-- 更新用户关联的家长ID
UPDATE sys_user SET parent_id = 1 WHERE username = 'parent1';
UPDATE sys_user SET parent_id = 2 WHERE username = 'parent2';

-- 插入考试
INSERT INTO exam (exam_name, subject_id, class_id, exam_date, total_score, remark) VALUES
('2024年高一第一次月考', 1, 1, '2024-03-15 09:00:00', 100, '高一(1)班语文月考'),
('2024年高一第一次月考', 2, 1, '2024-03-15 14:00:00', 100, '高一(1)班数学月考'),
('2024年高一第一次月考', 3, 1, '2024-03-16 09:00:00', 100, '高一(1)班英语月考'),
('2024年高一第一次月考', 1, 2, '2024-03-15 09:00:00', 100, '高一(2)班语文月考'),
('2024年高一第一次月考', 2, 2, '2024-03-15 14:00:00', 100, '高一(2)班数学月考');

-- 插入成绩
INSERT INTO score (student_id, exam_id, subject_id, class_id, score, `rank`) VALUES
-- 1班学生成绩
(1, 1, 1, 1, 92.5, '1'),
(1, 2, 2, 1, 88.0, '2'),
(1, 3, 3, 1, 85.5, '3'),
(2, 1, 1, 1, 88.0, '2'),
(2, 2, 2, 1, 95.0, '1'),
(2, 3, 3, 1, 90.0, '1'),
(3, 1, 1, 1, 78.5, '3'),
(3, 2, 2, 1, 82.0, '3'),
(3, 3, 3, 1, 76.0, '4'),
-- 2班学生成绩
(4, 4, 1, 2, 90.0, '1'),
(4, 5, 2, 2, 86.5, '2'),
(5, 4, 1, 2, 85.0, '2'),
(5, 5, 2, 2, 92.0, '1');

-- 插入公告
INSERT INTO notice (title, content, type, publisher_id, publish_time) VALUES
('欢迎使用学生成绩分析系统', '本系统用于管理学生成绩、进行数据分析，欢迎各位老师和学生使用。', 'important', 1, NOW()),
('期中考试通知', '高一、高二年级将于4月15日-17日进行期中考试，请各班班主任做好考前动员工作。', 'general', 1, NOW()),
('系统升级通知', '系统将于本周日凌晨2:00-6:00进行升级维护，届时系统将暂停服务。', 'urgent', 1, NOW());

-- 插入家长学生绑定申请
INSERT INTO parent_student_binding (parent_id, student_id, status, remark) VALUES
(1, 1, 'approved', '王爸爸绑定王小明'),
(2, 4, 'pending', '李妈妈绑定刘小花');
