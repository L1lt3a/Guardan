public abstract class NPCs {

    public NPCs(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void eat() {
        System.out.println(name + " is eating.");
    }

    public void clean() {
        System.out.println(name + " cleans the mess.");
    }    

    public abstract void makeSound();


}