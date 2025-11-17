package com.exam;
import com.exam.model.*;
import java.time.Instant;
import java.util.*;

public class GradeService {

    private List<Note> notes = new ArrayList<>();

    public void addNote(Note n){
        notes.add(n);
    }

    public double getExamGrade(Exam exam, Student student, Instant t){
        return notes.stream()
                .filter(n -> n.getExam().equals(exam) && n.getStudent().equals(student))
                .findFirst()
                .map(n -> n.getValueAt(t))
                .orElse(0.0);
    }

    public double getCourseGrade(Course course, Student student, Instant t){
        List<Note> courseNotes = notes.stream()
                .filter(n -> n.getExam().getCourse().equals(course)
                        && n.getStudent().equals(student))
                .toList();

        double sum = 0, coef = 0;
        for(Note n : courseNotes){
            double v = n.getValueAt(t);
            int c = n.getExam().getCoefficient();
            sum += v * c;
            coef += c;
        }
        if(coef == 0) return 0;
        return sum / coef;
    }
}
