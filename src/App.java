public class App {
    public static void main(String[] args) throws Exception {
        Dog dog = new Dog("Pedegry", "Sariks");
        dog.makeNoise();
        dog.setName("Reksis");
        dog.setAge(5);
        dog.isAlive();
        System.out.println("Dog's name: " + dog.getName());
        System.out.println("Dog's age: " + dog.getAge());
        System.out.println("Dog's food: " + dog.getDogFood());

        Cat cat = new Cat();
        cat.makeNoise();
        cat.isAlive();
        System.out.println("Cat's name: " + cat.getName());
        System.out.println("Cat's age: " + cat.getAge());

        Animal dorgijs = new Dog("Pedegry", "Sariks");
        dorgijs.makeNoise();
    }
}
