import java.util.ArrayList;

public class HashTable {
    private int size=7;
    private Node[] dataMap;
    class Node{
        String key;
        int value;
        Node next;
        public Node(String Key,int value){
            this.key=key;
            this.value=value;
        }
    }
    public HashTable(){
        dataMap = new Node[size];
    }
    public int hash(String key){
        int hash = 0;
        char[] a = key.toCharArray();
        for(int i=0;i<a.length;i++){
            int asciivalue = a[i];
            hash = (hash + asciivalue * 23) % dataMap.length;
        }
        return hash;
    }
    public void set(String key,int value){
        int index = hash(key);
        Node newNode = new Node(key,value);
        if(dataMap[index]==null){
            dataMap[index]=newNode;
        } else {
            Node temp = dataMap[index];
            while(temp.next!=null){
                temp=temp.next;
            }
            temp.next = newNode;
        }
    }
    public int get(String key){
        int index = hash(key);
        Node temp = dataMap[index];
        while(temp!=null){
            if(temp.key==key) return temp.value;
            temp = temp.next;
        }
        return 0;
    }
    public ArrayList keys(){
        ArrayList<Node> list = new ArrayList<>();
        for(int i=0;i< dataMap.length;i++){
            Node temp = dataMap[i];
            while(temp!=null){
                list.add(temp);
                temp = temp.next;
            }
        }
        return list;
    }

}
