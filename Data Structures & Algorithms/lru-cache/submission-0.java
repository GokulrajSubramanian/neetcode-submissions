class LRUCache {

    class Node{
        int key;
        int value;
        Node prev;
        Node next;

        Node(int key, int value){
            this.key=key;
            this.value=value;
        }
    }

    private Map<Integer,Node> map = new HashMap<>();
    private Node head;
    private Node tail;
    private int capacity;

    public LRUCache(int capacity) {
        this.capacity=capacity;
        head=new Node(0,0);
        tail=new Node(0,0);
        head.next=tail;
        tail.prev=head;
    }
    
    public int get(int key) {
        if(map.containsKey(key)){
            Node current = map.get(key);
            remove(current);
            insertAtHead(current);
            return current.value;
        }
        else{
            return -1;
        }
    }
    
    public void put(int key, int value) {
        if(map.containsKey(key)){
            Node current = map.get(key);
            current.value=value;
            remove(current);
            insertAtHead(current);
        }else{
            Node newNode = new Node(key, value);
            map.put(key,newNode);
            insertAtHead(newNode);
            if(map.size()>capacity){
                Node remove = tail.prev;
                remove(remove);
                map.remove(remove.key);
            }
        }
    }

    public void remove(Node node){
        Node prev = node.prev;
        Node next = node.next;

        prev.next=node.next;
        next.prev=prev;
    }

    public void insertAtHead(Node node){
        Node next = head.next;

        node.prev=head;
        node.next=next;

        next.prev=node;
        head.next=node;
    }
}
