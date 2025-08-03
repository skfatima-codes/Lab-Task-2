public class Main {
    public static void main(String[] args) {
        // Blue Teddy (Engineer) 
        Engineer e = new Engineer("BearRobot", "Large", "Blue");
        e.showInfo();
        e.makeSound();
        e.hug();
        e.buildRobot();
        e.writeCode();

        System.out.println("\n---\n");

        // White Bunny -> Clown
        Clown c = new Clown("Nincompoop", "Small", "White");
        c.showInfo();
        c.jumpAround();
        c.blinkEars();
        c.tellJoke();
        c.doMagic();
    }
}