public class CellPhone {

private int serialNumber;
private String model;
private String carrier;
private int phoneNumber;
private String owner;

public CellPhone(int SerialNumber, String model, String carrier, int phoneNumber, String owner) {

this.serialNumber = serialNumber;
this.model = model;
this.carrier = carrier;
this.phoneNumber = phoneNumber;
this.owner = owner;
}

public int getSerialNumber() {
    return this.serialNumber;
}

public String getModel() {
    return this.model;
}

public String getCarrier() {
    return this.carrier;
}

public int getPhoneNumber() {
    return this.phoneNumber;
}

public String getOwner() {
    return this.owner;
}

}

//Step 1
//Create a class named CellPhoneApplication and add the main() method.
//Create a separate class named CellPhone. This class will be your blueprint for
//creating CellPhone object instances. Similar to your own CellPhone!
//The class should have the following data members (properties):
//- serialNumber (ex: 1000000 - 9999999)
//- model (ex: iPhone X)
//- carrier (ex: AT&T)
//- phoneNumber (ex: 800-555-5555)
//- owner (ex: Dana Wyatt)
//Add a parameterless constructor (a constructor without parameters). Provide the
//following default values for all string data types in the constructor.
//- serialNumber = 0
//        - model = ""
//        - carrier = ""
//        - phoneNumber = ""
//        - owner = ""
//Provide getter and setter methods for all 5 data members