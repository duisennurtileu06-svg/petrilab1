
# Petri Lab: Grow Your First Colony

## 1. About the Program

This project simulates a small colony of microbes in a Petri dish.
Each microbe has a name, species, energy, size, and generation.
Microbes lose energy through metabolism and can eat food to restore energy.
When a microbe has enough energy, it can divide and create a daughter microbe.
The simulation also tracks dead microbes and provides colony statistics.

## 2. How to Compile and Run

Make sure Java 17 or newer is installed.

Compile the project:

```bash
javac -d out src/*.java
```

Run the simulation:

```bash
java -cp out Main
```

Run the tests:

```bash
java -cp out PetriTests
```

## 3. Screenshots

### Main Program
![Main program output](screenshots/main.png)

### PetriTests
![Test results](screenshots/tests.png)

### UML Class Diagram
![UML diagram](docs/classes.png)

## 4. OOP Questions

### Why are there no setters for species, energy, and generation?

Species is final because a microbe should keep its original species.
Energy changes only through methods such as eat(), live(), and divide().
Generation changes only when a microbe divides.
This protects the object's data from incorrect changes.

### Why does tick() save the original count before division?

The original count ensures that only microbes present at the beginning of the tick can live and divide during that tick.
New daughter microbes are not processed until the next tick.
This makes the simulation predictable.

### Describe one bug you found and fixed.

During testing, I checked invalid input values.
I made sure that invalid energy and size values are replaced with default values.
I also checked that dead microbes are removed correctly from the Petri dish.

## 5. AI Use Disclosure

AI was used to help understand the assignment requirements, explain Java concepts, and review the code.
```
