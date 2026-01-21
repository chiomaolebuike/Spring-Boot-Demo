package com.example.SpringJDBCEx.repo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import com.example.SpringJDBCEx.Student;

@Repository
public class StudentRepo {

    private JdbcTemplate jdbc;

    public JdbcTemplate getJdbc() {
        return jdbc;
    }

    @Autowired
    public void setJdbc(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public void save(Student s) {

        String sql = "INSERT INTO student (student_id, name, marks) VALUES (?,?,?)";

        int rows = jdbc.update(sql, s.getStudentID(), s.getName(), s.getMarks());
        System.out.println(rows + " row/s added");
    }

    public List<Student> findAll() {
        // Get and return result set (list of students) containing all your data

        String sql = "SELECT * FROM student";

        return jdbc.query(sql, (rs, rowNum) -> {
                Student s = new Student();
                s.setStudentID(rs.getInt("student_id"));
                s.setName(rs.getString("name"));
                s.setMarks(rs.getInt("marks"));

                return s;

        });

    }
}
