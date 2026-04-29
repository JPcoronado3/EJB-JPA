package com.juancoronado.controller;

import com.juancoronado.dao.CursoDaoLocal;
import com.juancoronado.dao.StudentDaoLocal;
import com.juancoronado.model.Curso;
import java.io.IOException;
import javax.ejb.EJB;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/CursoServlet")
public class CursoServlet extends HttpServlet {

    @EJB
    private StudentDaoLocal studentDao;

    @EJB
    private CursoDaoLocal cursoDao;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        String cursoIdStr = request.getParameter("cursoId");
        int cursoId = 0;
        if (cursoIdStr != null && !cursoIdStr.equals("")) {
            cursoId = Integer.parseInt(cursoIdStr);
        }
        String codigo = request.getParameter("codigo");
        String nombre = request.getParameter("nombre");
        String creditosStr = request.getParameter("creditos");
        int creditos = 0;
        if (creditosStr != null && !creditosStr.equals("")) {
            creditos = Integer.parseInt(creditosStr);
        }
        String semestreStr = request.getParameter("semestre");
        int semestre = 0;
        if (semestreStr != null && !semestreStr.equals("")) {
            semestre = Integer.parseInt(semestreStr);
        }
        String cupoStr = request.getParameter("cupo");
        int cupo = 0;
        if (cupoStr != null && !cupoStr.equals("")) {
            cupo = Integer.parseInt(cupoStr);
        }
        Curso curso = new Curso(cursoId, codigo, nombre, creditos, semestre, cupo);

        if ("Add".equalsIgnoreCase(action)) {
            cursoDao.addCurso(curso);
        } else if ("Edit".equalsIgnoreCase(action)) {
            cursoDao.editCurso(curso);
        } else if ("Delete".equalsIgnoreCase(action)) {
            cursoDao.deleteCurso(cursoId);
        } else if ("Search".equalsIgnoreCase(action)) {
            curso = cursoDao.getCurso(cursoId);
        } else if ("asignar".equals(action)) {

            int studentId = Integer.parseInt(request.getParameter("studentId"));
            int courseId = Integer.parseInt(request.getParameter("cursoId"));

            studentDao.addCursoToStudent(studentId, courseId);
        }
        
        request.setAttribute("curso", curso);
        request.setAttribute("allStudents", studentDao.getAllStudents());
        request.setAttribute("allCursos", cursoDao.getAllCursos());

        request.getRequestDispatcher("studentinfo.jsp").forward(request, response);
    }
}
