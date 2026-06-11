package com.shelter.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("contrasena");

        // Validación simple para pruebas
        if ("admin@shelter.com".equals(email) && "1234".equals(password)) {
            HttpSession session = request.getSession();
            session.setAttribute("nombre", "Administrador");
            session.setAttribute("rol", "admin");
            response.sendRedirect("dashboard-admin.jsp");
        }
        else if ("adoptante@mail.com".equals(email) && "1234".equals(password)) {
            HttpSession session = request.getSession();
            session.setAttribute("nombre", "Adoptante");
            session.setAttribute("rol", "adoptante");
            response.sendRedirect("dashboard-adoptante.jsp");
        }
        else {
            request.setAttribute("error", "Email o contraseña incorrectos");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
        }
    }
}