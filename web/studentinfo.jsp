<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Student Information</title>
    </head>
    <body>

        <h1>Student Information</h1>

        <!-- ================== FORM ESTUDIANTES (LO DEJAMOS IGUAL) ================== -->
        <form action="./StudentServlet" method="POST">
            <table>
                <tr>
                    <td>Student ID</td>
                    <td><input type="text" name="studentId" value="${student.studentId}" /></td>
                </tr>
                <tr>
                    <td>First Name</td>
                    <td><input type="text" name="firstname" value="${student.firstname}" /></td>
                </tr>
                <tr>
                    <td>Last Name</td>
                    <td><input type="text" name="lastname" value="${student.lastname}" /></td>
                </tr>
                <tr>
                    <td>Year Level</td>
                    <td><input type="text" name="yearLevel" value="${student.yearLevel}" /></td>
                </tr>
                <tr>
                    <td colspan="2">
                        <input type="submit" name="action" value="Add" />
                        <input type="submit" name="action" value="Edit" />
                        <input type="submit" name="action" value="Delete" />
                        <input type="submit" name="action" value="Search" />
                    </td>
                </tr>
            </table>
        </form>

        <hr>

        <!-- ================== CREAR CURSO ================== -->
        <h2>Crear Curso</h2>
        <form action="CursoServlet" method="POST">

            ID: <input type="text" name="cursoId" value="${curso.cursoId}"><br> 
            Codigo: <input type="text" name="codigo" value="${curso.codigo}"><br>
            Nombre: <input type="text" name="nombre" value="${curso.nombre}"><br>
            Creditos: <input type="text" name="creditos" value="${curso.creditos}"><br>
            Semestre: <input type="text" name="semestre" value="${curso.semestre}"><br>
            Cupo: <input type="text" name="cupo" value="${curso.cupo}"><br>

            <input type="submit" name="action" value="Add">
            <input type="submit" name="action" value="Edit">
            <input type="submit" name="action" value="Delete">
            <input type="submit" name="action" value="Search">
        </form>

        <hr>

        <!-- ================== TABLA DE CURSOS ================== -->
        <h2>Lista de Cursos</h2>
        <table border="1">
            <tr>
                <th>ID</th>
                <th>Codigo</th>
                <th>Nombre</th>
                <th>Creditos</th>
                <th>Semestre</th>
                <th>Cupo</th>
            </tr>
            <c:forEach items="${allCursos}" var="c">
                <tr>
                    <td>${c.cursoId}</td>
                    <td>${c.codigo}</td>
                    <td>${c.nombre}</td>
                    <td>${c.creditos}</td>
                    <td>${c.semestre}</td>
                    <td>${c.cupo}</td>
                </tr>
            </c:forEach>
        </table>

        <hr>

        <!-- ================== ASIGNAR CURSO ================== -->
        <h2>Asignar Curso a Estudiante</h2>
        <form action="CursoServlet" method="POST">
            <input type="hidden" name="action" value="asignar">

            Student ID: <input type="text" name="studentId"><br>
            Curso ID: <input type="text" name="cursoId"><br>

            <input type="submit" value="Asignar Curso">
        </form>

        <hr>

        <!-- ================== TABLA ESTUDIANTES ================== -->
        <h2>Estudiantes</h2>
        <table border="1">
            <tr>
                <th>ID</th>
                <th>First Name</th>
                <th>Last Name</th>
                <th>Year Level</th>
            </tr>
            <c:forEach items="${allStudents}" var="stud">
                <tr>
                    <td>${stud.studentId}</td>
                    <td>${stud.firstname}</td>
                    <td>${stud.lastname}</td>
                    <td>${stud.yearLevel}</td>
                </tr>
            </c:forEach>
        </table>

        <hr>

        <!-- ================== ESTUDIANTES CON CURSOS ================== -->
        <h2>Estudiantes y sus Cursos</h2>
        <table border="1">
            <tr>
                <th>Estudiante</th>
                <th>Cursos</th>
            </tr>
            <c:forEach items="${allStudents}" var="s">
                <tr>
                    <td>${s.firstname} ${s.lastname}</td>
                    <td>
                <c:forEach items="${s.cursos}" var="c">
                    ${c.nombre} <br>
                </c:forEach>
                </td>
                </tr>
            </c:forEach>
        </table>

        <hr>

        <!-- ================== CURSOS CON ESTUDIANTES ================== -->
        <h2>Cursos y sus Estudiantes</h2>
        <table border="1">
            <tr>
                <th>Curso</th>
                <th>Estudiantes</th>
            </tr>
            <c:forEach items="${allCursos}" var="c">
                <tr>
                    <td>${c.nombre}</td>
                    <td>
                <c:forEach items="${c.estudiantes}" var="s">
                    ${s.firstname} ${s.lastname} <br>
                </c:forEach>
                </td>
                </tr>
            </c:forEach>
        </table>

    </body>
</html>