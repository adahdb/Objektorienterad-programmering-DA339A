package data;
/**
 * Klassen Soda representerar en specifik typ av dryck med volym i centiliter.
 * Ärver från klassen Drinks och lägger till volym som en extra attribut.
 *
 * @author DittNamn
 */
public class Soda extends Drinks {
    private int cl; // Volym i centiliter


    /**
     * Konstruktor för Soda.
     *
     * @param name Namnet på drycken.
     * @param price Priset på drycken.
     * @param cl Volymen av drycken i centiliter.
     */

    public Soda(String name, double price, int cl){
        super(name,price);
        this.cl = cl;
    }
    /**
     * Hämtar priset på drycken.
     *
     * @return Priset på drycken som en double.
     */
    @Override
    public double getPrice() {
        return super.getPrice();
    }

    /**
     * Returnerar en strängrepresentation av drycken, inklusive namn, pris och volym.
     *
     * @return En sträng som beskriver drycken.
     */
    @Override
    public String toString() {
        return super.getName() + ", Price:  " + super.getPrice() + " , " + cl + " cl";
    }
}
