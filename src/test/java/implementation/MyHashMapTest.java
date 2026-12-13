import implementation.MyHashMap;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class MyHashMapTest {

    @Test
    void shouldInsertNewKey(){
        MyHashMap<Integer, String> map = new MyHashMap<>();

        assertNull(map.put(1, "A"));
        assertEquals(1, map.getSize());
    }

    @Test
    void shouldUpdateExistingKey(){
        MyHashMap<Integer, String> map = new MyHashMap<>();

        map.put(1, "A");
        assertEquals(1, map.getSize());
        assertEquals("A", map.put(1, "B"));
        assertEquals(1, map.getSize());
    }
}
