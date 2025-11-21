package edu.valencia.swd2.web;

import edu.valencia.swd2.repo.ToDoRepository;
import edu.valencia.swd2.entity.ToDoItem;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.time.LocalDate;

@WebServlet(name = "AddTodoServlet", urlPatterns = {"/todos/add"})
public class AddTodoServlet extends HttpServlet {
    private final ToDoRepository repo = new ToDoRepository();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String title = req.getParameter("title");
        String due = req.getParameter("dueDate");

        if (title != null && !title.isBlank()) {
            LocalDate dueDate = (due == null || due.isBlank()) ? null : LocalDate.parse(due);

            repo.add(new ToDoItem(title.trim(), dueDate));
        }

        resp.sendRedirect(req.getContextPath() + "/todos");
    }
}
