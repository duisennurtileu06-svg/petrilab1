
public class Main {
    public static void main(String[] args) {

        PetriDish dish = new PetriDish("Petri Lab", 20);

        Microbe m1 = new Microbe("Nurtileu", "E.coli", 90, 2.0);
        Microbe m2 = new Microbe("Bob", "E.coli", 85, 1.5);
        Microbe m3 = new Microbe("Alice", "Bacillus", 70, 1.0);
        Microbe m4 = new Microbe("Tom", "Bacillus", 60, 2.0);
        Microbe m5 = new Microbe("Tiny", "E.coli", 50, 0.5);
        Microbe m6 = new Microbe("Fragile", "Bacillus", 0, 10.0);
        Microbe invalid = new Microbe("", "E.coli", 500, -3);

        System.out.println("Invalid input:");
        System.out.println(invalid);

        dish.add(m1);
        dish.add(m2);
        dish.add(m3);
        dish.add(m4);
        dish.add(m5);
        dish.add(m6);

        for (int i = 1; i <= 8; i++) {

            if (i == 1 || i == 2) {
                dish.feedAll(15);
}

            dish.tick();

            System.out.println();
            dish.printReport();

            dish.removeDead();
        }

        System.out.println();
        System.out.println(dish);

        System.out.println("Strongest: " + dish.strongest());
        System.out.println("Average energy: " + dish.averageEnergy());
    }
}
