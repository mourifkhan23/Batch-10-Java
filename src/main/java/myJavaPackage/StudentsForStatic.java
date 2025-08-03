package myJavaPackage;

public class StudentsForStatic {


    //method is not global or local. its always variables that are global or local

    // declaring some variables
    String name;  // global variable/ sometimes called object variable
    int id;
    String location;
    static boolean isStudent = true; // this applies to all the object.its universal for the class. it's under class level now. if this one is not true then it is not an object


    //public void study(){ - changed to static below
    public static void study(){ // we put static b/c this is all universal for the class. all students study
    // this static belongs to the class

        System.out.println("Students study at home"); // called the method
    }


    public void homeWork() {

        System.out.println("Students bring homework in class"); // called the method

    }

    public static void main(String[] args) {

        // To create an object of the class - we first need to use the Class name, then any reference variable = new Class name();
        // Ex - Students object1 = new Students();

    //  Students peter = new Students(); // this was before. now updated class to StudentsForStatic below

        StudentsForStatic peter = new StudentsForStatic(); // we can create obj of one class into another class.
        // Peter is an object of the class. Peter is a student, does homework
        peter.name = "peter X";   // do not need to add data type since it's already declared under class
        peter.id = 102;
        peter.location = "New York";
        peter.isStudent = true;
        // variables will appear red if class name is not defined correctly


        System.out.println("peters full name is " + peter.name);
        System.out.println("peters id is " + peter.id);
        System.out.println("peters location is " + peter.location); // location will not work without peter b/c its not static

        //System.out.println("peter is student or not " + peter.isStudent);
        System.out.println("peter is student or not " + isStudent); //peter not needed anymore b/c no obj is needed for this. its static
        // String is used to understand better in the console

        peter.study();       // called the method, peter is able to use all the variables under class
        peter.homeWork();    // called the method
        //peter is the object

        // the method is for peter who is the object
        // we cannot run homework but an object will run the homework
        // to run we need some print statements


        StudentsForStatic john = new StudentsForStatic(); // another object of the class
        john.name = "john X";   // do not need to add data type since its already declared under class
        john.id = 103;
        john.location = "Texas";
        john.isStudent = true; // no longer needed. can erase b/c for john to be an obj he has to be a student

        System.out.println("johns full name is " + john.name);
        System.out.println("johns id is " + john.id);
        System.out.println("johns location is " + john.location);
        System.out.println("john is student or not " + john.isStudent);

        john.study(); // no longer need to put joh. just study is enough now
        john.homeWork();


        StudentsForStatic layla = new StudentsForStatic();
        layla.name = "layla X";   // do not need to add data type since it's already declared under class
        layla.id = 104;
        layla.location = "Texas";
        layla.isStudent = true;

        System.out.println("layla's full name is " + layla.name);
        System.out.println("layla's id is " + layla.id);
        System.out.println("layla's location is " + layla.location);
        System.out.println("layla's is student or not " + layla.isStudent);


        layla.study(); // for static, layla is not needed
        layla.homeWork();


    /*
    Members in a class are methods and variables. Member means they have certain properties/behavior.
    study is common for everyone, everyone is student,
    any object we create, can use all the variables such as name, id, location etc.
    object has access to all the variables and the methods. for that access, we have to first create an
    object of the class and then that object can have access to all those.
    method can be static too just like variables

    Static - static variables, static method

    */


    }




}
