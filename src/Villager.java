public class Chicken extends FarmAnimal {
    public Chicken(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println("Oh my word!");
    }
    
        public static void main(String[] args) {
        var chicken = new Chicken("Mistress Soria the first of House Henhouse");
        chicken.makeSound();
}
}