/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.juancoronado.dao;

import com.juancoronado.model.Curso;
import com.juancoronado.model.Student;
import java.util.List;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

/**
 *
 * @author juanp
 */
@Stateless
public class StudentDao implements StudentDaoLocal {

    @PersistenceContext
    private EntityManager em;

    @Override
    public void addStudent(Student student) {
        em.persist(student);
    }

    @Override
    public void editStudent(Student student) {
        em.merge(student);
    }

    @Override
    public void deleteStudent(int studentId) {
        Student student = em.find(Student.class, studentId);

        if (student != null) {

            for (Curso curso : student.getCursos()) {
                curso.getEstudiantes().remove(student);
            }

            em.remove(student);
        }
    }

    @Override
    public Student getStudent(int studentId) {
        return em.find(Student.class, studentId);
    }

    @Override
    public List<Student> getAllStudents() {
        return em.createNamedQuery("Student.getAll").getResultList();
    }

    public void addCursoToStudent(int studentId, int cursoId) {
        Student student = em.find(Student.class, studentId);
        Curso curso = em.find(Curso.class, cursoId);

        if (student != null && curso != null) {
            student.getCursos().add(curso);
            curso.getEstudiantes().add(student);
            em.merge(student);
        }
    }

}
