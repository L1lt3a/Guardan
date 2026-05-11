public class Main {

    public static void main(String[] args) {

        Cow cow = new Cow("Duke Francis Edward Hampton II of York");
        FarmAnimal chicken = new Chicken("Mistress Soria the first of House Henhouse");
        FarmAnimal cat = new Cat("King Lancelot Richard Arthur Lionel Warner IV of Farm Kingdom");
        Dog dog = new Dog("Knight Juste Thibault");
        ElephantSheep elephantSheep = new ElephantSheep("Lady Thumbelina");

                            // *green pasted from slide
        cow.makeSound(); // Output: Moo! cow.eat(); // Output: Bessie is eating.
        
        chicken.makeSound(); // Output: Cluck! chicken.eat(); // Output: Clucky is eating.

        dog.makeSound(); // Output: Woof!

        cat.makeSound();

        dog.eat(); // Output: Rex is eating.
        dog.play(); // Output: Rex is playing fetch.
        cow.milk();
        elephantSheep.clean(); 
    }
}