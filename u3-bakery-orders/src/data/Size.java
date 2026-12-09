package data;


/**
 * Enum Size representerar olika storlekar på tårtor, inklusive pris och antal bitar.
 * Varje storlek har associerade attribut som används för att beräkna kostnad och portionsstorlek.
 *
 * @author Omar Yassin , Adnan Alahdab
 */
public enum Size {
Large (100, 20),
Medium (75, 15),
Small (50, 10),
Defualt(0,0);

    private double price;
    private int slices;

    /**
     * Konstruktor för Size.
     *
     * @param price Priset för storleken.
     * @param slices Antal bitar för storleken.
     */

    Size(double price, int slices) {
    this.price = price;
    this.slices = slices;
    }

    /**
     * Hämtar priset för storleken.
     *
     * @return Ett double-värde som representerar priset.
     */
    public double getPrice() {
        return price;
    }

    /**
     * Hämtar antal bitar för storleken.
     *
     * @return Ett heltalsvärde som representerar antalet bitar.
     */
    public int getSlices(){
        return slices;
    }
    /**
     * Hämtar en array av strängar som beskriver alla storlekar med deras priser och bitar.
     *
     * @return En array av strängar med namn, pris och antal bitar för varje storlek.
     */
    public static String[] getSizeName() {
        Size[] sizes = Size.values();
        String [] sizeNames = new String[sizes.length];

        for (int i = 0; i < sizes.length; i++) {
            sizeNames[i] = "Size: " +  sizes[i].name() + " Price: " + sizes[i].getPrice() + " Amount of pieces: " + sizes[i].getSlices();

        }

        return sizeNames;
    }
    /**
     * Hämtar priset för en specifik storlek baserat på dess index.
     *
     * @param index Index för storleken i enum.
     * @return Priset för storleken om index är giltigt, annars 0.
     */
    public static double getPriceForCalculation(int index) {
        Size[] sizes = Size.values();

        if (index >= 0 && index < sizes.length) {
            return sizes[index].getPrice();
        }
        return 0;
    }
}
