package data;
/**
 * Enum CakeType representerar olika typer av kakor som kan beställas.
 * Varje kaktyp har ett visningsnamn för att göra det enklare att visa information till användaren.
 *
 * @author Omar Yassin , Adnan Alahdab
 */
public enum CakeType {
    WEDDINGCAKE("Type: Wedding Cake"),
    BIRTHDAYCAKE("Type: Birthday Cake"),
    REGULARCAKE("Type: Regular Cake"),
    Defualt("");

    /**
     * Konstruktor för CakeType.
     *
     * @param displayName Det visningsnamn som är associerat med kaktypen.
     */
    private String displayName;

    CakeType(String displayName) {
        this.displayName = displayName;
    }

    /**
     * Hämtar visningsnamnet för kaktypen.
     * @return Ett strängvärde som representerar kaktypens visningsnamn.
     */
    public String getDisplayName() {
        return displayName;
    }


    /**
     * Hämtar en array med visningsnamnen för alla kaktyper i enum.
     *
     * @return En array av strängar med visningsnamnen för alla kaktyper.
     */
    public static String[] getCakeTypeNames() {
        CakeType[] cakeTypes = CakeType.values();
        String[] cakeTypeNames = new String[cakeTypes.length];

        for (int i = 0; i < cakeTypes.length; i++) {
            cakeTypeNames[i] = cakeTypes[i].getDisplayName();
        }

        return cakeTypeNames;
    }
}