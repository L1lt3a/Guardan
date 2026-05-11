public class Main {

    public static void main(String[] args) {

        Cow cow = new Cow("Duke Francis Edward Hampton II of York");
        NPCs villager = new Villager("Mistress Soria the first of House Henhouse");
        NPCs cat = new Cat("King Lancelot Richard Arthur Lionel Warner IV of Farm Kingdom");
        Dog dog = new Dog("Knight Juste Thibault");
        ElephantSheep elephantSheep = new ElephantSheep("Lady Thumbelina");

                            
        cow.makeSound(); 
        
        villager.makeSound(); 

        dog.makeSound(); 

        cat.makeSound();

        dog.eat(); 
        dog.play(); 
        cow.milk();
        elephantSheep.clean(); 
    }
}