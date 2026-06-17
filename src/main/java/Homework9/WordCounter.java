/**@author <Ketevan Khatiashvili>*/
package Homework9;

import java.util.HashMap;

public class WordCounter {
    public static void main(String[] args) {

        HashMap<String,Integer> map= new HashMap<>();
        String sentence="java git java oop java git python";
        String[] words=sentence.split(" ");
        for(String word:words){
            if(map.containsKey(word)){
                map.put(word,map.get(word)+1);

            }else{
                map.put(word,1);
            }

        }
        System.out.println(map);


    }
}
