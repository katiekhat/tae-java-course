/**@author <Ketevan Khatiashvili>*/
package Homework9;

import java.util.HashSet;

public class UniqueNumbers {
    public static void main(String[] args) {
        int[] arr={1,2,3,2,4,1,5};
        HashSet<Integer> set=new HashSet<>();
        for (int num:arr){
            set.add(num);
        }
        System.out.println("Unique:"+set);
        System.out.println("Size: "+set.size());

        System.out.println("Contains 3? : "+set.contains(3));
        System.out.println("Contains 10? : "+set.contains(10));




    }
}
