package OOPs.inheritance;

public class AnimalApp {
    public static void main(String[] args) {
        Fish fish = new Fish("Nemos");
        fish.name = "Nemo";
        fish.sayHello();

        String species = fish.getSpecies();
        System.out.println(species);
        System.out.println(fish.isShasimiable);
    }
}
