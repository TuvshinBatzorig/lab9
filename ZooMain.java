import java.util.*;

public class ZooMain {
    public static void main(String[] args) {

        Zoo<Animal> zoo = new Zoo<>();

        List<Lion> source = new ArrayList<>();
        source.add(new Lion("Арслан"));

        List<Animal> destination = new ArrayList<>();
        destination.add(new Crane("Тогоруу"));

        zoo.transferAnimals(source, destination);

        for (Animal a : destination) {
            System.out.println(a);
        }
    }
}