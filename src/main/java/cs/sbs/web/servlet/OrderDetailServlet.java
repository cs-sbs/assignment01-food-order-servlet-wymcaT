package cs.sbs.web.servlet;

import cs.sbs.web.model.DataStore;
import cs.sbs.web.model.Order;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

public class OrderDetailServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/plain; charset=UTF-8");
        PrintWriter out = resp.getWriter();
        
        String pathInfo = req.getPathInfo();
        if (pathInfo == null || pathInfo.equals("/")) {
            out.println("Error: Order ID missing");
            return;
        }
        
        String idStr = pathInfo.substring(1); // remove the leading "/"
        int orderId;
        try {
            orderId = Integer.parseInt(idStr);
        } catch (NumberFormatException e) {
            out.println("Error: invalid Order ID");
            return;
        }
        
        Order foundOrder = null;
        for (Order order : DataStore.orders) {
            if (order.getOrderId() == orderId) {
                foundOrder = order;
                break;
            }
        }
        
        if (foundOrder == null) {
            out.println("Error: Order not found");
            return;
        }
        
        out.println("Order Detail");
        out.println();
        out.println("Order ID: " + foundOrder.getOrderId());
        out.println("Customer: " + foundOrder.getCustomer());
        out.println("Food: " + foundOrder.getFood());
        out.println("Quantity: " + foundOrder.getQuantity());
    }
}
