package renatius;


import java.util.ArrayList;

public class Imitation {
    public static void main(String[] args) throws InterruptedException {
        Factory factory = new Factory();
        Thread tFactory = new Thread(factory, "FactoryThread");
        Factory.Faction faction = new Factory.Faction("World", new ArrayList<>());
        Thread tWorld = new Thread(faction, "WorldThread");
        Factory.Faction faction2 = new Factory.Faction("Wednesday", new ArrayList<>());
        Thread tWednesday = new Thread(faction2, "WednesdayThread");

        tWorld.start();
        tWednesday.start();
        tFactory.start();

        tFactory.join();
        tWorld.join();
        tWednesday.join();


        int worldCount = faction.populationOfArmy();
        int wednesdayCount = faction2.populationOfArmy();
        if (worldCount > wednesdayCount) {System.out.println("Победитель фракция World : " + worldCount + " роботов");}
        else {System.out.println("Победитель фракция Wednesday : " + wednesdayCount + " роботов");}
    }
}
