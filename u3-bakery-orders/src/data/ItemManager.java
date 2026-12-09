package data;
/**
 * Interface ItemManager definierar de grundläggande metoder som alla objekt av typen Item ska implementera.
 * Det används för att säkerställa enhetlighet bland alla objekt som hanteras i applikationen.
 *
 * @author Omar Yassin, Adnan Alahdab
 */
public interface ItemManager {

    /**
     * Hämtar priset för ett objekt.
     *
     * @return Priset som en double.
     */

    double getPrice();


    /**
     * Hämtar namnet på ett objekt.
     *
     * @return Namnet som en sträng.
     */
    String getName();
}
