public class HashTable<K, V> implements MyMap<K, V> {
  private HashNode<K, V>[] table;
  private int size;

  public HashTable(HashNode<K, V>[] table, int size) {
    this.table = table;
    this.size = size;
  }

  @SuppressWarnings("unchecked")
  public static <K, V> HashTable<K, V> emptyTable(){
    return new HashTable<>(new HashNode[2], 0);
  }

  /** Accepts a key and returns the value from the HashTable associated with that that key */
  public V getItem(K key){
    return lookInNode(key, table[key.hashCode()%table.length]);
  }

  /** getItem helper */
  /** Accepts a key and a HashNode; returns the value from the HashNode
   * associated with that that key */
  public V lookInNode(K key, HashNode<K, V> lst){
    switch (lst){
      case null:
        throw new IllegalArgumentException("The item is not in the HashTable");
      case HashNode<K, V>(K k, V v, HashNode<K, V> rest):
        if (k.equals(key)){
          return v;
        }
        return lookInNode(key, rest);
    }
  }

  /** Accepts a key and value, and inserts them into the hash table */
  public void setItem(K key, V value){
    if ((size + 1) >= table.length){
      resize();
    }
    if (!contains(key)){
      size++;
    }
    table[key.hashCode()% table.length] = insertInNode(table[key.hashCode()% table.length], key, value);
  }

  /** setItem helper */
  /** Accepts a HashNode, key, and a value; returns a new HashNode that has the value inserted
   * into the inputted HashNode */
  public HashNode<K,V> insertInNode(HashNode<K,V> chain, K key, V value){
      switch (chain) {
        case null:
          return new HashNode<>(key, value, null);
        case HashNode<K, V>(K k, V v, HashNode<K, V> r):
          if (k.equals(key)){
            return new HashNode<>(k, value, r);
          } else {
            return new HashNode<>(k, v, insertInNode(r, key, value));
          }
      }
  }

  /** Resizes the current array; doubles capacity and copies everything back in */
  @SuppressWarnings("unchecked")
  public void resize() {
    HashNode<K,V>[] newTable = new HashNode[table.length*2];
    for (int a=0; a<table.length; a++){
      for (HashNode<K,V> item=table[a]; item!=null; item=item.rest()){
        int newLoc = item.key().hashCode()% newTable.length;
        newTable[newLoc] = insertInNode(newTable[newLoc], item.key(), item.value());
      }
    }
    table=newTable;
  }

  /** Accepts a key and deletes the value in the HashTable associated with that key */
  public void removeItem(K key) {
    table[key.hashCode()%table.length] = deleteInNode(table[key.hashCode()%table.length],key);
    size--;
  }

  /** removeItem helper */
  /** Accepts a key and a HashNode; returns a HashNode which is the same as the inputted HashNode,
   * but with the value associated with the key deleted from it*/
  public HashNode<K,V> deleteInNode(HashNode<K,V> chain, K key){
    switch (chain) {
      case null:
        throw new IllegalArgumentException("There's no value with that key to remove");
      case HashNode<K, V>(K k, V v, HashNode<K, V> r):
        if (k.equals(key)){
          return r;
        }
        return new HashNode<>(k, v, deleteInNode(r, key));
    }
  }

  /** Accepts a key and returns true if the value associated with that key is in the HashTable */
  public boolean contains(K key) {
    return lookFor(table[key.hashCode()%table.length], key);
  }

  /** contains helper */
  /** Accepts a key, and a HashNode; returns true if the value associated with that key is in the HashTable */
  public boolean lookFor(HashNode<K,V> chain, K key){
    switch (chain){
      case null:
        return false;
      case HashNode<K, V>(K k, V v, HashNode<K, V> r):
        if (k.equals(key)){
          return true;
        }
        return lookFor(r, key);
    }
  }

  /** Returns the size instance variable */
  public int size() {
    return size;
  }

  /** Returns a linked list of all the entries in the hash table */
  public HashNode<K, V> entries() {
    HashNode<K,V> chain = null;
    for (int a=0; a<table.length; a++){
      for (HashNode<K,V> item=table[a]; item!=null; item=item.rest()){
        if (chain==null){
          chain = new HashNode<>(item.key(), item.value(), null);
        } else {
          chain = new HashNode<>(item.key(), item.value(), chain);
        }
      }
    }
    return chain;
  }

  static void main() {
    HashTable<Integer, String> table = HashTable.emptyTable();
    table.setItem(1, "hello");
    table.setItem(1, "world");
    IO.println(table.getItem(1));
  }
}
