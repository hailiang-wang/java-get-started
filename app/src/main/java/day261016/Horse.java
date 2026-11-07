package day261016;

public class Horse implements Movementable {

    @Override
    public void run(int x, int y) {
        System.out.println("Horse run x = " + x + ", y = " + y);
    }
}
