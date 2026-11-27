public class inter2 {

        public static void main(String[] args) {

                King k=new King();
                k.show();

                
        }
        
}

interface A{

        default void demo(){

                System.out.println("interface A");
        }
}

interface B{

        default void demo(int i){

                System.out.println("interface B");
        }
}
class King implements A,B{

        public void show(){
                System.out.println("interface c..");
        }

       
}
