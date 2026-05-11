public class Dog extends FarmAnimal implements Pet {
    public Dog(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println("Your majesty, it appears the Duke rebels against you!");
    }

    @Override
    public void play() {
        System.out.println(getName() + " milks the Duke.");
    }

    public static void main(String[] args) {
        var dog = new Dog("Knight Juste Thibault");
        dog.makeSound();
    }


}
