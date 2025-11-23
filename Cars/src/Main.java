

public class Main {
    public static void main(String[] args) {
        Car c = new Car();
        c.setModel("Toyota");
        c.setSpeed(80);

        // Try invalid value
        c.setSpeed(-50);

        System.out.println(c.getModel() + " is moving at " + c.getSpeed() + " km/h");
    }
}