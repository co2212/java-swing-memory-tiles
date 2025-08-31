import java.util.ArrayList;
import java.util.Random;

public class RandNoDupe {
    public static int[] generateUniqueNumbers(int count, int min, int max) {
        Random r = new Random();
        int[] generated = new int[count];
        ArrayList<Integer> range = new ArrayList<>();

        for (int i = min; i <= max; i++) {
            range.add(i);
        }

        for (int i = 0; i < generated.length; i++) {
            generated[i] = range.remove(r.nextInt(range.size()));
        }

        return generated;
    }
}
