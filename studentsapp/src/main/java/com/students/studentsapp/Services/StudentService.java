package com.students.studentsapp.Services;

import java.lang.classfile.ClassFile.Option;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.students.studentsapp.Models.Students;
import com.students.studentsapp.Repository.StudentRepository;

@Service
public class StudentService {

    @Autowired
    StudentRepository studentRepository;

    public ResponseEntity<String> createStudent(Students st) {
        try{
        Students s = new Students(st.getId(),st.getName(), st.getRoll_no(), st.getCredits());
        studentRepository.save(s);
        return new ResponseEntity<>("Student Successfully created", HttpStatus.CREATED);
        }
        catch(Exception e){
            e.printStackTrace();
            return new ResponseEntity<>("Fail to create Student", HttpStatus.BAD_REQUEST);
        }
        
    }

    public ResponseEntity<List<Students>> getAllStudents() {
        try{
        return new ResponseEntity<>(studentRepository.findAll(), HttpStatus.OK);
        }
        catch(Exception e){
            e.printStackTrace();
            return new ResponseEntity<>(new ArrayList<>(),HttpStatus.BAD_REQUEST );
        }
    }

public ResponseEntity<String> updateStudents(Integer id, Students st) {
    try {
        Optional<Students> optionalStudent = studentRepository.findById(id);

        if (optionalStudent.isPresent()) {
            Students existingStudent = optionalStudent.get();
            existingStudent.setName(st.getName());
            existingStudent.setRoll_no(st.getRoll_no());
            existingStudent.setCredits(st.getCredits());
            studentRepository.save(existingStudent);

            return new ResponseEntity<>("Student updated successfully", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Student not found", HttpStatus.NOT_FOUND);
        }
    } catch (Exception e) {
        e.printStackTrace();
        return new ResponseEntity<>("Failed to update student", HttpStatus.BAD_REQUEST);
    }
}

public ResponseEntity<String> deleteByIds(Integer id) {
    try{
        studentRepository.deleteById(id);
        return new ResponseEntity<>("Deleted", HttpStatus.OK);
    }catch(Exception e){
        e.printStackTrace();
        return new ResponseEntity<>("Error", HttpStatus.INTERNAL_SERVER_ERROR);
    }
}

public ResponseEntity<List<Students>> getNamesStartByA(String A) {
    try{
        return new ResponseEntity<>(studentRepository.findNameStartsByGivenParam(A), HttpStatus.OK);
    }catch(Exception e){
        e.printStackTrace();
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }
}    
}
