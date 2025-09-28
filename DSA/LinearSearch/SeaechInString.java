package DSA.LinearSearch;

import java.lang.annotation.Target;

public class SeaechInString {
    
    public static void main(String[] args) {
        String name= "Mobassar Tanjim";
        char target='p';

        System.out.println(search(name, target));
    }

    static boolean search(String str,char target){

        if(str.length()==0){
            return false;
        }

        for(int i=0;i<str.length();i++){

            if (target== str.charAt(i)){
                return true;
            }
        }


        return false;
    }
}
