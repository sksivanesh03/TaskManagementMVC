package com.controllers;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.beans.User;
import com.daos.UserDao;

@WebServlet("/LoginController")
public class LoginController extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
        String uname = req.getParameter("username");
        String pass = req.getParameter("password");

        UserDao dao = new UserDao();
        User u = dao.validate(uname, pass);

        if (u != null) {
            HttpSession session = req.getSession();
            session.setAttribute("user", u);
            if ("management".equals(u.getRole())) {
                res.sendRedirect("managementHome.jsp");
            } else {
                res.sendRedirect("studentHome.jsp");
            }
        } else {
            res.sendRedirect("login.jsp?error=1");
        }
    }
}
