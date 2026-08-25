package CountOccurrences_FlatmapHere;

import java.util.Collection;

public class CountOccurrencesTest {

    public static int countNoStreams(Collection<Collection<String>> c, String str) {
        int counter = 0;
        for (Collection<String> collection : c){
            for (String element : collection){
                if (element.equalsIgnoreCase(str)){
                    ++counter;
                }
            }
        }
        return counter;
    }

    public static int countStreams(Collection<Collection<String>> collection, String str){
        int counter = 0;
        return (int) collection.stream()
                .flatMap(Collection::stream)
                .filter(string -> string.equalsIgnoreCase(str))
                .count();
    }

    static void main() {

    }
}
