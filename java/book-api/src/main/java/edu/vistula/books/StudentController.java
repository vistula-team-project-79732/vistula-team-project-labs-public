package edu.vistula.books;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/student")
public class StudentController {
    private static final Logger log = LoggerFactory.getLogger(StudentController.class);

    @GetMapping
    public StudentInfo get() {
        return new StudentInfo(StudentProfile.STUDENT_ID, StudentProfile.GROUP_ID, "John", "Doe");
    }

    @PostMapping
    public StudentInfo post(@RequestBody StudentInfo info) {
        log.info("Info from studentId={}, received studentId={}, firstName={}, lastName={}",
                StudentProfile.STUDENT_ID, info.studentId(), info.firstName(), info.lastName());
        return info;
    }
}
