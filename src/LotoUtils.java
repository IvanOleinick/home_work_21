import java.util.Arrays;
import java.util.Random;

public class LotoUtils {

    static void displayShuffledArray(int[] ar) {
        new Random().ints(0, ar.length).distinct().limit(ar.length).map(i -> ar[i]).forEach(System.out::print);
    }

    static void sportLoto(int min, int max, int numberDigits) {
        new Random()
                .ints(min, max + 1)
                .distinct()
                .limit(numberDigits)
                .forEach(System.out::println);
    }
}