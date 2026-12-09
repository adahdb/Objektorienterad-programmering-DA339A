//Namn : Adnan Alahdab
//Datum: 2025-01-14
//Program: DT
package partyModel;

public class Guest {
    /* Declare instance variables for first name, last name as String-objects, 
       and age as an int and address as an Address-object.
     */
    private String firstName;
    private String lastName;
    private int age;
    private Address address;

    /* Write a default constructor (no parameters) that gives default values for
       instance variables and creates the Address-object using
       the default constructor for class Address.
       Use default values for first name, last name and age of your choice
       that will inform a user that this value isn't really set 
       and that will work for calculating statistics.

       You can handle this in this constructor or call
       the constructor below with null for all values and handle that there.
     */

    public Guest() {
        this(null, null, 0, null);
    }

    /* Write a constructor with parameters for all instance variables
       given above where the address is a reference to an Address-object
       and first name and last name are of type String adn age an int.

       Check that the values for the parameters for first name and last name
       isn't empty strings or null before assigning the values to the corresponding
       instance variables. If any value is empty or null assign a default value of your choice
       that will inform a user that this value isn't really set.

       Check the value of the parameter for age so that this is not null or a value
       less than 0 (negative age is not allowed). If age is a value less than 0 
       or null set the value of age to 0.

       If the parameter for the Address-object is null create an Address-object
       by using the default constructor for class Address.
     */
        public Guest(String firstName, String lastName, int age, Address address) {
            this.firstName = (firstName == null || firstName.isBlank()) ? "Empty" : firstName;
            this.lastName = (lastName == null || lastName.isBlank()) ? "Empty" : lastName;
            this.age = (age < 0) ? 0 : age;
            this.address = (address == null) ? new Address() : address;



        }

    /* Write a constructor with parameters for all instance variables
       given above and all instance variables for the address.
       Create the Address-object with the values given in the parameters.
       Let the Address class take care of assigning default values if any
       parameters for this object is an empty string or null.
   */

    public Guest (String firstName, String lastName, int age, Address address, String street, String zipCode, String city, Countries country) {
        this.firstName = (firstName == null || firstName.isBlank()) ? "Empty" : firstName;
        this.lastName = (lastName == null || lastName.isBlank()) ? "Empty" : lastName;
        this.age = (age < 0) ? 0 : age;
        this.address = new Address(street, zipCode, city, country);
    }

    /* Implement get- and set-methods for all instance variables,
       including variables matching the instance variables of
       the Address-object (those call getters and setters in the Address-object).

       Remember to check parameters in set-methods with the same
       rules as in the constructor above.
     */

    public Address getAddress() {
        return address;
    }

    public int getAge() {
        return age;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setAddress(Address address) {
        this.address = (address == null) ? new Address() : address;
    }

    public void setAge(int age) {
        this.age = (age < 0) ? 0 : age;
    }

    public void setFirstName(String firstName) {
        this.firstName = (firstName == null || firstName.isBlank()) ? "Empty" : firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = (lastName == null || lastName.isBlank()) ? "Empty" : lastName;
    }

    public void setStreet(String street) {
        this.address.setStreet((street == null || street.isBlank()) ? "Empty" : street);
    }

    public void setZipCode(String zipCode) {
        this.address.setZipCode((zipCode == null || zipCode.isBlank()) ? "Empty" : zipCode);
    }

    public void setCity(String city) {
        this.address.setCity((city == null || city.isBlank()) ? "Empty" : city);
    }

    public void setCountry(Countries country) {
        this.address.setCountry((country == null) ? Countries.Select : country);
    }

    public Countries getCountry() {
        return address.getCountry();
    }

    public String getCity() {
        return address.getCity();
    }

    public String getStreet() {
        return address.getStreet();
    }

    public String getZipCode() {
        return address.getZipCode();
    }




    /* Write a toString method to return a String made of first name,
       last name adn age and the address (by calling the toString method of the Address-object)
       formatted in one line (this will be shown in the window under "Guest Register" ).
     */

    @Override
    public String toString() {
        return firstName + " " + lastName + " " + age + " " + address.toString() + " ";
    }
}
