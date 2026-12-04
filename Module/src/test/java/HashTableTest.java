import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HashTableTest {
    @Test
    @SuppressWarnings("unchecked")
    void testGetItem(){
        HashNode<Integer, String>[] table1 = new HashNode[]{new HashNode<>(4, "dog", null), new HashNode<>(7, "cat", null)};
        HashTable<Integer, String> ex1 = new HashTable<>(table1, 2);
        assertEquals("dog", ex1.getItem(4));
        assertEquals("cat", ex1.getItem(7));
        assertThrows(IllegalArgumentException.class, () -> ex1.getItem(5));
    }

    @Test
    @SuppressWarnings("unchecked")
    void testSetItem(){
        HashTable<Integer, String> ex1 = HashTable.emptyTable();
        ex1.setItem(3, "parrot");
        ex1.setItem(2, "hamster");
        ex1.setItem(6, "snake");
        assertEquals("parrot", ex1.getItem(3));
        assertEquals("snake", ex1.getItem(6));
    }

    @Test
    void testContains(){
        HashTable<Integer, String> ex1 = HashTable.emptyTable();
        ex1.setItem(3, "parrot");
        ex1.setItem(2, "hamster");
        ex1.setItem(6, "snake");
        assertTrue(ex1.contains(6));
    }

    @Test
    void testSize(){
        HashTable<Integer, String> ex1 = HashTable.emptyTable();
        ex1.setItem(3, "parrot");
        ex1.setItem(2, "hamster");
        ex1.setItem(6, "snake");
        assertEquals(3, ex1.size());
    }

    @Test
    void testRemoveItem(){
        HashTable<Integer, String> ex1 = HashTable.emptyTable();
        ex1.setItem(3, "parrot");
        ex1.setItem(2, "hamster");
        ex1.setItem(6, "snake");
        ex1.removeItem(6);
        assertThrows(IllegalArgumentException.class, () -> ex1.getItem(6));
        assertThrows(IllegalArgumentException.class, () -> ex1.removeItem(6));
    }

    @Test
    void testEntries(){
        HashTable<Integer, String> ex1 = HashTable.emptyTable();
        ex1.setItem(3, "parrot");
        ex1.setItem(2, "hamster");
        ex1.setItem(6, "snake");
        HashNode<Integer, String> chain = ex1.entries();
        assertEquals("parrot", chain.value());
    }
}