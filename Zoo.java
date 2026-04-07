import java.util.*;

class Animal {
    String name;

    Animal(String name) {
        this.name = name;
    }

    public String toString() {
        return name;
    }
}

class Lion extends Animal {
    Lion(String name) {
        super(name);
    }
}

class Crane extends Animal {
    Crane(String name) {
        super(name);
    }
}

public class Zoo<T extends Animal> {

    public void transferAnimals(List<? extends T> source, List<? super T> destination) {
        for (T a : source) {
            destination.add(a);
        }
    }
}