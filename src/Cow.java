public class Cow extends FarmAnimal implements Milkable {
    public Cow(String name) {
        super(name);
    }

@Override public void makeSound() {

System.out.println("I, " + this.getName() + "enact war on thou.");
}
    @Override
    public void milk() {
        System.out.println( "Oh no!");
    }

    public static void main(String[] args) {
        var cow = new Cow("Duke Francis Edward Hampton II of York");
        cow.makeSound();
    }

}