class Node <T>{
    T data;
    Node<T> next=null;

    public Node(T i){
        data=i;
    }
    public Node(T i, Node<T> n){
        data=i;
        next=n;
    }
}

public class Stack<T> {
    public Node<T> head=null;
    //create a constructor for the stack
    public Stack(Node<T> h) {
        head = new Node<>(h.data);
    }

    public Stack() {
        head = null;
    }

    //create a push method
    public void push(T num) {
        Node<T> n = new Node<>(num, head);
        head = n;
    }

    //create a pop method
    public T pop() {
        T r = head.data;
        head = head.next;
        return r;
    }

    //create isEmpty to return true if the stack is empty or false otherwise
    public boolean isEmpty() {
        return head == null;
    }

    public void peek() {
        System.out.print(head.data);
    }

    //REVISE THIS ONE !
    //create Print method to print the content of the stack without destroying it
    public void Print() {
        Stack<T> temp = new Stack<>();

        while (!isEmpty()) {
            peek();
            temp.push(this.pop());
            System.out.print(" -> ");
        }
        System.out.print("null");

        while (!temp.isEmpty()) {
            this.push(temp.pop());
        }
    }
    /*
    public void pushNode(Node node) {
        Node n = new Node(node.data, head);
        n.next = head;
        head = n;
    }

    public Node<T> popNode() {
        Node<T> n0 = head;
        head = head.next;
        return n0;
    }

     */
}
