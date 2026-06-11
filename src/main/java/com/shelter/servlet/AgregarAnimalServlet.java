package com.shelter.servlet;

import com.shelter.dao.AnimalDAO;
import com.shelter.model.Animal;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/agregar-animal")
public class AgregarAnimalServlet extends HttpServlet {

    private AnimalDAO dao = new AnimalDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String nombre = request.getParameter("nombre");
        String especie = request.getParameter("especie");
        int edad = Integer.parseInt(request.getParameter("edad"));

        Animal nuevo = new Animal(nombre, especie, edad);
        dao.insertar(nuevo);

        response.sendRedirect("listar-animales");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/agregar-animal.jsp").forward(request, response);
    }
}