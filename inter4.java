public class inter4 {

        public static void main(String[] args) {

                well w=new well();
                w.demo();
                
        }
        
}
interface A{

        default void demo(){
                System.out.println("this is A interface...");
        }
}
interface B{

        default void demo(){

                System.out.println("this is B interface...");
        }
}
interface C{

        default void demo(){
                System.out.println("this is C interface...");
        }
}

class well implements A,B,C{

        public void demo(){

                A.super.demo();
                B.super.demo();
                C.super.demo();
        }
}
