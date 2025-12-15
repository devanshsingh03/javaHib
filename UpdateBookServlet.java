package hibernate;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/updateBook")
public class UpdateBookServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int id=Integer.parseInt(req.getParameter("id"));
        String title=req.getParameter("title");
        String author=req.getParameter("author");
        String genre=req.getParameter("genre");
        new HibernateDao().updateBook(new Books(id,title,author,genre));
        resp.sendRedirect("viewBooks");
    }
}
