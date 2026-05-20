package re.hnk24cntt3_nguyenvanhieu_kiemtrathuchanhsession06.controller;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import re.hnk24cntt3_nguyenvanhieu_kiemtrathuchanhsession06.model.entity.Student;
import re.hnk24cntt3_nguyenvanhieu_kiemtrathuchanhsession06.repository.StudentRepository;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/students")
@AllArgsConstructor
public class StudentController {
    private final StudentRepository studentRepository;

    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(studentRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentsById(@PathVariable Long id) {
        Student student = studentRepository.findById(id).orElse(null);
        if(student == null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
            return ResponseEntity.ok(student);
    }

    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody Student student) {
        return new ResponseEntity<>(studentRepository.save(student), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id, @RequestBody Student student) {
        Student existingStudent = studentRepository.findById(id).orElse(null);
        if (existingStudent == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        if (student.getId() != null && !student.getId().equals(id)) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        if (student.getFullName() != null) {
            existingStudent.setFullName(student.getFullName());
        }
        if (student.getEmail() != null) {
            existingStudent.setEmail(student.getEmail());
        }
        if (student.getGpa() != null) {
            existingStudent.setGpa(student.getGpa());
        }
        return new ResponseEntity<>(studentRepository.save(existingStudent), HttpStatus.OK);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Student> updateStudentPatch(@PathVariable Long id, @RequestBody Map<String, Object> fields){
        Student existingStudent = studentRepository.findById(id).orElse(null);
        if (existingStudent == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        if(fields.containsKey("fullName")){
            existingStudent.setFullName((String) fields.get("fullName"));
        }
        if(fields.containsKey("email")){
            existingStudent.setEmail((String) fields.get("email"));
        }
        if(fields.containsKey("gpa")){
            existingStudent.setGpa(Double.valueOf(fields.get("gpa").toString()));
        }
        return new ResponseEntity<>(studentRepository.save(existingStudent), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Student> deleteStudent(@PathVariable("id") Long id) {
        Student existingStudent = studentRepository.findById(id).orElse(null);
        if(existingStudent == null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        studentRepository.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
