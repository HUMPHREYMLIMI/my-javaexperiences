class Person {
    // TODO: declare private fields
    private String name;
    private int age;

    // TODO: getter for name
    public String getName() {
        return name;
    }

    // TODO: setter for name
    public void setName( String newName) {
        this.name  = newName;
    }

    // TODO: getter for age
    public int getAge() {
        return age ;
    }

    // TODO: setter for age (only allow positive age)
    public void setAge(int newAge) {
        if (newAge > 0) {
            this.age  = newAge;
        } else {
            System.out.println("Age must be positive!");
        }
    }
}