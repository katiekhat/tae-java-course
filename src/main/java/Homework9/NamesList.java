/**@author <Ketevan Khatiashvili>*/
package Homework9;

import java.util.ArrayList;

public class NamesList {
    public static void main(String[] args) {
        ArrayList<String> names= new ArrayList<>();
        names.add("Keti");
        names.add("Anna");
        names.add("Nino");
        names.add("Ia");
        names.add("Mariami");


        System.out.println("ზომა: " +names.size());
        System.out.println("პირველი ელემენტი: "+names.get(0));
        System.out.println("ბოლო ელემენტი: "+names.get(names.size()-1));

        names.remove(2);
        System.out.println(names.contains("Anna"));

        int i=0;

        for(String name:names){
            i++;
            if (i==1){
                System.out.println("First: "+name);
            }
            else if (i==2){
                System.out.println("Second: "+name);
            }
            else if (i==3){
                System.out.println("Third: "+name);
            } else if (i== names.size()) {

                System.out.println("Last: "+name);

            }
        }


    }
}
