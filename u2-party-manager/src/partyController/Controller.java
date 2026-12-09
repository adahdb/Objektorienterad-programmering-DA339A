//Namn : Adnan Alahdab
//Datum: 2025-01-14
//Program: DT
package partyController;

import partyView.*;
import partyModel.*;

import javax.swing.*;

/* You will need to change and add some code in this class.
   Read the code and comments to understand what is done in
   different parts of the code. Run the program with its
   fake data to understand what is happening.

   Then you add code in this class according to instructions and finish the classes
   Address, Guest and GuestManager according to comments
   in those classes.

   No changes or additions are necessary in classes in
   package partyView. But you are welcome to look at the code
   in those classes.

 */

public class Controller {
    MainFrame mainFrame; // the main association to the GUI from the controller-class, GUI classes are in package partyView
    GuestManager guestManager;  //class GuestManager is in package partyModel

    //Cunstroctur thats called from main program to create a controller object. Accepts the man number of guests that the user provides
    public Controller(int maxNbrOfGuests) {
        //creates an object of guestmanager and assigns it to the variabel guestManager
        guestManager = new GuestManager(maxNbrOfGuests);

        // creates an object of mainframe, the gui popup, and assigns it to the mainFrame variabel
        mainFrame = new MainFrame(this); // give the GUI a reference to the Controller-object by using this to send a reference to the Controller-object

        //calls a method available in the view object to update the guestlist with the infostring array we get returned from getinfostrings method in register.
        mainFrame.updateGuestList(guestManager.getInfoStrings());

        //Set some values in the fields to the left in the GUI
        setDefaultValuesInView();
    }

    /* This method is called from the GUI-classes when a button is pressed.
       The parameter is an Enum (look at Enum ButtonType in package partyView)
       that is used to keep track of types of buttons between
       the GUI-classes and the controller.
     */
    //A switch case method that acts according to what button is pressed by the user
    //Recieves a button type.
    public void buttonPressed(ButtonType button){
        int index; //variable used in two switch cases below
        switch (button) {
            case Add:

                /* Below are some code to get the information from the fields to the
                   left in the GUI "Guest Information" and display that in the prompt for show.
                   You can delete this example code later.
                */
                //debug
                System.out.println("First name: "+ mainFrame.getFirstNameText());
                System.out.println("Last name: "+ mainFrame.getLastNameText());
                System.out.println("Age: "+ mainFrame.getAgeText());
                System.out.println("Street: "+ mainFrame.getStreetText());
                System.out.println("Zip code: "+ mainFrame.getZipCodeText());
                System.out.println("City: "+ mainFrame.getCityText());


                Object item = mainFrame.getCountriesItem(); //get the item chosen in the drop-down list of countries, the program handles this as just an Object-object
                Countries country = (Countries) item; //make it a Countries object - we know that this is supposed to be that, this type of type conversion can be risky
                //debug
                System.out.println("Country: "+country.toString());

                //get age in string format by calling getagetext method in mainframe and convert the result to an integer.
                int age = convertAge(mainFrame.getAgeText()); //get the text from interface for age and convert to int

                /* ADD CODE HERE to add a guest to the list in the GuestManager-object
                   referenced by instance variable register. Use a method in GuestManager
                   that takes the parameters needed for a Guest-object to be created.
                   Let classes GuestManager, Guest and Address handle empty Strings or null values.
                 */

                //Method to retrieve guest information to add new guest
                String firstName = mainFrame.getFirstNameText();
                String lastName = mainFrame.getLastNameText();
                String street = mainFrame.getStreetText();
                String zipCode = mainFrame.getZipCodeText();
                String city = mainFrame.getCityText();
                country = (Countries) mainFrame.getCountriesItem();
                Address address = new Address(street, zipCode, city, country);

                //Call addguest method in guestmanager to add the guest
                guestManager.addGuest(firstName, lastName, age, new Address(street, zipCode, city, country), street, zipCode, city, country);

                break;

            case Change:

                //Get the index of the guest that the user clicks on and save it in index
                index = mainFrame.getListIndex();
                //checks if the user selected a guest or not after pressing change
                if (validateIndex(index)) { //validateIndex is a private method in this class
                    //to check wether the guest exists we search for the guest by providing the index that we got
                    //We have confirmed that the user clicked on something but we need to doublecheck the user exists
                    //call the method that retrives the guest at the index we provide and save him to guesttochange
                    Guest guestToChange = guestManager.getGuestAt(index);
                    //Check if guest exists
                    if (guestToChange != null){
                        /* ADD CODE HERE to change information in the Guest-object
                           referenced by guestToChange.
                           We do not know which information was changed, so we update everything.
                           You need to use setters from class Guest for this (and in turn setters in class Address in class Guest).
                           In the code above in the Add-choice of the switch-statement
                           you can see how to get the information from the GUI.
                         */
                        //if he exists, we change his information...
                        guestToChange.setFirstName(mainFrame.getFirstNameText());
                        guestToChange.setLastName(mainFrame.getLastNameText());
                        guestToChange.setAge(convertAge(mainFrame.getAgeText()));
                        guestToChange.setStreet(mainFrame.getStreetText());
                        guestToChange.setZipCode(mainFrame.getZipCodeText());
                        guestToChange.setCity(mainFrame.getCityText());
                        guestToChange.setCountry((Countries) mainFrame.getCountriesItem());

                        //...otherwise we display error message
                    } else {
                        JOptionPane.showMessageDialog(null, "Did not find match in list to change");
                    }
                }
                break;

            //Method to delete guest
            case Delete:
                //Get the index of the guest that the user clicks on and save it in index
                index = mainFrame.getListIndex();
                //check if we pressed on something or not
                if (validateIndex(index)) {
                    /*
                     ADD CODE HERE that calls the method to delete an item for the GuestManager-object register
                    */
                    //If pressed, delete guest that we clicked on
                    guestManager.deleteGuest(index);
                }
                break;

            //Method to print out statistics
            case Statistics:
                //Displays the information returned from the getStatistics method
                JOptionPane.showMessageDialog(null, guestManager.getStatistics());
            break;
        }

        /* Update information i GUI after changes.
           These are not precision changes - everything is updated,
           even if it might not be needed.

           It is important to keep the list in GuestManager with information about Guests
           matched with what is shown in the GUI. Otherwise, it will not match when we want
           to change or delete a guest from the list.
         */
        //Code used to update amount of guests.
        //Calls getnbrofguest method in guestmanager to retrieve the amount of guests in the array
        int attendance = guestManager.getNbrOfGuests();
        //Converts the value in attendance to string and sends it as a parameter to setnumguests to set the value
        mainFrame.setNumGuest(Integer.toString(attendance));
        //Updates the guest list after each procedure is done
        mainFrame.updateGuestList(guestManager.getInfoStrings());
    }

    /* This method is called when something is changed,
       such as when the user chooses a guest in the list
       to the right in the GUI-window.
       It should update the fields to the left in the GUI-window
       with information from the selected guest.
     */
    //Method used to update the left side panel input boxes with the information of the guest that we click on
    //in the right panel
    private void updateView(int index) {

        if (validateIndex(index)) {
            Guest guest = guestManager.getGuestAt(index); // Retrieve the guest from the GuestManager
            if (guest == null) {
                JOptionPane.showMessageDialog(null, "The selection did not match a guest");
                //debug
                System.out.println("Given index: " + index + " did not contain a Guest-object");
                setDefaultValuesInView();
            } else {
                // Set the information in the GUI with the guest's details
                mainFrame.setFirstNameText(guest.getFirstName());
                mainFrame.setLastNameText(guest.getLastName());
                mainFrame.setAgeText(Integer.toString(guest.getAge())); // Convert age to String
                mainFrame.setStreetText(guest.getAddress().getStreet());
                mainFrame.setZipCodeText(guest.getAddress().getZipCode());
                mainFrame.setCityText(guest.getAddress().getCity());
                mainFrame.setCountriesItem(guest.getAddress().getCountry());
            }
        }
    }

    /* Method used to create the drop-down menu of countries
       in the GUI.
     */
    public Countries [] getCountriesItems() {
        return Countries.values ();
    }

    /* This method is called from the GUI when the user changes selection in the
       list to the right in the GUI. It updates the information to the left in the GUI
       to match the selected guest.
     */
    public void guestListIndexChanged(int index) {
        if(validateIndex(index)) {
            updateView(index);
        }
    }

    /* This method is used to check that we have gotten an index
       that is not a negative value from the GUI.
       If no row is chosen in the view to the right in the GUI
       we will get the value -1 and then we show an error message for the user.
     */
    //Method to check if the index we recieve from the gui when a user clicks on someone, is positive or negative.
    //If nothing pressed then by default gui returns -1, if thats the case show an error message.

    private boolean validateIndex(int index) {
        boolean ok = true;
        if (index < 0) {
            JOptionPane.showMessageDialog(null, "You have not selected anything");
            ok = false;
        }
        return ok;
    }

    /* This method uses try-catch to convert a String to an int.
       If the string is not a numeric value the value 0 will be returned.
     */
    private int convertAge(String ageText){
        int age = 0;
        try {
            age = Integer.parseInt(ageText); //try to convert to int
        } catch (NumberFormatException e) {
            age = 0; //something went wrong and age is set to 0
        }
        return age;
    }

    /* This method is used to set some default values in the
       fields to the left in the GUI.
     */
    private void setDefaultValuesInView(){
        mainFrame.setFirstNameText("First name");
        mainFrame.setLastNameText("Last name");
        mainFrame.setAgeText("0");
        mainFrame.setStreetText("Street");
        mainFrame.setZipCodeText("zip code");
        mainFrame.setCityText("City");
        mainFrame.setCountriesItem(Countries.Select);
    }

}
