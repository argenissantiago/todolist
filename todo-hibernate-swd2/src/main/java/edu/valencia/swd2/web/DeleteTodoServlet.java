package edu.valencia.swd2.web;

import edu.valencia.swd2.repo.ToDoRepository;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet(name="DeleteTodoServlet", urlPatterns={"/todos/delete"})
public class DeleteTodoServlet extends HttpServlet {
    private final ToDoRepository repo = new ToDoRepository();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String idStr = req.getParameter("id");
        if (idStr != null && !idStr.isBlank()) {
            try { repo.deleteById(Long.parseLong(idStr)); } catch (NumberFormatException ignored) {}
        }
        resp.sendRedirect(req.getContextPath() + "/todos");
    }
}
