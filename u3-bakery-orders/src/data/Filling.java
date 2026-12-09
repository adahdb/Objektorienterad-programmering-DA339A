package data;
/**
 * Enum Filling representerar olika fyllningar som kan användas i tårtor.
 * Varje fyllning har ett specifikt pris som används för kostnadsberäkningar.
 *
 * Enum tillhandahåller även metoder för att hämta fyllningsinformation och priser.
 *
 * @author Omar Yassin , Adnan Alahdab
 */
public enum Filling {

    Strawberry(100),
    Choclate(85),
    Vanilla(70),
    Lemon(80),
    Caramel(75),
    DEFAULT(0);

    private double price;
    /**
     * Konstruktor för Filling.
     *
     * @param price Priset för fyllningen.
     */
    Filling (double price) {
        this.price = price;
    }
    /**
     * Hämtar priset för fyllningen.
     *
     * @return Ett double-värde som representerar priset.
     */
    public double getPrice() {
        return price;
    }

    /**
     * Hämtar en array av strängar med detaljer om alla fyllningar och deras priser.
     *
     * @return En array av strängar som innehåller namn och pris för varje fyllning.
     */
    public static String[] getFillings(){
        Filling[] fillings = Filling.values();
        String[]  fillingsDetails = new String[fillings.length];

        for(int i = 0; i< fillings.length; i++){
           fillingsDetails[i] = "Fyllning: " +  fillings[i].name()+ "Pris: " + fillings[i].getPrice();

        }
        return fillingsDetails;
    }
    /**
     * Hämtar priset för en fyllning baserat på dess index.
     *
     * @param index Index för fyllningen i enum.
     * @return Priset för fyllningen om index är giltigt, annars 0.
     */
    public static double getPriceForCalculations(int index) {
        Filling[] fillings = Filling.values();

        if (index >= 0 && index < fillings.length) {
            return fillings[index].getPrice();
        }
        return 0;
    }

    /**
     * Hämtar en array av namn och priser för alla fyllningar.
     *
     * @return En array av strängar som innehåller namn och pris för varje fyllning.
     */
    public static String[] getFillingsName(){
        Filling[] fillings = Filling.values();
        String[]  fillingsDetails = new String[fillings.length];

        for(int i = 0; i< fillings.length; i++){
            fillingsDetails[i] = "Fyllning: " +  fillings[i].name()+ "Pris: " + fillings[i].getPrice();

        }
        return fillingsDetails;
    }
}
