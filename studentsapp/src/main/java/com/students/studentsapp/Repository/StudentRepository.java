package com.students.studentsapp.Repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.students.studentsapp.Models.Students;

@Repository
public interface StudentRepository extends JpaRepository<Students, Integer>{

@Query("SELECT s FROM Students s WHERE s.name LIKE CONCAT(:prefix, '%')")
List<Students> findNameStartsByGivenParam(@Param("prefix") String prefix);

    
}
