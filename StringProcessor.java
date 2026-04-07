import java.util.*;
import java.util.function.*;

public class StringProcessor {

    public static void processStrings(List<String> list,
                                      Predicate<String> predicate,
                                      Function<String, String> function,
                                      Consumer<String> consumer) {

        for (String s : list) {
            if (predicate.test(s)) {
                String result = function.apply(s);
                consumer.accept(result);
            }
        }
    }

    public static void main(String[] args) {

        List<String> list = Arrays.asList("програмчлал", "код", "java");

        Predicate<String> p = s -> s.length() > 5;

        Function<String, String> f =
                s -> new StringBuilder(s).reverse().toString();

        Consumer<String> c =
                s -> System.out.println("ГАРШИЛ: " + s.toUpperCase());

        processStrings(list, p, f, c);
    }
}
