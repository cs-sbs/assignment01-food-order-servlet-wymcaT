package cs.sbs.web.servlet;

import cs.sbs.web.model.DataStore;
import cs.sbs.web.model.Order;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

public class OrderCreateServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/plain; charset=UTF-8");
        PrintWriter out = resp.getWriter();
        
        String customer = req.getParameter("customer");
        String food = req.getParameter("food");
        String quantityStr = req.getParameter("quantity");
        
        if (customer == null || customer.trim().isEmpty() ||
            food == null || food.trim().isEmpty() ||
            quantityStr == null || quantityStr.trim().isEmpty()) {
            out.println("Error: form parameters cannot be empty");
            return;
        }
        
        int quantity;
        try {
            quantity = Integer.parseInt(quantityStr);
        } catch (NumberFormatException e) {
            out.println("Error: quantity must be a valid number");
            return;
        }
        
        int orderId = DataStore.orderIdCounter.getAndIncrement();
        Order newOrder = new Order(orderId, customer, food, quantity);
        DataStore.orders.add(newOrder);
        
        out.println("Order Created: " + orderId);
    }
}
