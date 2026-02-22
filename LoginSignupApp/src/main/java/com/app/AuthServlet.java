package com.app;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/Servlet")
public class AuthServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        UserDAO dao = new UserDAO();

        if ("register".equals(action)) {
            User user = new User();
            user.setUsername(request.getParameter("username"));
            user.setEmail(request.getParameter("email"));
            user.setPassword(request.getParameter("password"));

            boolean success = dao.register(user);

            if (success) {
                System.out.println("Registration successful for: " + user.getEmail());
                response.sendRedirect("https://v2.boxicons.com/usage");
                return;
            } else {
                response.setContentType("text/html");
                response.getWriter().println("<h3>User already exists!</h3>");
                response.getWriter().println("<a href='index.html'>Back</a>");
            }

        } else if ("login".equals(action)) {
            User user = dao.login(
                    request.getParameter("email"),
                    request.getParameter("password"));

            if (user != null) {
                System.out.println("Login successful for: " + user.getEmail());
                response.sendRedirect("https://v2.boxicons.com/usage");
                return;
            } else {
                response.setContentType("text/html");
                response.getWriter().println("<h3>Invalid credentials!</h3>");
                response.getWriter().println("<a href='index.html'>Back</a>");
            }
        }
    }
}
