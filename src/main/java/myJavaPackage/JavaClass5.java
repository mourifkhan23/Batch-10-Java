package myJavaPackage;

public class JavaClass5 {

    /*
        String is a class and a data type.
        Java is not 100 percent object-oriented program because we can create an object of the class. String is a class and
     we can create an object of the class.
        Byte is not a class and cannot create an object of the class
     */

     /* We cannot create one method inside another method. Not even in main method
        We can create variable inside a method.
        We can call one method inside another method.
        We can call one method inside main method if there is an object.
        If we have 4 methods, M1, M2, M3 and main method. If we call M1 inside M3, and we call M3 inside main method, it
        will execute both M1 and M3 b/c its inside M3.

     */
     String model = "iphone 16"; // Global variable

    public void clickPicture(){ //custom method, Local variable
        float screenSize = 5.54454f;
        System.out.println(screenSize);


    }

    public void purchaseStock(){
        double purchaseStock = 400.343493743;
        System.out.println(purchaseStock);  // We cannot create another method inside another method

        clickPicture(); // calling clickPicture method into stockPurchase method. Now it will execute both


        System.out.println(model);
    }

    // public static void main(String[] args) { // Local variable
       // byte ramSize = 100; // Local variable
       // System.out.println(ramSize);
        //System.out.println(model);

        //VariablesDemo obj = new VariablesDemo();
       // obj.purchaseStock();

    //}


    //MethodsDemo example

    public void communication(){
        System.out.println("We can communicate with others using iphone");
        //print is a command statement and can be used in any method, not just main method
    }

    public void record (){
        System.out.println("We can record an event");

        communication();
        /* we do not need to write obj b/c communication is not a class. we cannot run here. we
        are just calling here */
    }

    public void click(){
        System.out.println("We can take snaps of ourselves or the nature");

    }

    public static void main(String[] args) {

        MethodsDemo obj = new MethodsDemo(); //instantiate the class - create an object of the class. something that is concrete
        obj.click();
        obj.communication();
        obj.record();

        //Println is also a method. calling it from other class

    }




}


















