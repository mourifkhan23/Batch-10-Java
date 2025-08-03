package myJavaPackage;

public class ParametersDemo {

    // Parameter belongs to method only

    public void addition(){   //parameter sits in between the parenthesis
        int a = 20;      //20 has been assigned to a. value of 'a' is not 20
            a = 60;      // run will show updated value only and it can be changed
        int b = 30;
            b = 70;

        int c = (a + b);
                System.out.println(c);

    }

                        // Ex - created for parameters explanation
        public void add(int a, int b, int d){      //Parameter
        // parameters are values within the parenthesis. also one kind of local variable
        // a and b are variables and int is a data type
            // d added later
          // a = 20; // no need to add int, since variable is already defined in method (int,int)
          // b = 30;

            int c = a+b;
                    System.out.println(c);

            int e = c+d;
            System.out.println(e);
        }

        public void addition2(){
            add (40,50, 60);      //Argument
            // calling add method into addition2

        }


        public void information(String name, String profession){
            //String name = "Bashir";  // name and profession can change, so we don't put it here
           // String profession = "IT Training";

           System.out.println("My name is " + name + " and profession is " + profession);

        //EX - public void information(String name, String profession){
    }

        public static void main(String[] args) {
        ParametersDemo obj = new ParametersDemo();
            obj.addition();

        //ParametersDemo obj = new ParametersDemo();

              //  obj.add(70,90);
            /* use apostrophe to show a and b. it will format itself
        I can call this method again by typing obj.add (values) or I can change values in the first one
        a and b will be highlighted now b/c d value is not added */


                obj.add (70,90, 100);

               obj.addition2();

                obj.information("Bashir", "IT Trainer");

        // we put the name and profession when we call the method.
        // we used quotation here because our data type is String

         // only in case of parameter, we need to add values to the method
    }




}
