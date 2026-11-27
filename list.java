import java.util.HashMap;

public class list {

        public static void main(String[] args) {
                

                int[]list={10,20,10,20,30,10,20,30,30};

                HashMap<Integer,Integer>mp=new HashMap<>();

                for(int i=0;i<list.length;i++){

                        if(mp.containsKey(list[i])){
                                int freq=mp.get(list[i])+1;
                                mp.put(list[i], freq);
                        }
                        else{
                                mp.put(list[i], 1);
                        }
                }
                System.out.println(mp);
        }
        
}
