package com.shelter.servlet;

import com.shelter.dao.AnimalDAO;
import com.shelter.model.Animal;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/listar-animales")
public class ListarAnimalesServlet extends HttpServlet {

    private AnimalDAO dao = new AnimalDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        List<Animal> animales = dao.obtenerTodos();

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head><title>Lista de Animales</title></head>");
        out.println("<body>");
        out.println("<h1>🐕 Animales en el Shelter</h1>");
        out.println("<table border='1'>");
        out.println("<tr><th>ID</th><th>Nombre</th><th>Especie</th><th>Edad</th><th>Estado</th><th>Acciones</th></tr>");

        for (Animal a : animales) {
            out.println("<tr>");
            out.println("<td>" + a.getId() + "</td>");
            out.println("<td>" + a.getNombre() + "</td>");
            out.println("<td>" + a.getEspecie() + "</td>");
            out.println("<td>" + a.getEdad() + " años</td>");
            out.println("<td>" + (a.isAdoptado() ? "Adoptado" : "Disponible") + "</td>");
            out.println("<td>");
            if (!a.isAdoptado()) {
                out.println("<form action='adoptar-animal' method='post' style='display:inline'>");
                out.println("<input type='hidden' name='id' value='" + a.getId() + "'>");
                out.println("<button type='submit'>Adoptar</button>");
                out.println("</form>");
            }
            out.println("<form action='eliminar-animal' method='post' style='display:inline'>");
            out.println("<input type='hidden' name='id' value='" + a.getId() + "'>");
            out.println("<button type='submit'>Eliminar</button>");
            out.println("</form>");
            out.println("</td>");
            out.println("</tr>");
        }

        out.println("</table>");
        out.println("<br><a href='agregar-animal.jsp'>➕ Agregar nuevo animal</a>");
        out.println("</body>");
        out.println("</html>");
    }
}