import java.util.ArrayList;
import java.util.Collections;

/**
 * Converting an array to an array list.
 * 
 * @version 1.0, 10/02/2025
 * @author Anna McFerrin
 */

public class CollectionUtils {
    
    public static ArrayList<Double> arrayToList(double[] array) {
        ArrayList<Double> list = new ArrayList<>();
        for (double val : array) {
            list.add(val);
        }
        return list;
    }

    public static ArrayList<String> arrayToList(String[] array) {
        ArrayList<String> list = new ArrayList<>();
        for (String val : array) {
            list.add(val);
        }
        return list;
    }
}