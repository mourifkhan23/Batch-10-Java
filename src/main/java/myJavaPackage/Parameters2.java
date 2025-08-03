package myJavaPackage;

public class Parameters2 {

    public void add(int a, int b) {
        a = 40;
        b = 60;

        int c = a + b;
            System.out.println(c);

    }
    public void addition(int x, int y, int z) {

        int t = x + y;
        System.out.println(t);

        int v = t + z;
        System.out.println(v);
    }


    public void subtract(int x, int y) {

        int z = y - x;
        System.out.println(z);

    }

    public void Disney(String name, String title) {

        System.out.println("My name is " + name + " and title is " + title);

    }

    public static void main(String[] args) {
        Parameters2 obj = new Parameters2();
        //obj.add("10","20");




    }






    }