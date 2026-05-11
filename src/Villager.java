public class Villager extends NPCs {
    public Villager(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println("Oh my word!");
    }
    
        public static void main(String[] args) {
        var chicken = new Villager("Mistress Soria the first of House Henhouse");
        chicken.makeSound();
}
}