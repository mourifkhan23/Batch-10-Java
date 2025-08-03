package myJavaPackage;

public class LoopIntro2 {


                    // WhileLoop - takes place in 3 lines
    public static void whileLoop(){
        //1-100 print

        int a = 1;
        while (a<=100){
            System.out.println(a);
        }

    }

                    //ForLoop- takes place in a single line
    public static void forLoop() {
        for (int a = 1; a <= 100; a++) {
            System.out.println(a);

        }

    }

    public static void main(String[] args) {
        forLoop();


    }

}
