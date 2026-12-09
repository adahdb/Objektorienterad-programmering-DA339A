
    package data;
    /**
    * Klassen Drinks representerar en dryck med namn och pris.
    * Ärver från klassen Item och används för att hantera information om individuella drycker.
    *
    * @author Omar Yassin , Adnan ALahdab
    */
    public class Drinks extends Item{
    /**
     * Konstruktor för Drinks.
     *
     * @param name Namnet på drycken.
     * @param price Priset på drycken.
     */
    public Drinks(String name, double price) {
        super(name, price);

    }
    /**
     * Returnerar en strängrepresentation av drycken.
     *
     * @return En sträng som beskriver drycken med dess namn och pris.
     */
    @Override
    public String toString(){
        return String.format(super.toString());
    }
    }




