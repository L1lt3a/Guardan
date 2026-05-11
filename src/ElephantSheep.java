public class ElephantSheep extends FarmAnimal {
    public ElephantSheep(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println("rawr");
    }
    
        public static void main(String[] args) {
        var ElephantSheep = new ElephantSheep("Thumbelina");
        ElephantSheep.makeSound();
}
}
