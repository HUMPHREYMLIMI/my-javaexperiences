class Car {
    private String model;
    private int speed;

    // TODO: getter and setter for model
    public String  getModel() { return model; }
    public void setModel(String newModel) { this.model = newModel; }

    // TODO: getter and setter for speed
    public int   getSpeed() { return speed; }
    public void setSpeed(int newSpeed) {
        if (newSpeed >= 0) {
           this.speed = newSpeed;
        } else {
            System.out.println("Speed cannot be negative!");
        }
    }
}