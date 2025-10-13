package renatius;

import java.util.List;
import java.util.Random;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;

public class Factory implements Runnable{
    private static BlockingQueue<String> components;
    private static int activeFactions;
    private static boolean isAlive = true;
    public static final Object monitor = new Object();
    private static boolean isDay = true;
    private static Random random;
    public Factory(){
        components = new ArrayBlockingQueue<>(15);
        random = new Random();
    }

    public BlockingQueue<String> getComponents() {
        return components;
    }

    public void setComponents(BlockingQueue<String> components) {
        this.components = components;
    }

    public void createComponent() {
        int rndCount = 1 + random.nextInt(10);
        int rndChoose;
        String component = null;
        for (int i = 0; i < rndCount; i++) {
            rndChoose = 1 + random.nextInt(4);
            switch (rndChoose){
                case 1:
                    component = "head";
                    break;
                    case 2:
                        component = "torso";
                        break;
                        case 3:
                            component = "feet";
                            break;
                            case 4:
                                component = "hand";
                                break;
            }
                components.offer(component);
        }
        activeFactions = 2;
    }

    @Override
    public void run() {
        isAlive = true;
        isDay = true;
        for (int day = 0; day < 100; day++){
            createComponent();
            synchronized (monitor){
                isDay = false;
                monitor.notifyAll();
                try{
                    while (activeFactions > 0 || !isDay) {

                        monitor.wait();
                    };
                }catch (InterruptedException e){
                    e.printStackTrace();
                }
            }
        }
        synchronized (monitor) {
            isDay = false;
            isAlive = false;
            monitor.notifyAll();
        }

    }



    public static class Faction implements Runnable, RightToWorldDomination{

        private String name;
        private ConcurrentHashMap<String, Integer> mapOfDetails;
        private List<Robot> army;

        public Faction(String name, List<Robot> army) {
            this.name = name;
            mapOfDetails = new ConcurrentHashMap<>(){{
                put("head", 0);
                put("torso", 0);
                put("feet", 0);
                put("hand", 0);
            }};
            this.army = army;
        }

        @Override
        public void run() {
            while(isAlive){
                synchronized (monitor){
                    while (isDay && isAlive) {
                        try {
                            monitor.wait();
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    }
                    if (!isAlive) break;
                    takeComponents();
                    if (activeFactions > 0) activeFactions--;
                    if (activeFactions == 0) {
                        isDay = true;
                        monitor.notifyAll();
                    }

                }
            }
            synchronized (monitor) {
                mapOfDetails.forEach((s, i)-> System.out.println(Thread.currentThread().getName() + "  " + s + " : " + i));
            }
            createRobots();
        }

        @Override
        public void takeComponents() {
            int rndCount = 1 + random.nextInt(5);
            String component;
            for (int i = 0; i < rndCount; i++) {
                component = components.poll();
                if (component == null){
                    break;
                }
                mapOfDetails.put(component, mapOfDetails.get(component) + 1);
            }
        }

        @Override
        public int populationOfArmy() {
            return army.size();
        }

        @Override
        public boolean createRobots() {
            while (mapOfDetails.get("head") >= 1 &&
                    mapOfDetails.get("torso") >= 1 &&
                    mapOfDetails.get("hand") >= 1 &&
                    mapOfDetails.get("feet") >= 1) {

                army.add(new Robot("head", "torso", "hand", "feet"));

                mapOfDetails.replace("head", mapOfDetails.get("head") - 1);
                mapOfDetails.replace("torso", mapOfDetails.get("torso") - 1);
                mapOfDetails.replace("hand", mapOfDetails.get("hand") - 1);
                mapOfDetails.replace("feet", mapOfDetails.get("feet") - 1);
            }
            return !army.isEmpty();
        }

    }


}
