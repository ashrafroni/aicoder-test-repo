package com.aicodertest.teacherapp.teacher;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Transactional
public class TeacherService {

    private final TeacherRepository repository;

    public TeacherService(TeacherRepository repository) {
        this.repository = repository;
    }

    public Teacher create(Teacher teacher) {
        return repository.save(teacher);
    }

    @Transactional(readOnly = true)
    public Teacher getById(Long id) {
        return findEntity(id);
    }

    @Transactional(readOnly = true)
    public List<Teacher> list() {
        return repository.findAll();
    }

    public Teacher update(Long id, Teacher update) {
        Teacher teacher = findEntity(id);
        teacher.setName(update.getName());
        teacher.setEmail(update.getEmail());
        teacher.setSubject(update.getSubject());
        teacher.setPhone(update.getPhone());
        return repository.save(teacher);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Teacher not found: " + id);
        }
        repository.deleteById(id);
    }

    private Teacher findEntity(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Teacher not found: " + id));
    }
}
