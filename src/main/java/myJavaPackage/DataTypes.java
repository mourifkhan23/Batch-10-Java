package myJavaPackage;

public class DataTypes {

/*

    byte can hold up to 127
    short - 32767
    int - 2,147,483,647
    long - 9223372036854775807
    float
    double
    boolean
    char
    String = text, like name, address, words, multiple words

        */

    public static void main(String[] args) {
        String model = "iphone 15"; // = means iphone15 is assigned to model variable. It does mean equal or same.
        model = "iphone16"; /* Java will print this b/c it thinks this is the updated data. Java always prints
              updated value. we don't have to write String or data type again b/c it recognizes the data type from previous one */

        String firstName = "Mouri";
        firstName = "Amayah"; // will print this updated firstName
                System.out.println(firstName);

                String lastName = "Khan";
        lastName = "Hossain";
                System.out.println(lastName); //if we want to print the "Khan" lastName then we just comment out the "Hossain" then print

        byte ramSize = 100;
        short stockQuantity = 30000;
        stockQuantity = 25000;
        int price = 1200000; // cannot use symbol b/c int is a whole number/
                System.out.println("The price of the iphone is $" + price);
        float screenSize = 5.54454f;
        double iphoneStockPrice = 400.343493743;
        boolean isAvailable = true;
        char size = 'L';
        char gender = 'M';

        long receiptNo = 9223372036854775807L;

        String givenName = "Mouri";

        System.out.println(givenName);


        System.out.println(model);

        System.out.println(ramSize);

        System.out.println(stockQuantity);

        System.out.println(price);

        System.out.println(screenSize);

        System.out.println(iphoneStockPrice);

        System.out.println(isAvailable);

        System.out.println(size);

        System.out.println(gender);


        //System.out.println("the model of the phone is " + model);
        //System.out.println("the size of the ram is " + ramSize);
        //System.out.println("the size of the screen is " + screenSize);


        //System.out.println("The model of the phone is " + model + ". This is the latest model");

        //System.out.println("The model of the phone is " + model + ". \n This is the latest model as of now. ");

        //System.out.println("The size of the phone ram is " + ramSize + ". \t The price depends on the ramSize too");

        // Printing multiple variables in a single line -example below

       System.out.println("The phone model is " + model + " ramSize is " + ramSize + " StockQuantity is "
       + stockQuantity);


        // How to update the variable
            // Example - model = "iphone16"


        System.out.println("Git change");


    }






}





