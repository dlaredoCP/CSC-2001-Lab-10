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

  /** */
  public V getItem(K key){
    return lookInNode(key, table[key.hashCode()%table.length]);
  }

  /** */
  public V lookInNode(K key, HashNode<K, V> lst){
    switch (lst){
      case null:
        throw new IllegalArgumentException("what you're looking for is not there");
      case HashNode<K, V>(K k, V v, HashNode<K, V> rest):
        if (k.equals(key)){
          return v;
        }
        lookInNode(key, rest);
    }
    throw new IllegalArgumentException();
  }

  /** Accepts a key and value, and inserts them into the hash table */
  public void setItem(K key, V value){
    if (size+1/table.length>=1){
      resize();
    }
    table[key.hashCode()% table.length] = insertInNode(table[key.hashCode()% table.length], key, value);
  }

  public HashNode<K,V> insertInNode(HashNode<K,V> chain, K key, V value){
      return switch (chain) {
          case null -> new HashNode<>(key, value, null);
          case HashNode<K, V>(K k, V v, HashNode<K, V> r) -> insertInNode(r, key, value);
      };
  }

  @SuppressWarnings("unchecked")
  public void resize() {
    HashNode<K,V>[] newTable = new HashNode[table.length];
    for (int a=0; a<table.length; a++){
      for (HashNode<K,V> item=table[a]; item!=null; item=item.rest()){
        int newLoc = item.key().hashCode()% newTable.length;
        newTable[newLoc] = insertInNode(newTable[newLoc], item.key(), item.value());
      }
    }
    table=newTable;
  }

  public void removeItem(K key) {

  }

  public boolean contains(K key) {
    return false;
  }

  public int size() {
    return 0;
  }

  public HashNode<K, V> entries() {
    return null;
  }
}
