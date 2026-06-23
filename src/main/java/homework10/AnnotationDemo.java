/** @author <Ketevan Khatiashvili> */
package homework10;
import java.lang.reflect.Method;

public class AnnotationDemo {
    @Author(name = "Ketevan")
    public void methodOne() {
        System.out.println("Method One");
    }
    @Author(name = "Katie")
    public void methodTwo() {
        System.out.println("Method Two");
    }

    public static void main(String[] args) {
        Method[] methods=AnnotationDemo.class.getDeclaredMethods();
        for(Method method: methods){
            if (method.isAnnotationPresent(Author.class)){
                System.out.println(method.getAnnotation(Author.class).name()
                        +" "+ method.getAnnotation(Author.class).date());
            }
        }
    }
}
