public class Cat extends FarmAnimal {
    public Cat(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println("Nah");
    }
    
        public static void main(String[] args) {
        var cat = new Cat("King Lancelot Richard Arthur Lionel Warner IV of Farm Kingdom");
        cat.makeSound();
}
}