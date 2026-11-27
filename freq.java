import java.util.HashMap;

public class freq {

        public static void main(String[] args) {
                
                String s="chikita";

                char[]ch=s.toCharArray();

                HashMap<Character,Integer>mp=new HashMap<>();

                for(int i=0;i<ch.length;i++){
                        

                        if(mp.containsKey(ch[i])){

                                int freq=mp.get(ch[i])+1;
                                mp.put(ch[i], freq);
                        }
                        else{
                                mp.put(ch[i], 1);
                        }
                }
                System.out.println(mp);
        }
        
}
