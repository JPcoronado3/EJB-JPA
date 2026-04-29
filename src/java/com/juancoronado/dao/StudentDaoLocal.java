/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.juancoronado.dao;

import com.juancoronado.model.Student;
import java.util.List;
import javax.ejb.Local;

/**
 *
 * @author juanp
 */
@Local
public interface StudentDaoLocal {

    void addStudent(Student student);

    void editStudent(Student student);

    void deleteStudent(int studentId);

    Student getStudent(int studentId);

    List<Student> getAllStudents();
    
    void addCursoToStudent(int studentId, int cursoId);
    
}
