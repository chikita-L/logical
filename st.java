public class st {
        public static void main(String[]args){

                demo d=new demo();
                d.run();
                d.well();



        }
        
}
interface A{

        void run();
        void well();
}
class demo implements A{

        public  void run(){
                System.out.println("hello...");
        }

        public  void well(){
                System.out.println("bye...");
        }
}

