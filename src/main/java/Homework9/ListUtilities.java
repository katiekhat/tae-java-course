/**@author <Ketevan Khatiashvili>*/
package Homework9;

import java.util.ArrayList;
import java.util.List;

public class ListUtilities {
    public static <T> void printList(List<T> list){
        for (T i:list){
            System.out.println(i);
        }

    }
    public static <T> T getFirst(List<T> list){

        return list.get(0);
    }

    public static void main(String[] args) {
        List<String> stringList=new ArrayList<>();
        stringList.add("Keti");
        stringList.add("Mari");
        stringList.add("Tamari");


        List<Integer> intList=new ArrayList<>();
        intList.add(0);
        intList.add(100);
        intList.add(24);
        intList.add(65);

        System.out.println("String list: ");
        printList(stringList);
        System.out.println("Integer list: ");
        printList(intList);

        System.out.println("First in stringList: " +getFirst(stringList));
        System.out.println("First in intList: " +getFirst(intList));




    }
}
