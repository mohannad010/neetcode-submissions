class Deque {
    private LinkedList<Integer> list;

    public Deque() {
       list = new LinkedList<Integer>(); 
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }

    public void append(int value) {
        list.addLast(value);
    }

    public void appendleft(int value) {
       list.addFirst(value); 
    }

    public int pop() {
        if(isEmpty()){
            return -1;
        }
       return list.removeLast();
    }

    public int popleft() {
        if(isEmpty()) {
            return -1;
        }
       return list.removeFirst(); 
    }
}
