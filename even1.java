import java.nio.channels.Pipe.SourceChannel;

public class even1 {

        public static void main(String[] args) {
                
                for(int i=1;i<20;i++){

                        if(i%2==0){
                                System.out.println("even:"+i);
                        }else{
                                System.out.println("odd:"+i);
                        }

                }
        }
        
}
