package myJavaPackage;

public class StudentsForStatic2 {

    // 0 members in this class


    // we will create an object for StudentsForStatic class in this class
    public static void main(String[] args) {
        StudentsForStatic sabrina = new StudentsForStatic(); //variable always in lower class for first word
        sabrina.name = "Sabrina Sarwar";
        sabrina.id = 105;
        sabrina.location = "NJ";

        //System.out.println(isStudent); // incorrect not taking it for print
        //System.out.println(sabrina.isStudent);

        /* Static value from another class */
        System.out.println("Sabrina is student or not " + StudentsForStatic.isStudent ); // correct way for static value from other class

        //for static variable, study will not need sabrina- it will not be obj (sabrina in this case), it will be the class.
        StudentsForStatic.study();

        //for homework, it's not static, we will need the object (sabrina)
        sabrina.homeWork();


        /*
        Static Variables
        Static keyword I have used before the methods and variables -
        We usually assign to a member as static when it is common for all the objects.
        If we define the members as static, we do not need an object to use that member.
        Static members belongs to classes, not any object.

        Main method is not a member. only variables and custom methods are members of a class. main method
        is for run.

        */







    }







}
