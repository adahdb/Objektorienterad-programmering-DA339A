package view;
/**
 * Enum ButtonType representerar olika typer av knappåtgärder som kan utföras i applikationen.
 * Varje värde i enum motsvarar en specifik funktion eller menyval.
 *
 * @author DittNamn
 */
public enum ButtonType {
    /**
     * Lägger till en vald vara till aktuell beställning.
     */
    Add,
    /**
     * Representerar en meny för stycksaker, t.ex. drycker.
     */
    PerUnitItem,
    /**
     * Visar en meny för tårtor som kan beställas.
     */
    Cake,
    /**
     * Startar processen för att skapa en tårta.
     */
    MakeCake,
    /**
     * Startar processen för att skapa en anpassad tårta.
     */
    NoChoice,
    /**
     * Lägger en order och avslutar aktuell beställning.
     */
    Order,
    /**
     * Visar historik över tidigare beställningar.
     */
    OrderHistory,
    /**
     * Visar detaljer om en specifik vald order.
     */
    ViewOrder,
}
