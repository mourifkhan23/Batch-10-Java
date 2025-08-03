package myJavaHomework;

import java.sql.SQLOutput;

public class Fruits {

    String name;
    String color;
    String season;
    byte quantity;
    char firstLetter;
    boolean isHealthy;
    int price;

        public void yellow (){
            System.out.println("Fruits color is a yellow fruit");
       }


       public void summer (){
           System.out.println("Fruits is a summer fruit");
        }

        public static void main(String[] args) {
            Fruits Mango = new Fruits();
            Mango.name = "Mango";
            Mango.color = "Yellow";
            Mango.season = "Summer";
            Mango.quantity = 6;
            Mango.firstLetter = 'M';
            Mango. isHealthy = true;
            Mango.price = 5;


                System.out.println("Mango full name is " + Mango.name);
                System.out.println("Mango color is " + Mango.color);
                System.out.println("Mango season is " + Mango.season);
                System.out.println("Mango quantity is " + Mango.quantity);
                System.out.println("Mango firstLetter is " + Mango.firstLetter);
                System.out.println("is Mango healthy" + Mango.isHealthy);
                System.out.println("Mango price is " + Mango.price);

            System.out.println(Mango);

    }



}