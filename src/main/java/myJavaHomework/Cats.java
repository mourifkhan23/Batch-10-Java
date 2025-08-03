package myJavaHomework;

public class Cats {
    String name;
    String breed;
    byte age;
    byte weight;
    char gender;

    boolean isVaccinated;
    String food;



    public void eat(){
        System.out.println("Cats eats food");
    }
    public void shorthair(){
        System.out.println("Cats is a shorthair cat");
    }

    public static void main(String[] args) {
        Cats Potato = new Cats();
        Potato.name = "Potato";
        Potato.breed = "domestic shorthair";
        Potato.age = 4;
        Potato.isVaccinated = true;
        Potato.gender = 'M';
        Potato.food = "chicken";


        System.out.println("Potatos full name is " + Potato.name);
        System.out.println("Potatos breed is " + Potato.breed);
        System.out.println("Potato age is " + Potato.age);
        System.out.println("is Potato vaccinated or not " + Potato.isVaccinated);
        System.out.println("Potatos food is " + Potato.food);






        Cats obj2 = new Cats();
        obj2.name = "Kitty";
        obj2.breed = "siamese";
        obj2.gender = 'F';
        obj2.food = "tuna";
        System.out.println("obj2 name is " + obj2.name);
        System.out.println("obj2 breed is " + obj2.breed);
        System.out.println("obj2 gender is a " + obj2.gender);
        System.out.println("obj2 eats " + obj2.food);


        System.out.println (Potato);
    }




}




