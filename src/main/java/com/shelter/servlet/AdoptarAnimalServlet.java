package com.shelter.servlet;

import com.shelter.dao.AnimalDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/adoptar-animal")
public class AdoptarAnimalServlet extends HttpServlet {

    private AnimalDAO dao = new AnimalDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        dao.marcarComoAdoptado(id);

        response.sendRedirect("listar-animales");
    }
}