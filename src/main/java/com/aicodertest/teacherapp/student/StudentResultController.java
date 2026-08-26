package com.aicodertest.teacherapp.student;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/student/results")
public class StudentResultController {

    @PostMapping
    public ResponseEntity<String> addResult(@RequestBody StudentResult result) {
        if (validate(result)) {
            // Save result to the database (to be implemented)
            return ResponseEntity.status(HttpStatus.CREATED).body("Result added successfully");
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid data");
        }
    }

    private boolean validate(StudentResult result) {
        return result.getMarks() != null && result.getMarks() >= 0 && result.getMarks() <= 100 &&
               result.getGrade() != null && !result.getGrade().isEmpty();
    }
}