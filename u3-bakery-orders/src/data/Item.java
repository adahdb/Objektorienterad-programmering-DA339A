package data;
/**
 * Den abstrakta klassen Item representerar en grundläggande modell för alla objekt som kan hanteras i applikationen.
 * Den implementerar ItemManager och innehåller gemensamma attribut och metoder som namn och pris.
 *
 * @author Omar Yassin, Adnan Alahdab
 */

public abstract class Item implements ItemManager{
    private String name;
    private double price;
    /**
     * Konstruktor för att skapa ett Item-objekt med namn och pris.
     *
     * @param name Namnet på objektet.
     * @param price Priset på objektet.
     */
    public Item(String name, double price) {
        this.name = name;
        this.price = price;
    }

    /**
     * Hämtar namnet på objektet.
     *
     * @return Namnet som en sträng.
     */
    public String getName() {
        return name;
    }

    /**
     * Hämtar priset på objektet.
     *
     * @return Priset som en double.
     */
    public double getPrice() {
        return price;
    }

    /**
     * Sätter priset på objektet.
     *
     * @param price Det nya priset som en double.
     */

    public void setPrice(double price) {
        this.price = price;
    }


    /**
     * Returnerar en strängrepresentation av objektet.
     *
     * @return En sträng som beskriver objektet med dess namn och pris.
     */

    public String toString(){
        return String.format(name + "," ,price + "kr");
    }
}
