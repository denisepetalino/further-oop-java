package lists;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import java.util.Iterator;

public class GenericLinkedListRecordTest extends AbstractIntListTest {
    @Override
    protected IntList createList(){
        //return a GenIntListWrapper object
        //that wraps around a GenericArrayList object
        return new GenIntListWrapper(new GenericLinkedListRecord<Integer>());
    }

    @Test
    public void testAppendOrder(){
        GenericLinkedListRecord<Integer> list = new GenericLinkedListRecord<>();

        list.append(1);
        list.append(2);
        list.append(3);

        Iterator<Integer> iterator = list.iterator();

        assertEquals(1, iterator.next());
        assertEquals(2, iterator.next());
        assertEquals(3, iterator.next());
    }
}