package day261016;

public class Dog implements Movementable {
    @Override
    public void run(int x, int y) {
        System.out.println("Dog run x = " + x + ", y = " + y);
    }
}
