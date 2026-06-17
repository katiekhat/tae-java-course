/**@author <Ketevan Khatiashvili>*/
package Homework9;
class Box<T>{
    private T value;
    public Box(T value){
        this.value=value;
    }
    public T get(){
        return value;
    }
    public void set(T value){
        this.value=value;
    }

}
public class GenericBox {
    public static void main(String[] args) {
        Box<String> stringBox=new Box<>("Hello");
        Box<Integer> intBox=new Box<>(42);
        Box<Double> doubleBox=new Box<>(3.14);

        System.out.println("String box: "+ stringBox.get());
        System.out.println("Integer box: "+ intBox.get());
        System.out.println("Double box: "+ doubleBox.get());


    }

}
