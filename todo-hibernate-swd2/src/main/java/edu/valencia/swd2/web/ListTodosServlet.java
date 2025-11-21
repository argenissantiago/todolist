package edu.valencia.swd2.web;

import edu.valencia.swd2.repo.ToDoRepository;
import edu.valencia.swd2.entity.ToDoItem;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet(name="ListTodosServlet", urlPatterns={"/todos"})
public class ListTodosServlet extends HttpServlet {
    private final ToDoRepository repo = new ToDoRepository();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        List<ToDoItem> items = repo.findAll();
        req.setAttribute("items", items);
        req.getRequestDispatcher("/WEB-INF/views/list.jsp").forward(req, resp);
    }
}
