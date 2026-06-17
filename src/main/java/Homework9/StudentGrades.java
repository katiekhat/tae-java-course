/**@author <Ketevan Khatiashvili>*/
package Homework9;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StudentGrades {
    static Map<String, List<Integer>> students = new HashMap<>();
    public static void main(String[] args) {

        List<Integer> annaGrades = new ArrayList<>();
        annaGrades.add(85);
        annaGrades.add(92);
        annaGrades.add(78);
        annaGrades.add(90);
        students.put("Anna", annaGrades);

        List<Integer> bekaGrades = new ArrayList<>();
        bekaGrades.add(70);
        bekaGrades.add(65);
        bekaGrades.add(80);
        bekaGrades.add(75);
        students.put("Beka", bekaGrades);

        List<Integer> ketiGrades = new ArrayList<>();
        ketiGrades.add(95);
        ketiGrades.add(98);
        ketiGrades.add(92);
        ketiGrades.add(100);
        students.put("Keti", ketiGrades);

        for(String name:students.keySet()){
            System.out.println(name+": "+students.get(name)+ " avg= "+averageFor(name));
        }
    }

    public static double averageFor(String name){
        List<Integer> grades=students.get(name);
        int sum=0;
        for (int grade: grades){
            sum+=grade;
        }

        return (double) sum/grades.size();

    }



}