public class Dog extends Animal {

    String dogFood;

    public Dog(String dogFood, String name) {
        super(name);
        this.dogFood = dogFood;
    }

    @Override
    void makeNoise() {
        System.out.println("Woof Woof Woof!");
    }

    @Override
    public void isAlive() {
        System.out.println("Dog is alive");
    }

    public String getDogFood() {
        return dogFood;
    }

}
