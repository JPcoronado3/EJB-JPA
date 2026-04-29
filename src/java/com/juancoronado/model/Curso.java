/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.juancoronado.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.*;

@Entity
@Table(name = "CURSO")
public class Curso implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column
    private int cursoId;
    @Column
    private String codigo;
    @Column
    private String nombre;
    @Column
    private int creditos;
    @Column
    private int semestre;
    @Column
    private int cupo;

    @ManyToMany(mappedBy = "cursos")
//    @JoinTable(
//            name = "STUDENT_CURSO",
//            joinColumns = @JoinColumn(name = "STUDENTID"),
//            inverseJoinColumns = @JoinColumn(name = "CURSOID")
//    )
    private List<Student> estudiantes;

    public Curso(int cursoId, String codigo, String nombre, int creditos, int semestre, int cupo) {
        this.cursoId = cursoId;
        this.codigo = codigo;
        this.nombre = nombre;
        this.creditos = creditos;
        this.semestre = semestre;
        this.cupo = cupo;
    }

    // GETTERS Y SETTERS
    public int getCursoId() {
        return cursoId;
    }

    public void setCursoId(int cursoId) {
        this.cursoId = cursoId;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCreditos() {
        return creditos;
    }

    public void setCreditos(int creditos) {
        this.creditos = creditos;
    }

    public int getSemestre() {
        return semestre;
    }

    public void setSemestre(int semestre) {
        this.semestre = semestre;
    }

    public int getCupo() {
        return cupo;
    }

    public void setCupo(int cupo) {
        this.cupo = cupo;
    }

    public List<Student> getEstudiantes() {
        if (estudiantes == null) {
            estudiantes = new ArrayList<>();
        }
        return estudiantes;
    }

    public void setEstudiantes(List<Student> estudiantes) {
        this.estudiantes = estudiantes;
    }

    public Curso() {

    }
}
