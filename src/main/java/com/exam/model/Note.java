package com.exam.model;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class Note {

    public static class Change {
        private Instant date;
        private double value;
        private String motif;

        public Change() {
        }

        public Change(Instant date, double value, String motif) {
            this.date = date;
            this.value = value;
            this.motif = motif;
        }

        public Instant getDate() { return date; }
        public void setDate(Instant date) { this.date = date; }

        public double getValue() { return value; }
        public void setValue(double value) { this.value = value; }

        public String getMotif() { return motif; }
        public void setMotif(String motif) { this.motif = motif; }

        @Override
        public String toString() {
            return "Change{" +
                    "date=" + date +
                    ", value=" + value +
                    ", motif='" + motif + '\'' +
                    '}';
        }
    }

    private Student student;
    private Exam exam;
    private double initialValue;
    private List<Change> history = new ArrayList<>();

    public Note() {
    }

    public Note(Student student, Exam exam, double initialValue) {
        this.student = student;
        this.exam = exam;
        this.initialValue = initialValue;
    }

    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }

    public Exam getExam() { return exam; }
    public void setExam(Exam exam) { this.exam = exam; }

    public double getInitialValue() { return initialValue; }
    public void setInitialValue(double initialValue) { this.initialValue = initialValue; }

    public List<Change> getHistory() { return history; }
    public void setHistory(List<Change> history) { this.history = history; }


    public double getValueAt(Instant t) {
        double val = initialValue;
        for (Change c : history) {
            if (!c.getDate().isAfter(t)) {
                val = c.getValue();
            }
        }
        return val;
    }


    public void addChange(double value, String motif) {
        history.add(new Change(Instant.now(), value, motif));
    }

    @Override
    public String toString() {
        return "Note{" +
                "student=" + student +
                ", exam=" + exam +
                ", initialValue=" + initialValue +
                ", history=" + history +
                '}';
    }
}
