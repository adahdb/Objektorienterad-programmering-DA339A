/*
  Author: Adnan Alahdab
  Study program: Datateknik
*/
import java.util.Scanner;

public class DA339A_U1 {
  Scanner input = new Scanner(System.in);
  // an array to use for testing, replace as needed to test your code
  static String[][] guestList = {{"Adam Ason", "35"},
                                 {"Berta Bson", "70"},
                                 {"Ceasar Cson", "12"},
                                 {"",""},
                                 {"",""},
                                 {"",""},
                                 {"",""},
                                 {"",""},
                                 {"",""},
                                 {"",""},
                               };


 /* Parameters for methods below may NOT be changed and HAVE TO BE USED as intended for a passing grade.*/

  /**
   * This method makes sure to print the information about the guests 
   * (name and age) from the guest list in the terminal for the user. 
   * The print out shall show name, age and a number representing the guest's place in the guest list. 
   * Empty places in the guest list will NOT be shown.
   */
  public static void printGuestInformation() {
    System.out.println("--------------------------------------------------");
    System.out.println("Du valde att skriva ut Gästlistan"); //you don't need to keep this line
    System.out.println();

    // Add your code here
    for (int i = 0; i < guestList.length; i++) {
      boolean rowIsEmpty = false;   
      if (guestList[i][0]!= "" && guestList[i][1]!= "") {
        System.out.print(i + ". " + guestList[i][0] + ", ");
        System.out.print(guestList[i][1]);
        rowIsEmpty = true;
      }
      
      if (rowIsEmpty) {
        System.out.println();
      }
      
    }

    System.out.println("");

  }

  /**
   * This method makes sure to print the whole guest list in the terminal for the user. 
   * If a place in the guest list contains data for a guest the guest's name and age is shown. 
   * If a place in the guest list is empty a text stating that the place in empty is shown. 
   * In both cases a number representing the place in the guest list is shown.
   */
  public static void printGuestList() {
    System.out.println("You chose to print the guest list"); //you don't need to keep this line
    // Add your code here

    for (int i = 0; i < guestList.length; i++) {
      if (guestList[i][0].equals("")) {
        System.out.print(i + ". Platsen är tom");
      } else {
        System.out.print(i + ". " + guestList[i][0] + ", " + guestList[i][1]);
      }
      System.out.println();
           
      
    }

  }

  /**
   * This method makes sure to print statistics about the guest list to the user. 
   * The following statistics shall be shown:
   * -	Total number guests
   * -	Total number of adult guests
   * -	Total number of child guests
   * -	Who the oldest guest is and thier age
   * -	Who the youngest guest is and their age
   */
  public static void printStatistics() {
    System.out.println("--------------------------------------------------");
    System.out.println("Du valde att skriva ut statisktik på gästerna"); //you don't need to keep this line
    // Add your code here
    int numberOfGuests = 0;
    int numerOfadults = 0;
    int childGuests = 0;
    int oldestGuestAge = -1;
    int youngestGuest = Integer.MAX_VALUE;
    String oldestGuestName = "";
    String youngestGuestName = "";


    for (int i = 0; i < guestList.length; i++) { 
      
      if (guestList[i][1] != "") {      
        
        numberOfGuests++;
  
        if(Integer.parseInt(guestList[i][1]) > 13) {
          numerOfadults++;
        }

        if (Integer.parseInt(guestList[i][1]) <= 13) {
          childGuests++;
        }
        
      }
    }

    
    for (int i = 0; i < guestList.length; i++) {
      if (guestList[i][1]!= "") {
        int currentAge = Integer.parseInt(guestList[i][1]);
        if (currentAge > oldestGuestAge) {
          oldestGuestAge = currentAge;
          oldestGuestName = guestList[i][0];
        }

        if (currentAge < youngestGuest) {
          youngestGuest = currentAge;
          youngestGuestName = guestList[i][0];
        }
      }
    }
      

  
    
    System.out.println("Totalt antal gäster: " + numberOfGuests);
    System.out.println("Antalet vuxna gäster är: " + numerOfadults);
    System.out.println("Antalet unga gäster är: " + childGuests);
    if (numberOfGuests == 0) {
      System.out.println("Det finns inga gäster i listan.");
    } else {
      System.out.println("Den äldsta gästen är: " + oldestGuestName + ", " + oldestGuestAge);
      System.out.println("Den yngsta gästen är: " + youngestGuestName + ", " + youngestGuest);
    }


  }

  /**
   * This method adds a guest to the guest list. 
   * The information that is added to the guest list is defined in the method parameters. 
   * If a user tries to add a guest to a full guest list an error messages informing the user 
   * about this will be shown and no guest added to the list.
   * @param name The name of the guest to add
   * @param age The age of the guest to add as a String
   */
  public static void addGuest(String name, String age) {
    System.out.println("You chose to add a guest"); //you don't need to keep this line
    // Add your code here
    boolean isFull = true;
    for (int i = 0; i < guestList.length; i++) { 
      if (guestList[i][0] == "") {
        guestList[i][0] = name;
        guestList[i][1] = age;
        isFull = false;
        break;
      }
    }

    if (isFull) {
      System.out.println("Gästlistan är full. Gäster kan inte läggas till.");
    }

  }

  /**
   * This method changes the name of a specific guest in the guest list. 
   * Which guest's name is changed is decided by a method parameter. 
   * If a user tries to change the name at a place in the list that has 
   * no current guest an error message informing the user about this 
   * will be shown and no data in the guest list is changed.
   * @param index The index of the guest whose name shall be changed.
   * @param newName The new name of the guest at place given by index.
   */
  public static void changeNamneOfGuest(int index, String newName) {
    // Add your code here
    // Om platsen inte är tom och 
    while (true) {
      if (checkWithinArray(index) && !checkIfEmpty(index)) {
        guestList[index][0] = newName;
        break;
      }
      //om platsen utanför array
      else if (!checkWithinArray(index)) {
        while (!checkWithinArray(index)) {
         index = withinArrayInput(index);
        }
      }
      //om plats är tom
      else if (checkIfEmpty(index)) {
        System.out.println("Platsen du angav är tom.");
        return;
      }
    }
    
    
  }

  /**
   * This method changes the age of a specific guest in the guest list. 
   * Which guest's age is changed is decided by a method parameter. 
   * If a user tries to change the age at a place in the list that has 
   * no current guest an error message informing the user about this 
   * will be shown and no data in the guest list is changed.
   * @param index The index of the guest whose age shall be changed.
   * @param newAge The new age, as a String, of the guest at place given by index.
   */
  public static void changeAgeOfGuest(int index, String newAge) {
    // Add your code here
    while (true) {
      if (checkWithinArray(index) && !checkIfEmpty(index)) {
        guestList[index][1] = newAge;
        break;
      }
      //om platsen utanför array
      else if (!checkWithinArray(index)) {
        while (!checkWithinArray(index)) {
         index = withinArrayInput(index);
        }
      }
      //om plats är tom
      else if (checkIfEmpty(index)) {
        System.out.println("Platsen du angav är tom.");
        return;
      }
    }
    
  }

  /**
   * This method removes a guest at a given index from the guest list. 
   * The data at this index is replaced by empty Strings. 
   * If no guest exists at the given index an error message informing 
   * the user about this will be shown and no data in the guest list is changed.
   * @param index The index of the place where a guest is to be removed.
   */
  public static void removeGuest(int index) {
    
    // Add your code here
    while (true) {
      if (checkWithinArray(index) && !checkIfEmpty(index)) {
        guestList[index][0] = "";
        guestList[index][1] = "";
        System.out.println("Gästen har tagits bort");
        break;
      }
      //om platsen utanför array
      else if (!checkWithinArray(index)) {
        while (!checkWithinArray(index)) {
         index = withinArrayInput(index);
        }
      }
      //om plats är tom
      else if (checkIfEmpty(index)) {
        System.out.println("Platsen du angav är tom.");
        return;
      }
    }

    
  }

  /**
   * This method changes places in the guest list for the data existing 
   * at those places given by the parameters. It is possible to change 
   * places between data even if one or both places contains empty strings. 
   * This gives the user the possibility to change the place of one guest 
   * to an empty place in the guest list.  
   * If the two parameters have the same value an error message informing 
   * the user about this will be shown and no data in the guest list is changed.
   * @param index1 First index involved in the change of places
   * @param index2 Second index involved in the change of places
   */
  public static void changePlaces(int index1, int index2) {
    System.out.println("You chose to switch places between index "+index1+" and "+index2); //you don't need to keep this line
    // Add your code here
    Scanner input = new Scanner(System.in);
    while (true) { 
      if (checkWithinArray(index2) && checkWithinArray(index1) && !(index1 == index2)) {
        String tempAge = guestList[index1][1];
        String tempName = guestList[index1][0];

        guestList[index1][1] = guestList[index2][1];
        guestList[index1][0] = guestList[index2][0];

        guestList[index2][1] = tempAge;
        guestList[index2][0] = tempName;
        break;
      }

      else if (!checkWithinArray(index1)) {
        index1 = withinArrayInput(index1);
      }

      else if (!checkWithinArray(index2)) {
        index2 = withinArrayInput(index2);
      }

      else if (index1 == index2) {
        while (index1 == index2) {
          System.out.println("Du har valt samma plats. Det går inte att byta plats på samma platser. Ange olika platser");
          System.out.println("Ange plats för första gäst");
          while (!input.hasNextInt()) {
            System.out.println("Ogiltig inmatning. Vänligen ange ett heltal:");
            input.next(); 
          }
          index1 = input.nextInt();

          System.out.println("Ange plats för andra gäst");
          while (!input.hasNextInt()) {
            System.out.println("Ogiltig inmatning. Vänligen ange ett heltal:");
            input.next(); 
          }
          index2 = input.nextInt();


        }
      }
    }

    





  }

  /**
   * This method prints the program menu in the terminal for the user to view.
   */
  public static void printMenu() {
    // Add your code here

    System.out.println("--------------------------------------------------");
    System.out.println("Välkommen. Välj en funktion som visas i listan nedan genom att knappa in nummret");
    System.out.println("[1] Skriv Ut Gästlista");
    System.out.println("[2] Skriv Ut Information På Gästerna I Listan");
    System.out.println("[3] Lägg Till En Gäst");
    System.out.println("[4] Ändra Namn På Gäst");
    System.out.println("[5] Ändra Ålder På Gäst");
    System.out.println("[6] Byt Plats För Två Gäster");
    System.out.println("[7] Ta Bort Gäst");
    System.out.println("[0] Avsluta Programmet");

    

  }

  /**
   * This method reads the menu choice from the user and returns the choice the user made as an integer.
   * @return The menu choice made by the user represented by an integer value of type int.
   */
  public static int readMenuChoice() {
    System.out.println("\nAnge ett val:");
    System.out.println("--------------------------------------------------"); //you don't need to keep this line'

    // Add your code here
    Scanner input = new Scanner(System.in);
    int menyVal;

    while (true) {
      if (input.hasNextInt()) {
          menyVal = input.nextInt();

          
          if (menyVal >= 0 && menyVal <= 7) {
              return menyVal; 
          } else {
              System.out.println("Val ogiltigt. Ange ett tal mellan 0 och 7.");
          }
      } else {
          System.out.println("Val ogiltigt. Ange ett heltal.");
          input.next(); 
      }
  }
}

  public static String inputName() {
    System.out.println("Ange namn:");
    Scanner input = new Scanner(System.in);
    
    String name = input.nextLine();
    while (name.isEmpty()) {
      System.out.println("Ange ett namn!");
      name = input.nextLine();

      if (!name.isEmpty()) {
        break;
      }
    }

    return name;
    
  }

  public static String inputAge() {
    System.out.println("Ange ålder:");
    Scanner input = new Scanner(System.in);
    String age;
    while (true) {
      if (input.hasNextInt()) {
        int tempAge = input.nextInt();
        age = String.valueOf(tempAge); 
        break; 
      } else {
        System.out.println("Ange ett heltal för ålder");
        input.next(); 
      }
   }

    input.nextLine(); 
    return age;
  }
  
  public static String inputNewName() {
    System.out.println("Ange nytt namn:");
    Scanner input = new Scanner(System.in);
    String newName = input.nextLine();

    while (newName.isEmpty()) {
      System.out.println("Ange ett namn!");
      newName = input.nextLine();

      if (!newName.isEmpty()) {
        break;
      }
    }
    return newName;
  }

  public static int inputPlace() {
    System.out.println("Ange gästens plats:");
    Scanner input = new Scanner(System.in);

    while (!input.hasNextInt()) {

      System.out.println("Ogiltig inmatning. Vänligen ange ett giltigt heltal för platsen.");
      input.next();
      
    }
    return input.nextInt();
    
  }

  public static String inputNewAge() {
    System.out.println("Ange nya ålder:");
    Scanner input = new Scanner(System.in);
    String newAge;
    while (true) {
      if (input.hasNextInt()) {
          int age = input.nextInt();
          newAge = String.valueOf(age); 
          break; 
      } else {
          System.out.println("Ange ett heltal för ålder");
          input.next(); 
      }
  }

  input.nextLine(); 
  return newAge; 
}

  public static int inputFirstIndex() {
    System.out.println("Ange platsen för första gästen:"); 
    Scanner input = new Scanner(System.in);

    while(!input.hasNextInt()) {
      System.out.println("Ogiltig inmatning. Vänligen ange ett giltigt heltal för plats.");
      input.next();
    }

    return input.nextInt();
  }

  public static int inputSecondIndex() {
    System.out.println("Ange platsen för andra gästen:"); 
    Scanner input = new Scanner(System.in);

    while(!input.hasNextInt()) {
      System.out.println("Ogiltig inmatning. Vänligen ange ett giltigt heltal för plats.");
      input.next();
    }

    return input.nextInt();
  }

  public static int inputRemoveGuestIndex() {
    System.out.println("Ange platsen på gästen du vill ta bort:"); 
    Scanner input = new Scanner(System.in);

    while(!input.hasNextInt()) {
      System.out.println("Ogiltig inmatning. Vänligen ange ett giltigt heltal.");
      input.next();
    }

    return input.nextInt();
  }

  //Kolla om platsen är inom array
  public static boolean checkWithinArray(int index) {
     
    if (index < guestList.length && index >= 0) {
      return true;
    }

    else {
      return false;
    }
    
  }

  //Kolla om platsen är tom
  public static boolean checkIfEmpty(int index) {
    
    if (guestList[index][0].isEmpty()) {
      return true;
    }
    return false;
    
  }

  //Ny input för plats om inte inom array
  public static int withinArrayInput(int index) {
    Scanner input = new Scanner(System.in);
    while (true) {
      
      if (checkWithinArray(index)) {
          return index; 
      } else {
          
          System.out.println("Platsen du angav finns inte i listan. Ange en giltig plats:");
          while (!input.hasNextInt()) {
              System.out.println("Ogiltig inmatning. Vänligen ange ett heltal:");
              input.next(); 
          }
          index = input.nextInt(); 
      }
  }
  }





  
  
  
  
  
  
  
  
  
  
  public static void main(String[] args) {
     // Add you code here with the loop that handles the user's menu choices.
     Scanner input = new Scanner(System.in); //ändra till metod att ta inputen 
     int menyVal;
      String name;
      String newName;
      String age;
      String newAge;
      int index;
      int index1, index2; //ha bara två index senare. inte 3

    do { printMenu(); 
      menyVal = readMenuChoice();//felhantering. visa menyval igen om man anger fel input
     
      switch (menyVal) {

        case 1: 
        printGuestInformation();
        break;

        case 2:
        printStatistics();
        break;

        case 3: 
        name = inputName(); 
        age = inputAge();
        addGuest(name, age);

        break;

        case 4: 
        newName = inputNewName();
        index = inputPlace();
        changeNamneOfGuest(index, newName);
        break;

        case 5:
        newAge = inputNewAge();
        index = inputPlace();
        changeAgeOfGuest(index, newAge);
        break;

        case 6: 
          printGuestList();
          index1 = inputFirstIndex(); 
          index2 = inputSecondIndex();
          changePlaces(index1, index2);
        break; 
        
        case 7: 
        index = inputRemoveGuestIndex();
        removeGuest(index);
        break;

        

      }

    }while (menyVal != 0 ); System.out.println("--------------------------------------------------\nDu valde att avsluta programmet\n--------------------------------------------------"); 

      


     
  }
}
