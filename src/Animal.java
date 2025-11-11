public class Animal extends Organismi {

    private String name;
    private int age;

    public Animal() {
    }

    public Animal(String name) {
        this.name = name;
    }

    void makeNoise() {
        System.out.println("RukRukRuk!");
    }

    void dzivnieksEd() {
        System.out.println("Dzivnieks ēd");
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

}
