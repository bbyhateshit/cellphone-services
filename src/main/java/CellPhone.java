public class CellPhone {

private int serialNumber;
private String model;
private String carrier;
private String phoneNumber;
private String owner;

public CellPhone() {

this.serialNumber = 0;
this.model = "";
this.carrier = "";
this.phoneNumber = "";
this.owner = "";
}

public int getSerialNumber() {
        return serialNumber;
}

public void setSerialNumber(int serialNumber) {
        this.serialNumber = serialNumber;
}

public String getModel() {
        return model;
}

public void setModel(String model) {
        this.model = model;
}

public String getCarrier() {
        return carrier;
}

public void setCarrier(String carrier) {
        this.carrier = carrier;
}

public String getPhoneNumber() {
        return phoneNumber;
}

public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
}

public String getOwner() {
        return owner;
}

public void setOwner(String owner) {
        this.owner = owner;
    }

public void dial(String phoneNumber) {
    System.out.println(this.owner + "'s phone is calling " + phoneNumber);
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