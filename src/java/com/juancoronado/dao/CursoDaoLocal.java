/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.juancoronado.dao;

import com.juancoronado.model.Curso;
import java.util.List;
import javax.ejb.Local;

@Local
public interface CursoDaoLocal {

    void addCurso(Curso curso);

    List<Curso> getAllCursos();

    Curso getCurso(int id);

    void editCurso(Curso curso);

    void deleteCurso(int id);
}
