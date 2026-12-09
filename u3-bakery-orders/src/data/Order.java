// U3/data/Order.java
package data;

import java.util.ArrayList;
/**
 * Klassen Order representerar en kundbeställning. Den hanterar en lista av objekt som tårtor och drycker
 * samt detaljer om beställningens totalpris och innehåll.
 *
 * @author Omar Yassin, Adnan Alahdab
 */
public class Order {
    private ArrayList<Item> items;
    private int orderNumber;
    private double totalPrice;
    private ArrayList<Cake> cakeItems;
    private ArrayList<Cake> customCakeItems;
    private ArrayList<Soda> SodaItems;
    /**
     * Konstruktor som skapar en ny beställning med en lista av tårtor, anpassade tårtor och drycker.
     *
     * @param orderNumber Unikt nummer för beställningen.
     * @param currentOrderArrayCake Lista över standardtårtor i beställningen.
     * @param currentOrderArrayCustomCake Lista över anpassade tårtor i beställningen.
     * @param perUnitItemArray Lista över drycker i beställningen.
     * @param totalPrice Det totala priset för beställningen.
     */

    public Order(int orderNumber, ArrayList<Cake> currentOrderArrayCake, ArrayList<Cake> currentOrderArrayCustomCake, ArrayList<Soda> perUnitItemArray, double totalPrice) {
        this.orderNumber = orderNumber;
        this.items = new ArrayList<>();
        this.totalPrice = totalPrice;
        this.cakeItems = currentOrderArrayCake;
        this.customCakeItems = currentOrderArrayCustomCake;
        this.SodaItems = perUnitItemArray;

        items.addAll(cakeItems);
        items.addAll(customCakeItems);
        items.addAll(SodaItems);

    }
    /**
     * Hämtar detaljer om beställningen som en array av strängar.
     *
     * @return En array av strängar som innehåller information om varje objekt i beställningen.
     */
    public String[] getOrderDetails() {
        String[] details = new String[items.size()];
        for (int i = 0; i < items.size(); i++) {
            details[i] = items.get(i).toString();
        }
        return details;
    }
    /**
     * Hämtar det totala priset för beställningen.
     *
     * @return Det totala priset som en double.
     */
    public double getTotalPrice() {
        return totalPrice;
    }
    /**
     * Returnerar en strängrepresentation av beställningen med beställningsnummer och totalpris.
     *
     * @return En sträng som beskriver beställningen.
     */
    @Override
    public String toString() {
        return String.format("Order number %d, Total Price: %.2f kr", orderNumber, totalPrice);
    }
}
