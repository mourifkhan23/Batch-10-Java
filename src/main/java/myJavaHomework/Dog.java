package myJavaHomework;

public class Dog {

    String name;
    String breed;
    char gender;
    byte age;
    boolean isFriendly;
    int weight;
    String food;

        public void husky(){
                System.out.println("Dog is husky dog");
    }

        public void gender(){
                System.out.println("Dog is a male dog");


    }

        public static void main(String[] args) {
            Dog Rex = new Dog();
            Rex.name = "Rex";
            Rex.breed = "husky";
            Rex.age = 2;
            Rex. isFriendly = true;
            Rex. gender = 'M';
            Rex. weight = 55;
            Rex.food = "salmon";


            System.out.println("Rex full name is " + Rex.name);
            System.out.println("Rex breed is " + Rex.breed);
            System.out.println("Rex gender is " + Rex.gender);
            System.out.println("Rex age is "+ Rex.age);
            System.out.println("is Rex friendly or not " + Rex.isFriendly);
            System.out.println("Rex weight is " + Rex.weight);
            System.out.println("Rex food is " + Rex.food);


    }





}
