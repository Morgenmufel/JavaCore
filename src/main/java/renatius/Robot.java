package renatius;

public class Robot {

    private String head;

    private String torso;

    private String hand;

    private String feet;

    public Robot(String head, String torso, String hand, String feet) {
        this.head = head;
        this.torso = torso;
        this.hand = hand;
        this.feet = feet;
    }

    public String getHead() {
        return head;
    }

    public void setHead(String head) {
        this.head = head;
    }

    public String getTorso() {
        return torso;
    }

    public void setTorso(String torso) {
        this.torso = torso;
    }

    public String getHand() {
        return hand;
    }

    public void setHand(String hand) {
        this.hand = hand;
    }

    public String getFeet() {
        return feet;
    }

    public void setFeet(String feet) {
        this.feet = feet;
    }

    public void doSomething() {
        System.out.println("I am ready to take over the world!");
    }
}
