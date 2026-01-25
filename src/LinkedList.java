// Use the Linked List data structure when have the major
// need of adding and removing in the front of the linked list.



public class LinkedList {               //TIME COMPLEXITY = ts
    private Node head;
    private Node tail;
    private int length;
    class Node{
        int value;
        Node next;
        Node(int value){
            this.value=value;
        }
    }
    public LinkedList(){ }
    public LinkedList(int value){
        Node newNode = new Node(value);
        head = newNode;
        tail = newNode;
        length=1;
    }
    public int gethead(){
        return head.value;
    }
    public int gettail(){
        return tail.value;
    }
    public int getLength(){
        return length;
    }
    public void printlist(){                    // ts = O(n)
        Node temp = head;
        while(temp!=null){
            System.out.println(temp.value);
            temp=temp.next;
        }
    }
    public void append(int value){              // ts = O(n)
        Node newNode = new Node(value);
        if(length==0){
            head=newNode;
            tail=newNode;
            length++;
        }else{
            tail.next=newNode;
            tail=newNode;
            length++;
        }
    }
    public Node removeLast() {                  // ts = O(n)
        Node prev = head;
        Node temp=head.next;
        if(length==0){
            return null;
        } else if(length==1){
            head=null;
            tail=null;
            length--;
        } else {
           for(int i=1;i<length-1;i++){
               prev=prev.next;
               temp=prev.next;
           }
           tail=prev;
           prev.next=null;
        }
        return temp;
    }
    public void prepend(int value){                         // ts = O(1)
        Node newNode = new Node(value);
        if(length==0){
            head=newNode;
            tail=newNode;
            length++;
        }else{
            newNode.next=head;
            head=newNode;
            length++;
        }
    }
    public Node removeFirst(){                              // ts = O(1)
        Node temp=head;
        if(length==0)return null;
        else if (length==1) {
            head=null;
            tail=null;
            length--;
        }else {
            head=head.next;
            temp.next=null;
            length--;
        }
        return temp;
    }
    public Node get(int index){                             // ts = O(n)
        Node temp=head;
        if(index<0||index>=length){
            return null;
        }else{
            for(int i=0;i<index;i++){
                temp=temp.next;
            }
        }
        return temp;
    }
    public boolean set(int index,int value){                // ts = O(n)
        Node temp = get(index);
        if(temp!=null){
            temp.value=value;
            return true;
        }
        return false;
    }
    public boolean insert(int index,int value){             // ts = O(n)
        if(index<0 || index>length){
            return false;
        } else if (index==0) {
            prepend(value);
        } else if (index==length) {
            append(value);
        } else {
            Node newNode = new Node(value);
            Node pre=get(index-1);
            Node temp=pre.next;
            newNode.next=temp;
            pre.next=newNode;
            length++;
        }
        return true;
    }
    public Node remove(int index){                          // ts = O(n)

        if(index<0 || index>=length){
            return null;
        } else if (index==0) {
            return removeFirst();
        } else if (index==length-1) {
            return removeLast();
        } else {
            Node pre=get(index-1);
            Node temp=pre.next;
            pre.next=temp.next;
            temp.next=null;
            return temp;
        }
    }
    public void reverse(){                                  // ts = O(n)
        Node before=head;
        Node temp=head;
        Node after=head.next;
        head.next=null;
        head=tail;
        tail=temp;
        for(int i=1;i<length;i++){
            temp=after;
            after=after.next;
            temp.next=before;
            before=temp;
        }

    }
    public Node middleNode(){
        Node slow = head;
        Node fast = head;
        while(fast!=null && fast.next!=null){
            fast=fast.next.next;
            slow=slow.next;
        }
        return slow;
    }

    public boolean hasLoop(){
        Node slow=head;
        Node fast=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
            if(fast==slow){
                return true;
            }
        }
        return false;
    }
    public Node findKthindexend(int index){
       Node slow=head;
       Node fast=head;
       for(int i=1;i<=index;i++){
           fast=fast.next;
           if(fast==null){
                return null;
           }
       }
       while(fast!=null){
           slow=slow.next;
           fast=fast.next;
       }
       return slow;
    }
    public void removeDuplicates(){
        Node check ;
        Node prev ;
        Node temp ;
        for(int i=0;i<length-1;i++){
            check=get(i);
            for(int j=i+1;j<length;j++){
                prev=get(j-1);
                temp=get(j);
                if(check.value==temp.value){
                    if(j==length-1){
                        tail=prev;
                        tail.next=null;
                        length--;
                    } else {
                        prev.next=temp.next;
                        temp.next=null;
                        length--;
                    }
                }
            }
        }
    }
    public int binaryToDecimal(){
        int num = 0;
        Node temp;
        for(int i=0;i<length;i++){
            temp=get(i);
            num=num*2+temp.value;
        }
        return num;
    }
    public void reverseBetween(int m, int n) {
        if(length == 0){
            return ;
        }
        Node dummy = new Node(0);
        dummy.next = head;
        Node prev = dummy;
        Node current = prev.next;
        Node moveTo ;
        for(int i=0;i<length;i++){
            if(i>=m && i<n){
                moveTo = current.next;
                current.next = moveTo.next;
                moveTo.next = current;
                prev.next = moveTo;
            } else if(i<m){
                prev = prev.next;
                current = current.next;
            }
        }
        head = dummy.next;
        dummy.next = null;
    }
}
