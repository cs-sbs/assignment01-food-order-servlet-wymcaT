package cs.sbs.web.model;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class DataStore {
    public static final List<MenuItem> menuItems = new ArrayList<>();
    public static final List<Order> orders = new ArrayList<>();
    public static final AtomicInteger orderIdCounter = new AtomicInteger(1001);

    static {
        menuItems.add(new MenuItem("Fried Rice", 8));
        menuItems.add(new MenuItem("Fried Noodles", 9));
        menuItems.add(new MenuItem("Burger", 10));
    }
}
