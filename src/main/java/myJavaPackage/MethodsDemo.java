package myJavaPackage;

public class MethodsDemo {
    //There are 2 types of methods - 1. main method 2. custom method
    // Methods signature is method name and the parenthesis. there is no parenthesis in variable or class
    //Methods body is everything between the curly braces

    /* There cannot be 2 methods with the same name
    We can update variable but not methods
    We can write and execute commands only in main method.
    Cannot execute commands in custom methods but can write commands in custom method
    To create custom method, we use public void
    To create main method we use public static void
    Class cannot print anything b/c it cannot take command
     */

    public void communication(){
        System.out.println("We can communicate with others using iphone");
        //print is a command statement and can be used in any method, not just main method
    }

    public void record (){
        System.out.println("We can record an event");

    }

    public void click(){
        System.out.println("We can take snaps of ourselves or the nature");

    }


    public static void main(String[] args) {

    }





}
