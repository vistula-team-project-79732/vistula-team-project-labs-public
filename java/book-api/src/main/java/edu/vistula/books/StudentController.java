package edu.vistula.books;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    @GetMapping
    public StudentInfo get() {
        return new StudentInfo(StudentProfile.STUDENT_ID, StudentProfile.GROUP_ID, "John", "Doe");
    }
}
