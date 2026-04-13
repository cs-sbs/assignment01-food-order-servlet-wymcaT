package cs.sbs.web.servlet;

import cs.sbs.web.model.DataStore;
import cs.sbs.web.model.MenuItem;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import java.util.stream.Collectors;

public class MenuListServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String nameQuery = req.getParameter("name");
        
        resp.setContentType("text/plain; charset=UTF-8");
        PrintWriter out = resp.getWriter();
        
        List<MenuItem> filteredItems = DataStore.menuItems;
        if (nameQuery != null && !nameQuery.trim().isEmpty()) {
            filteredItems = filteredItems.stream()
                .filter(item -> item.getName().toLowerCase().contains(nameQuery.toLowerCase()))
                .collect(Collectors.toList());
        }
        
        out.println("Menu List:");
        out.println();
        int index = 1;
        for (MenuItem item : filteredItems) {
            out.println(index + ". " + item.getName() + " - $" + item.getPrice());
            index++;
        }
    }
}
