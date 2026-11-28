class LinkedList {
    private Node head;
    private Node tail;
    private int size;
    
    public LinkedList() {
        head = null;
        tail = null;
        size = 0;
    }

    public int get(int index) {
       System.out.println("from get");
       if (index < 0 || index >= size) {
        return -1;
       } 
       System.out.println("head.value = " + head.value);
       System.out.println("tail.value = " + tail.value);
       System.out.println("head.next.value = " + head.next.value);
       System.out.println("index= " + index);
       Node curr = head;
       for(int i = 0; i < index; i++) {
       System.out.println("curr.value = " + curr.value);
        curr = curr.next;
       System.out.println("curr.value = " + curr.value);
       }
       return curr.value;
    }

    public void insertHead(int val) {
        Node newNode = new Node();
        newNode.value = val;
        newNode.next = head;
        head = newNode;
        if (tail == null) {
            tail = newNode;
        }
        size++;
    }

    public void insertTail(int val) {
        Node newNode = new Node();
        newNode.value = val;
        // list is empty
        if (tail == null) {
            tail = newNode;
            head = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        System.out.println("from insert tail");
        System.out.println("head: " + head.value);
        System.out.println("tail: " + tail.value);
        size++;
    }

    public boolean remove(int index) {
        System.out.println("from remove");
       if (index < 0 || index >= size) {
        return false;
       }
       if (size == 1) {
        head = null;
        tail = null;
       } else if (index == 0) {
        head = head.next; 
       } else if (index == size - 1) {
        Node curr = head;
        for (int i = 0; i < index - 1; i++) {
            curr = curr.next; 
        }
        curr.next = curr.next.next;
        tail = curr;
       } else {
        Node curr = head;
        for (int i = 0; i < index - 1; i++) {
            curr = curr.next; 
        }
        curr.next = curr.next.next;
        }
        size--;
        return true; 
    }

    public ArrayList<Integer> getValues() {
        ArrayList<Integer> arr = new ArrayList<Integer>();
        Node curr = head;
        while(curr != null) {
            arr.add(curr.value);
            curr = curr.next;
        }
        return arr;
    }

    private class Node {
        private int value;
        private Node next;
    }
}
