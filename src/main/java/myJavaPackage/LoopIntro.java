package myJavaPackage;

public class LoopIntro {

    public static void loopIntro() {
        System.out.println();

        int a = 1;      // initialization - starts here
        while (a <= 10) {    // condition - how many times it will loop

            System.out.println("We are learning Java"); // this shows what we will execute, anything we want

            a++;            // means a+1 - increment (value of a that we are increasing)

        }
    }
    /* if we start at 2 it will create a loop 100 times beginning at 2 */



    /* Practice - 1 Create a loop from 50-70 and print "Hello"  */

    public static void loopPractice1() {
        int a = 50;
        while (a <= 70) {

            System.out.println("Hello");
            a++;
        }

    }


    public static void loopPractice2(){
        int a =100;
        while (a>=1) {
            System.out.println("The value of a is " + a);
            a--;
        }


    }

    public static void loopPractice3(){
        int a =1;
        while (a<=100){
            if (a%2==0){    // percent is remainder
                System.out.println(a + " is an even number");

            }
            else {
                System.out.println(a + " a is an odd number");
            }
            a++; // a==2, a==3, a==4, a==5 ...
        }
    }

    public static void main (String[]args){
            //loopIntro();
            //loopPractice1();
            //loopPractice2();
            loopPractice3();


        }

    }

