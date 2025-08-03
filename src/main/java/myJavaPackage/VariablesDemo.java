package myJavaPackage;

public class VariablesDemo {

    /* There are few types of variables.

        1. Global Variables - the variables we create/declare inside the class

        2. Local Variables - the variables we create/declare inside the method

        3. Static Variables

        4. Parameter

    */

    // We created a variable inside a class (global), we created a variable inside the method (local), we created main and custom method
    // We cannot print or run command inside the class, we can  hold and run command only inside main method
    // Class cannot hold any command, method can hold command but cannot execute/run
    // the purpose of creating custom method


    String model = "iphone 16"; // Global variable

    public void clickPicture(){ //custom method, Local variable
        float screenSize = 5.54454f;
            System.out.println(screenSize);
    }

    public void purchaseStock(){
        double purchaseStock = 400.343493743;
            System.out.println(purchaseStock);  // We cannot create another method inside another method

            System.out.println(model);

            /*
            We cannot run screenSize in purchaseStock method because screenSize is a local variable.
            We cannot also run stockPrice in clickPicture
            It cannot run in another method. But it can run under main method.
            We can run global variable under any method -custom and main.
            To run global variable under main method, there is a mechanism
             */
    }

    public static void main(String[] args) { // Local variable
        byte ramSize = 100; // Local variable
            System.out.println(ramSize);
            //System.out.println(model);

    }

    //How to create an object of the class










}



