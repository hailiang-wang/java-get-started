package day261016;
/**
 * https://liaoxuefeng.com/books/java/reflection/class/index.html
 */

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

// Dog 类 --> JVM Loader --> instance(Dog.class) of Class
// Dog 类的 元数据记录在 instance(Dog.class) 中
public class Dog implements Movementable {

    @Override
    public void run(int x, int y) {
        System.out.println("Dog run x = " + x + ", y = " + y);
    }

//    public void walk(int x, int y) {
//        System.out.println("Dog walk x = " + x + ", y = " + y);
//    }


    public static void main(String[] args) throws InstantiationException,
            IllegalAccessException,
            InvocationTargetException,
            NoSuchMethodException {
        System.out.println("Dog start");

        // JVM 为 Dog 类创建了一个 Class 实例 - Dog.class, 这个实例是
        // 一个静态属性，在这个属性中，保留了对这个 Dog 类包含的方法、字段等
        // 信息的介绍
        Class cls = Dog.class;
        Method[] methods = cls.getDeclaredMethods();

        // 普通模式下，进行编程
        // 创建类的实例，以及调用实例的方法的过程
//        Dog d = new Dog();
//        d.walk(1, 2);

        // 在我们学习了反射之后，还可以用反射的方法进行
        try {
            Dog d2 = (Dog) cls.newInstance();
            Method runMethod = cls.getMethod("walk", int.class, int.class);
            runMethod.invoke(d2, 5, 6);
        } catch (NoSuchMethodException e) {
//            e.printStackTrace();
            System.out.println("It's fine");

        }
        System.out.println("I am done.");
    }

}
