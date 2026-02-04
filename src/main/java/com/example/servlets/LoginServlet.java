package com.example.servlets;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        if (username == null || username.isEmpty()) username = "User";
        if (password == null) password = "";

        resp.setContentType("text/html;charset=UTF-8");
        if (password.length() < 8) {
            resp.getWriter().println("Hello " + escape(username) + ", your password is weak. Try a strong one.");
        } else {
            resp.getWriter().println("Welcome " + escape(username));
        }
    }

    private String escape(String s) {
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;");
    }
}
//http://localhost:8080/index.html
//http://localhost:8080/redirect.html