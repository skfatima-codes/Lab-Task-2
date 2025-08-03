
class CuddlyToy {
    private String name;
    private String size;
    private String color;

    // Default constructor
    public CuddlyToy() {
        name = "Unknown";
        size = "Medium";
        color = "White";
    }

   
    public CuddlyToy(String name, String size, String color) {
        this.name = name;
        this.size = size;
        this.color = color;
    }

    public void setName(String n) {
        name = n;
    }

    public void setSize(String s) {
        size = s;
    }

    public void setColor(String c) {
        color = c;
    }

    public String getName() {
        return name;
    }

    public String getSize() {
        return size;
    }

    public String getColor() {
        return color;
    }

    public void showInfo() {
        System.out.println("Name: " + name);
        System.out.println("Size: " + size);
        System.out.println("Color: " + color);
    }
}

// Intermediate Class - Teddy
class Teddy extends CuddlyToy {
    public Teddy() {
        super();
    }

    public Teddy(String name, String size, String color) {
        super(name, size, color);
    }

    public void makeSound() {
        System.out.println("Teddy growls: Grrr!");
    }

    public void hug() {
        System.out.println("Teddy gives a  hug.");
    }
}

// Engineer (Blue Teddy)
class Engineer extends Teddy {
    public Engineer() {
        super();
    }

    public Engineer(String name, String size, String color) {
        super(name, size, color);
    }

    public void buildRobot() {
        System.out.println("Engineer builds a intellectual robot.");
    }

    public void writeCode() {
        System.out.println("Engineer is writing a complicated Java code.");
    }
}

//  Gardener (Red Teddy)
class Gardener extends Teddy {
    public Gardener() {
        super();
    }

    public Gardener(String name, String size, String color) {
        super(name, size, color);
    }

    public void plantFlowers() {
        System.out.println("Gardener plants colorful and adorable flowers.");
    }

    public void waterPlants() {
        System.out.println("Gardener waters the plants in solace manner");
    }
}

// (Intermediate Class ) Bunny
class Bunny extends CuddlyToy {
    public Bunny() {
        super();
    }

    public Bunny(String name, String size, String color) {
        super(name, size, color);
    }

    public void jumpAround() {
        System.out.println("Bunny jumps around delightfully.");
    }

    public void blinkEars() {
        System.out.println("Bunny blinks its ears sarcastically.");
    }
}

// (Subclass ) Clown (White Bunny)
class Clown extends Bunny {
    public Clown() {
        super();
    }

    public Clown(String name, String size, String color) {
        super(name, size, color);
    }

    public void tellJoke() {
        System.out.println("Clown tells a joke");
    }

    public void doMagic() {
        System.out.println("Clown performs a magic trick!\nEveryone shocked");
    }
}

//  BankManager (Black Bunny)
class BankManager extends Bunny {
    public BankManager() {
        super();
    }

    public BankManager(String name, String size, String color) {
        super(name, size, color);
    }

    public void openAccount() {
        System.out.println("BankManager opens a savings account for protection.");
    }

    public void printBalance() {
        System.out.println("BankManager prints the toy's balance slip in funny manner.");
    }
}
