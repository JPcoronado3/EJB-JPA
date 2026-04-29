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

@Stateless
public class CursoDao implements CursoDaoLocal {

    @PersistenceContext
    private EntityManager em;

    @Override
    public void addCurso(Curso curso) {
        em.persist(curso);
    }

    @Override
    public void editCurso(Curso curso) {
        em.merge(curso);
    }

    @Override
    public void deleteCurso(int id) {
         Curso curso = em.find(Curso.class, id);

    if (curso != null) {
        for (Student s : curso.getEstudiantes()) {
            s.getCursos().remove(curso);
        }

        em.remove(curso);
    }
    }

    @Override
    public List<Curso> getAllCursos() {
        return em.createQuery("SELECT c FROM Curso c").getResultList();
    }

    public Curso getCurso(int id) {
        return em.find(Curso.class, id);
    }
}
