
CREATE DATABASE HT_LMS;
GO

USE HT_LMS;
GO

-- 1. USERS TABLE (matches User.java)
CREATE TABLE USERSS (
    id INT IDENTITY(1,1) PRIMARY KEY,
    name NVARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(20) NOT NULL DEFAULT 'student',
    status VARCHAR(20) NOT NULL DEFAULT 'active',
    code_id VARCHAR(20) UNIQUE,
    phone VARCHAR(12),
    avatar_url VARCHAR(255),
    created_at DATETIME2 DEFAULT GETDATE(),
    updated_at DATETIME2 DEFAULT GETDATE()
);
GO

-- 2. CLASSES TABLE (matches CourseClass.java)
CREATE TABLE classes (
    id INT IDENTITY(1,1) PRIMARY KEY,
    name NVARCHAR(255) NOT NULL,
    semester VARCHAR(50) NOT NULL,
    instructor_id INT,
    created_at DATETIME2 DEFAULT GETDATE(),
    FOREIGN KEY (instructor_id) REFERENCES USERSS(id) ON DELETE SET NULL
);
GO

-- 3. CLASS MEMBERS (matches ClassMember.java)
CREATE TABLE class_members (
    class_id INT,
    student_id INT,
    enrolled_at DATETIME2 DEFAULT GETDATE(),
    PRIMARY KEY (class_id, student_id),
    FOREIGN KEY (class_id) REFERENCES classes(id) ON DELETE CASCADE,
    FOREIGN KEY (student_id) REFERENCES USERSS(id) ON DELETE CASCADE
);
GO

-- 4. COURSES TABLE (matches Course.java)
CREATE TABLE courses (
    id INT IDENTITY(1,1) PRIMARY KEY,
    class_id INT NOT NULL,
    name NVARCHAR(255) NOT NULL,
    description NVARCHAR(MAX),
    thumbnail_url VARCHAR(255),
    created_at DATETIME2 DEFAULT GETDATE(),
    FOREIGN KEY (class_id) REFERENCES classes(id) ON DELETE CASCADE
);
GO

-- 5. COURSE CHAPTERS (matches CourseChapter.java)
CREATE TABLE course_chapters (
    id INT IDENTITY(1,1) PRIMARY KEY,
    course_id INT NOT NULL,
    name NVARCHAR(255) NOT NULL,
    sort_order INT DEFAULT 0,
    FOREIGN KEY (course_id) REFERENCES courses(id) ON DELETE CASCADE
);
GO

-- 6. COURSE MATERIALS (matches CourseMaterial.java)
CREATE TABLE course_materials (
    id INT IDENTITY(1,1) PRIMARY KEY,
    chapter_id INT NOT NULL,
    name NVARCHAR(255) NOT NULL,
    type VARCHAR(20) NOT NULL,
    url VARCHAR(255),
    size VARCHAR(50),
    created_at DATETIME2 DEFAULT GETDATE(),
    FOREIGN KEY (chapter_id) REFERENCES course_chapters(id) ON DELETE CASCADE
);
GO

-- 7. ASSIGNMENTS (matches Assignment.java)
CREATE TABLE assignments (
    id INT IDENTITY(1,1) PRIMARY KEY,
    course_id INT NOT NULL,
    name NVARCHAR(255) NOT NULL,
    description NVARCHAR(MAX),
    due_date DATETIME2 NOT NULL,
    max_score DECIMAL(5,2) DEFAULT 10.00,
    created_at DATETIME2 DEFAULT GETDATE(),
    FOREIGN KEY (course_id) REFERENCES courses(id) ON DELETE CASCADE
);
GO

-- 8. ASSIGNMENT ATTACHMENTS (matches AssignmentAttachment.java)
CREATE TABLE assignment_attachments (
    id INT IDENTITY(1,1) PRIMARY KEY,
    assignment_id INT NOT NULL,
    name NVARCHAR(255) NOT NULL,
    url VARCHAR(255) NOT NULL,
    size VARCHAR(50),
    FOREIGN KEY (assignment_id) REFERENCES assignments(id) ON DELETE CASCADE
);
GO

-- 9. SUBMISSIONS (matches Submission.java)
CREATE TABLE submissions (
    id INT IDENTITY(1,1) PRIMARY KEY,
    assignment_id INT NOT NULL,
    student_id INT NOT NULL,
    file_url VARCHAR(255),
    note NVARCHAR(MAX),
    grade DECIMAL(5,2),
    feedback NVARCHAR(MAX),
    status VARCHAR(20) DEFAULT 'submitted',
    submitted_at DATETIME2 DEFAULT GETDATE(),
    updated_at DATETIME2 DEFAULT GETDATE(),
    FOREIGN KEY (assignment_id) REFERENCES assignments(id) ON DELETE CASCADE,
    FOREIGN KEY (student_id) REFERENCES USERSS(id)
);
GO

-- 10. EXAMS (matches Exam.java)
CREATE TABLE exams (
    id INT IDENTITY(1,1) PRIMARY KEY,
    course_id INT NOT NULL,
    name NVARCHAR(255) NOT NULL,
    description NVARCHAR(MAX),
    date DATETIME2 NOT NULL,
    duration INT NOT NULL,
    total_points DECIMAL(5,2) DEFAULT 10.00,
    status VARCHAR(20) DEFAULT 'upcoming',
    created_at DATETIME2 DEFAULT GETDATE(),
    FOREIGN KEY (course_id) REFERENCES courses(id) ON DELETE CASCADE
);
GO

-- 11. EXAM QUESTIONS (matches ExamQuestion.java)
CREATE TABLE exam_questions (
    id INT IDENTITY(1,1) PRIMARY KEY,
    exam_id INT NOT NULL,
    text NVARCHAR(MAX) NOT NULL,
    type VARCHAR(20) DEFAULT 'essay',
    points DECIMAL(5,2) DEFAULT 1.00,
    FOREIGN KEY (exam_id) REFERENCES exams(id) ON DELETE CASCADE
);
GO

-- 12. EXAM SUBMISSIONS (matches ExamSubmission.java)
CREATE TABLE exam_submissions (
    id INT IDENTITY(1,1) PRIMARY KEY,
    exam_id INT NOT NULL,
    student_id INT NOT NULL,
    score DECIMAL(5,2),
    passed BIT,
    submitted_at DATETIME2 DEFAULT GETDATE(),
    FOREIGN KEY (exam_id) REFERENCES exams(id) ON DELETE CASCADE,
    FOREIGN KEY (student_id) REFERENCES USERSS(id)
);
GO

-- 13. EXAM ANSWERS (matches ExamAnswer.java)
CREATE TABLE exam_answers (
    id INT IDENTITY(1,1) PRIMARY KEY,
    submission_id INT NOT NULL,
    question_id INT NOT NULL,
    answer_text NVARCHAR(MAX),
    file_url VARCHAR(255),
    score DECIMAL(5,2),
    feedback NVARCHAR(MAX),
    FOREIGN KEY (submission_id) REFERENCES exam_submissions(id) ON DELETE CASCADE,
    FOREIGN KEY (question_id) REFERENCES exam_questions(id)
);
GO

-- 14. DISCUSSIONS (matches Discussion.java)
CREATE TABLE discussions (
    id INT IDENTITY(1,1) PRIMARY KEY,
    course_id INT NOT NULL,
    author_id INT NOT NULL,
    title NVARCHAR(255) NOT NULL,
    content NVARCHAR(MAX) NOT NULL,
    created_at DATETIME2 DEFAULT GETDATE(),
    updated_at DATETIME2 DEFAULT GETDATE(),
    FOREIGN KEY (course_id) REFERENCES courses(id) ON DELETE CASCADE,
    FOREIGN KEY (author_id) REFERENCES USERSS(id)
);
GO

-- 15. DISCUSSION REPLIES (matches DiscussionReply.java)
CREATE TABLE discussion_replies (
    id INT IDENTITY(1,1) PRIMARY KEY,
    discussion_id INT NOT NULL,
    author_id INT NOT NULL,
    content NVARCHAR(MAX) NOT NULL,
    created_at DATETIME2 DEFAULT GETDATE(),
    FOREIGN KEY (discussion_id) REFERENCES discussions(id) ON DELETE CASCADE,
    FOREIGN KEY (author_id) REFERENCES USERSS(id)
);
GO

-- 16. DISCUSSION LIKES (matches DiscussionLike.java)
CREATE TABLE discussion_likes (
    user_id INT,
    target_id INT,
    target_type VARCHAR(20) NOT NULL,
    PRIMARY KEY (user_id, target_id, target_type),
    FOREIGN KEY (user_id) REFERENCES USERSS(id) ON DELETE CASCADE
);
GO

-- 17. SCHEDULE (matches Schedule.java)
CREATE TABLE schedule (
    id INT IDENTITY(1,1) PRIMARY KEY,
    course_id INT NOT NULL,
    instructor_id INT,
    title NVARCHAR(255) NOT NULL,
    type VARCHAR(20) NOT NULL,
    day_of_week INT NOT NULL,
    start_time TIME NOT NULL,
    end_time TIME NOT NULL,
    room VARCHAR(100),
    color VARCHAR(7) DEFAULT '#3B82F6',
    FOREIGN KEY (course_id) REFERENCES courses(id) ON DELETE CASCADE,
    FOREIGN KEY (instructor_id) REFERENCES USERSS(id)
);
GO

USE HT_LMS;
GO

-- 1. XOÁ DỮ LIỆU CŨ VÀ RESET ID (Chạy từ bảng con lên bảng cha để không kẹt khoá ngoại)
DELETE FROM course_materials;
DELETE FROM course_chapters;
DELETE FROM courses;
DELETE FROM class_members;
DELETE FROM classes;
DELETE FROM USERSS;

DBCC CHECKIDENT ('course_materials', RESEED, 0);
DBCC CHECKIDENT ('course_chapters', RESEED, 0);
DBCC CHECKIDENT ('courses', RESEED, 0);
DBCC CHECKIDENT ('classes', RESEED, 0);
DBCC CHECKIDENT ('USERSS', RESEED, 0);
GO

-- 2. INSERT DỮ LIỆU MỚI
-- Thêm Users
INSERT INTO USERSS (name, email, password, role, status, code_id, phone)
VALUES
('Nguyen Van A', 'nva@student.com', 'hashed_pass_123', 'student', 'active', 'SV001', '0901234567'),
('Tran Van B', 'tvb@teacher.com', 'hashed_pass_456', 'teacher', 'active', 'GV001', '0987654321');
GO

-- Thêm Classes
INSERT INTO classes (name, semester, instructor_id)
VALUES ('Lớp Lập trình C++ Cơ bản', 'Học kỳ 1 - 2026', 2);
GO

-- Thêm Class Members
INSERT INTO class_members (class_id, student_id, enrolled_at)
VALUES (1, 1, GETDATE());
GO

-- Thêm Courses
INSERT INTO courses (class_id, name, description)
VALUES (1, 'Khoá học C++', 'Khoá học cung cấp kiến thức nền tảng về C++');
GO

-- Thêm Course Chapters
INSERT INTO course_chapters (course_id, name, sort_order)
VALUES (1, 'Chương 1: Biến và kiểu dữ liệu', 1);
GO

-- Thêm Course Materials
INSERT INTO course_materials (chapter_id, name, type, url, size, created_at)
VALUES (1, 'Slide Bài giảng Chương 1', 'pdf', 'https://domain.com/slide1.pdf', '2.5MB', GETDATE());
GO
