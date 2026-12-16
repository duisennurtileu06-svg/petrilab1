
public class PetriTests {

    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS " + name);
        } else {
            failed++;
            System.out.println("FAIL " + name);
        }
    }

    public static void main(String[] args) {

        // Normal tests
        Microbe m1 = new Microbe("Alex", "E.coli", 50, 2.0);

        check("Normal constructor", m1.getEnergy() == 50);
        check("Normal name", m1.getName().equals("Alex"));
        check("Normal species", m1.getSpecies().equals("E.coli"));

        // Boundary tests
        Microbe m2 = new Microbe("Zero", "Bacillus", 0, 0.5);

        check("Minimum energy", m2.getEnergy() == 0);
        check("Minimum size", m2.getSize() == 0.5);

        Microbe m3 = new Microbe("Max", "E.coli", 100, 10.0);

        check("Maximum energy", m3.getEnergy() == 100);
        check("Maximum size", m3.getSize() == 10.0);

        // Invalid input tests
        Microbe m4 = new Microbe("", "", 150, -2.0);

        check("Invalid name", m4.getName().equals("microbe"));
        check("Invalid species", m4.getSpecies().equals("unknown"));
        check("Invalid energy", m4.getEnergy() == 50);
        check("Invalid size", m4.getSize() == 1.0);

        check("Reject blank name", !m1.setName(" "));
        check("Reject invalid size", !m1.setSize(15.0));

        // Feeding test
        check("Eat food", m1.eat(20) && m1.getEnergy() == 70);

        // Division tests
        Microbe m5 = new Microbe("Parent", "E.coli", 90, 1.0);
        Microbe daughter = m5.divide();

        check("Division creates daughter", daughter != null);
        check("Parent energy after division", m5.getEnergy() == 45);
        check("Daughter generation",
                daughter != null && daughter.getGeneration() == 2);

        // PetriDish capacity tests
        PetriDish dish = new PetriDish("Test Dish", 3);

        check("Add microbe", dish.add(new Microbe("A", "E.coli")));
        check("Add second microbe", dish.add(new Microbe("B", "Bacillus")));
        check("Add third microbe", dish.add(new Microbe("C", "E.coli")));
        check("Reject when full", !dish.add(new Microbe("D", "Bacillus")));
        check("Correct count", dish.getCount() == 3);
        check("Invalid index", dish.get(-1) == null);

        // Empty dish tests
        PetriDish emptyDish = new PetriDish("Empty", 5);

        check("Empty average energy", emptyDish.averageEnergy() == 0.0);
        check("Empty strongest", emptyDish.strongest() == null);

        // Death and removal tests
        Microbe weak = new Microbe("Weak", "E.coli", 1, 10.0);
        PetriDish deathDish = new PetriDish("Death Test", 5);

        deathDish.add(weak);
        deathDish.tick();

        check("Microbe dies from metabolism", !weak.isAlive());

        deathDish.removeDead();

        check("Remove dead microbe", deathDish.getCount() == 0);

        // Final results
        System.out.println();
        System.out.println("======================");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
        System.out.println("======================");
    }
}
