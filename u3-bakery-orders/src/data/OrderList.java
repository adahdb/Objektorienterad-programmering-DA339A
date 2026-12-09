// U3/data/OrderList.java
package data;

import java.util.ArrayList;

/**
 * Klassen OrderList hanterar en samling av Order-objekt och erbjuder funktioner
 * för att lägga till, hämta och få detaljer om lagrade beställningar.
 *
 * @author Omar Yassin, Adnan Alahdab
 */

public class OrderList {
    private ArrayList<Order> orders;

    /**
     * Konstruktor som initierar en tom lista för lagring av beställningar.
     */
    public OrderList() {
        orders = new ArrayList<>();
    }

    /**
     * Lägger till en ny beställning i listan.
     *
     * @param order Beställningen som ska läggas till.
     */

    public void addOrder(Order order) {
        orders.add(order);
    }

    /**
     * Hämtar alla beställningar som en array av Order-objekt.
     *
     * @return En array av alla Order-objekt i listan.
     */

    public ArrayList<Order> getOrders() {
        return orders;
    }
    /**
     * Hämtar antalet beställningar som för närvarande finns i listan.
     *
     * @return Antalet beställningar som ett heltalsvärde.
     */

    public int getOrderCount()  {
        return orders.size();
    }

    /**
     * Hämtar detaljer för varje beställning som en array av strängar.
     *
     * @return En array av strängar där varje element representerar en beställning.
     */

    public String[] getOrderDetails() {
        String[] details = new String[orders.size()];
        for (int i = 0; i < orders.size(); i++) {
            details[i] = orders.get(i).toString();
        }
        return details;
    }
}