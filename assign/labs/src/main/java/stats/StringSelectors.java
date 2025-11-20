package stats;

import java.util.Comparator;

public class StringSelectors {
    // implement convenience methods for selecting strings
    public Selector<String> longestString() {
        Comparator<String> longestComparator = (s1, s2) -> {
            return Integer.compare(s1.length(), s2.length());
        };
        return new Selector<>(longestComparator);
    }

    public Selector<String> shortestString() {
        Comparator<String> shortestComparator = (s1, s2) -> {
            return Integer.compare(s2.length(), s1.length());
        };
        return new Selector<>(shortestComparator);
    }
}


