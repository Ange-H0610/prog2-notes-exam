package com.exam;

import com.exam.model.*;
import org.junit.jupiter.api.Test;
import java.time.*;

import static org.junit.jupiter.api.Assertions.*;

public class GradeServiceTest {

    @Test
    public void testExamGrade(){
        GradeService service = new GradeService();
        Student s = new Student(1,"A","B", LocalDate.now(),"a","t","G1",null);
        Teacher p = new Teacher(1,"T","P", LocalDate.now(),"e","t","backend");
        Course c = new Course(1,"PROG2",3,p);
        Exam e = new Exam(1,"DS1",c,Instant.now(),2);

        Note n = new Note();
        n.setStudent(s);
        n.setExam(e);
        n.setInitialValue(10);

        service.addNote(n);

        assertEquals(10, service.getExamGrade(e,s,Instant.now()));
    }
}
