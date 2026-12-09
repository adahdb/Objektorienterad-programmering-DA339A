//Namn : Adnan Alahdab
//Datum: 2025-01-14
//Program: DT
package partyModel;

public class Address {
   /* Declare instance variables for street, city, zip code as String-objects
      and country by using the enum Countries
    */

private String street;
private String city;
private String zipCode;
private Countries country;


  /* Write a default constructor (with no parameters) that gives default values for instance variables.
     Set default values for instance variables by calling the other constructor
     below using the this reserved word and:
     - Alternative 1: with arguments that are default values
       of your choice that will inform a user that this value isn't really set.
     - Alternative 2: Use null for all arguments and call the constructor below and handle that there.
   */

    public Address() {
        this (null, null, null, Countries.Select);
    }





  /* Write a constructor with parameters for all instance variables
     given above. Set instance variables to values from parameters.

     Check that the values for the parameters street, zipCode and city
     isn't empty strings or null before assigning the values to the
     corresponding instance variables.

     If any value is empty or null assign a default value of your choice
     that will inform a user that this value isn't really set.

     If the parameter country is null set this to Countries.Unknown
   */

  public Address(String street, String zipCode, String city, Countries country) {

      this.street = (street == null || street.isBlank()) ? "Empty" : street;
      this.zipCode = (zipCode == null || zipCode.isBlank()) ? "Empty" : zipCode;
      this.city = (city == null || city.isBlank()) ? "Empty" : city;
      this.country = (country == null) ? Countries.Select : country;

  }


  /* Implement get- and set-methods for all instance variables.
     Remember to check parameters in set-methods with the same
     rules as in the constructor above.
   */

    public Countries getCountry() {
        return country;
    }

    public String getCity() {
        return city;
    }

    public String getStreet() {
        return street;
    }

    public String getZipCode() {
        return zipCode;
    }

    public void setCountry(Countries country) {
        this.country = (country == null ) ? Countries.Select : country;
    }

    public void setZipCode(String zipCode) {
        this.zipCode = (zipCode == null || zipCode.isBlank() ) ? "Empty" : zipCode;
    }

    public void setCity(String city) {
        this.city = (city == null || city.isBlank() ) ? "Empty" : city;
    }

    public void setStreet(String street) {
        this.street = (street == null || street.isBlank() ) ? "Empty" : street;
    }

    /* Write a toString method to return a String-object made of the address details,
     formatted as one line (this will be shown in the window under "Guest Register" ).
   */


    public String toString() {
        return street + ", " + zipCode + " " + city + ", " + country;
    }

}
