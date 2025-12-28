package org.example.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/search")
public class SearchServlet extends HttpServlet {
    UsersDatabase userDB = new UsersDatabase();

    @Override
    public void init() {
        userDB.fillDB();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String id = req.getParameter("ID");

        User user = userDB.getUserByID(id);

        if (user == null) {
            resp.getWriter().println("We can't find a user with that ID");
            return;
        }

        resp.getWriter().printf("We find user:\n\tName: %s\n\tAge: %d\n\tCountry: %s", user.getName(), user.getAge(), user.getCountry());
    }
}