/**@author <Ketevan Khatiashvili>*/
package Homework9;

import java.util.ArrayList;
import java.util.List;

public class NumberStats {

    public static int findMax(List<Integer> list){
        int max=0;
        for(int num:list){
            if(num>max){
                max=num;
            }
        }
        return max;

    }
    public static int findMin(List<Integer> list){
        int min=0;
        for(int num:list){
            if (num<min){
                min=num;
            }
        }


        return min;
    }
    public static double average(ArrayList<Integer> list){
        int sum=0;
        for(int num:list){
            sum+=num;
        }
        int i = sum / list.size();
        return i;
    }

    public static void main(String[] args) {
        ArrayList<Integer> list= new ArrayList<>();
        list.add(5);
        list.add(900);
        list.add(-30);
        list.add(1234);


        System.out.println("max: "+findMax(list));
        System.out.println("min: "+findMin(list));
        System.out.println("average: "+average(list));


    }

}
