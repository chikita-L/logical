public class vowels {

        public static void main(String[] args) {
                
                String s="shashikumarchikita";

                int vowels=0;

                int consonant=0;

                for(int i=0;i<s.length();i++){

                        char ch=s.charAt(i);

                        if(ch=='a'||ch=='i'||ch=='o'||ch=='u'||ch=='e'){
                                vowels++;
                        }else{
                                consonant++;
                        }
                }
                System.out.println("vowels:"+vowels);
                System.out.println("consonant:"+consonant);
        }
        
}
