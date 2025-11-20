package lists;


import java.util.Iterator;

public class OddRange implements Iterable<Integer> {
    private final int start;
    private final int end;

    public OddRange(int start, int end) {
        this.start = start;
        this.end = end;
    }

    @Override
    public Iterator<Integer> iterator() {
        return new OddRangeIterator(start, end);
    }

    private static class OddRangeIterator implements Iterator<Integer> {
        private int current;
        private final int end;

        public OddRangeIterator(int start, int end) {
            this.end = end;
            if (start % 2 == 0){
                current = start+1;
            }
            else{
                current = start;
            }
        }

        @Override
        public boolean hasNext() {
            // implement this properly
            return current < end;
        }

        @Override
        public Integer next() {
            int value = current;
            current += 2;
            return value;
        }
    }

    public static void main(String[] args) {
        OddRange range = new OddRange(-6, 5);
        for (int num : range) {
            System.out.println(num);
        }
    }
}
