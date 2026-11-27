import java.util.ArrayList;

public class type {

        public static void main(String[] args) {
                

                ArrayList<Integer>arr=new ArrayList<>();

                ArrayList<String>arr1=new ArrayList<>();

                System.out.println(arr.getClass());
                System.out.println(arr1.getClass());


                System.out.println(arr.getClass().equals(arr1.getClass()));
        }
        
}
