/**@author <Ketevan Khatiashvili>*/
package Homework9;

import java.util.HashMap;

public class PhoneBook {
    public static String findPhone(HashMap<String,String> phoneBook,String name){
        if(phoneBook.containsKey(name)){
            return phoneBook.get(name);
        }else{
            return "არ მოიძებნა";
        }

    }

    public static void main(String[] args) {

        HashMap<String, String> phoneBook = new HashMap<>();
        phoneBook.put("Keti","577070207");
        phoneBook.put("Nino","577340003");
        phoneBook.put("Levani","568990011");
        phoneBook.put("Manana","599221122");

        System.out.println(findPhone(phoneBook,"Keti"));
        System.out.println(findPhone(phoneBook,"Ani"));

        for(String name :phoneBook.keySet()){
            System.out.println(name+"-" + phoneBook.get(name));
        }




    }

}