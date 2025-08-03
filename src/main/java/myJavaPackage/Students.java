package myJavaPackage;

public class Students {

    //declaring some variables

   String name;
   int id;
   String location;
   boolean isStudent;

   public void study(){

       System.out.println("Students study at home"); // called the method
   }


   public void homeWork() {

       System.out.println("Students bring homework in class"); // called the method

   }

    public static void main(String[] args) {

       // To create an object of the class - we first need to use the Class name, then any reference variable = new Class name();
                // Ex - Students object1 = new Students();


           Students peter = new Students(); // creating an object of the class. object1 is the reference variable
        // Peter is an object of the class. Peter is a student, does homework
           peter.name = "Peter X";   // do not need to add data type since its already declared under class
           peter.id = 102;
           peter.location = "New York";
           peter.isStudent = true;

            System.out.println("Peters full name is " + peter.name);
            System.out.println("Peters id is " + peter.id);
            System.out.println("Peters location is " + peter.location);
            System.out.println("Peter is student or not " + peter.isStudent);
            // String is used to understand better in the console

           peter.study();       // called the method, peter is able to use all the variables under class
           peter.homeWork();    // called the method
        //peter is the object

        // the method is for peter who is the object
        // we cannot run homework but an object will run the homework
        // to run we need some print statements


        Students john = new Students(); // another object of the class
        john.name = "john X";   // do not need to add data type since its already declared under class
        john.id = 103;
        john.location = "Texas";
        john.isStudent = true;

        System.out.println("johns full name is " + john.name);
        System.out.println("johns id is " + john.id);
        System.out.println("johns location is " + john.location);
        System.out.println("john is student or not " + john.isStudent);


        Students layla = new Students();


   }





}



