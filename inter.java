public class inter {

        public static void main(String[] args) {

                demo d=new demo();
                d.run();
                d.show();
                
        }
        
}
interface A{

        void run();
}

interface B{

        void show();
}

class demo implements A,B{

        public void run(){

                System.out.println("hello...");
        }

        public void show(){
                System.out.println("bye...");
        }
}
