public class LinkedList<T> {
    private Node<T> head;
    private int size;
    
    public LinkedList() {
        this.head = null;
        this.size = 0;
    }
    
    public Node<T> getHead() {
        return head;
    }
    public int getSize() {
        return size;
    }
    public void setSize(int size) {
        this.size = size;
    }

    public void addElement(T data) {
        Node<T> newNode = new Node<>(data);
        if (this.head == null) {
            this.head = newNode;
        } else {
            Node<T> actualNode = head;
            while (actualNode.getNext() != null) {
                actualNode = actualNode.getNext();
            }
            actualNode.setNext(newNode);
        }
        this.size++;
        
    }
    
    
    public T getElement(int index) {
        if (index < 0 || index >= size) {
            return null;
        }
        Node<T> actualNode = head;
        for (int i = 0; i < index; i++) {
            actualNode = actualNode.getNext();
        }
        return actualNode.getData();
    }
    
    
    public boolean removeElement(T data) {
        if (this.head == null) {
            return false;
        }
        if(this.head.getData().equals(data)) {
            this.head = head.getNext();
            this.size--;
            return true;
        }
        Node<T> actualNode = head;
        while (actualNode.getNext() != null) {
            if(actualNode.getNext().getData().equals(data)) {
                actualNode.setNext(actualNode.getNext().getNext());
                this.size--;
                return true;
            }
            actualNode = actualNode.getNext();  
        }
       return false; 
    }

    public T removeElement() {
        if (this.head == null) {
            return null;
        }
        if (this.head.getNext() == null) {
            T data = this.head.getData();
            this.head = null;
            this.size--;
            return data;
        }

        Node <T> actualNode = head;
        while (actualNode.getNext().getNext() != null) {
            actualNode = actualNode.getNext();
        }
        T data = actualNode.getNext().getData();
        actualNode.setNext(null);
        this.size--;
        return data;
    }
    
    
    public boolean containsElement(T data) {
        Node<T> actualNode = head;
        while (actualNode != null) {
            if(actualNode.getData().equals(data)) {
                return true;
            }
            actualNode = actualNode.getNext();
        }
        return false;
    }
    
    public boolean isEmpty() {
        return size == 0;

    }
    
    public void clear() {
        this.head = null;
        this.size = 0;
    }

}
