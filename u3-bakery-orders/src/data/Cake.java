package data;

import java.util.ArrayList;

/**
 * Klassen Cake representerar en tårta med attribut för storlek, baspris, fyllningar och tårttyp.
 * Den innehåller funktioner för att beräkna kostnaden för tårtan, lägga till fyllningar och returnera tårtans information.
 *
 *  * @author Omar Yassin, Adnan Alahdab
 */
public class Cake extends Item {
    private Size size;
    private double basePrice = 50;
    private ArrayList<Filling> fillings = new ArrayList<>();
    private CakeType typeOfCake;

    /**
     * Standardkonstruktor - Skapar en standardtårta med liten storlek och två tomma fyllningar.
     */
    public Cake() {
        this(Size.Small, CakeType.Defualt, Filling.DEFAULT, Filling.DEFAULT);
    }

    /**
     * Konstruktor som skapar en tårta baserat på specifik storlek, typ och två fyllningar.
     *
     * @param size Storleken på tårtan.
     * @param typeOfCake Typen av tårta.
     * @param filling1 Första fyllningen.
     * @param filling2 Andra fyllningen.
     */
    public Cake(Size size, CakeType typeOfCake, Filling filling1, Filling filling2) {
        super(typeOfCake.name(), 0);
        this.size = size;
        this.fillings.add(filling1);
        this.fillings.add(filling2);
        super.setPrice(calculateTotalCost());


    }

    public Cake(Size size, CakeType typeOfCake, Filling filling1) {
        super(typeOfCake.name(), 0);
        this.size = size;
        this.fillings.add(filling1);
        super.setPrice(calculateTotalCost());


    }

    /**
     * Hämtar storleken på tårtan.
     *
     * @return Storleken av typen Size.
     */
    public Size getSize() {
        return size;
    }

    /**
     * Hämtar fyllningarna för tårtan.
     *
     * @return En ArrayList av fyllningar.
     */
    public ArrayList<Filling> getFillings() {
        return fillings;
    }

    /**
     * Sätter fyllningarna för tårtan och uppdaterar priset.
     *
     * @param fillings En ArrayList med fyllningar.
     */
    public void setFillings(ArrayList<Filling> fillings) {
        this.fillings = fillings;
        super.setPrice(calculateTotalCost());
    }

    /**
     * Sätter storleken för tårtan.
     *
     * @param size Storleken av typen Size.
     */
    public void setSize(Size size) {
        this.size = size;
    }
    /**
     * Hämtar baspriset för tårtan.
     *
     * @return Baspriset som en double.
     */
    public double getBasePrice() {
        return basePrice;
    }

    /**
     * Lägger till en fyllning i tårtan.
     *
     * @param filling Fyllningen som ska läggas till.
     * @return En sträng som beskriver resultatet av operationen.
     */
    public String addFilling(Filling filling) {
        if (fillings.contains(filling)) {
            return "Du har redan lagt till denna fyllningen innan";
        }
        if (fillings.size() < 5) {
            fillings.add(filling);
            super.setPrice(calculateTotalCost());
            return "Fyllning tillagd";
        }
        return "Du har lagt till max antal fyllningar";
    }

    /**
     * Beräknar den totala kostnaden för tårtan baserat på storlek, fyllningar och baspris.
     *
     * @return Den totala kostnaden som en double.
     */
    public double calculateTotalCost() {
        double fillingsCost = 0;
        for (Filling filling : fillings) {
            fillingsCost += filling.getPrice();
        }
        return basePrice + fillingsCost + size.getPrice();
    }


    /**
     * Returnerar en strängrepresentation av tårtan, inklusive typ, storlek, fyllningar och totalpris.
     *
     * @return En sträng som beskriver tårtan.
     */
    @Override
    public String toString() {
        StringBuilder fillingsInfo = new StringBuilder();
        for (Filling filling : fillings) {
            fillingsInfo.append(filling.name()).append("(").append(filling.getPrice()).append("kr), ");
        }
        return String.format("Type: %s, Size: %s, Fillings: [%s] Total Price: %.2fkr",
                getName(), size, fillingsInfo.toString(), calculateTotalCost());
    }
}