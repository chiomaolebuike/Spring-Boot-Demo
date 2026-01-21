package com.example.SpringJDBCEx;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class Student {
    private int student_id;
    private String name;
    private int marks;

    public int getStudentID() {
        return student_id;
    }

    public void setStudentID(int student_id) {
        this.student_id = student_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }

    public String toString() {
        return student_id + " " + name + " " + marks;
    }

}
