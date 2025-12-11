class Node {
    int data;
    Node next;

    public Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class SinglyLinkedList {
    private Node head;
    private int size;

    public SinglyLinkedList(){
        this.head = null;
        this.size = 0;
    }

    public void addFirst(int data){
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
        size+=1;
    }

    public void addLast(int data){
        Node newNode = new Node(data);
        if (head == null){
            head = newNode;
        } else{
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        size++;
    }

    public void removeFirst(){
        if (head == null){
            throw new RuntimeException("Список пуст");
        }
        head = head.next;
        size--;
    }

    public void removeLast(){
        if (head == null){
            throw new RuntimeException("Список пуст");
        }else if (head.next == null){
            head = null;
        } else{
            Node current = head;
            while (current.next.next != null) {
                current = current.next;
            }
            current.next = null;
        }
        size--;
    }

    public void remove(int data){
        if (head == null) {
            return;
        }

        if (head.data == data){
            head = head.next;
            size--;
            return;
        }

        Node current = head;
        while (current.next != null && current.next.data != data) {
            current = current.next;
        }

        if (current.next != null){
            current.next = current.next.next;
            size--;
        }
    }

    public boolean contains(int data) {
        Node current = head;
        while (current != null){
            if (current.data == data) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public int size(){
        return size;
    }

    public boolean isEmpty(){
        return head == null;
    }

    public void display(){
        if (head == null){
            System.out.println("Список пуст");
            return;
        }
        Node current = head;
        while (current != null){
            System.out.print(current.data + " - ");
            current = current.next;
        }
        System.out.println("null");
    }

    public void clear(){
        head = null;
        size = 0;
    }
}

public class Laba3Part1{
    public static void main(String[] args){
        SinglyLinkedList list = new SinglyLinkedList();

        list.addLast(12561);
        list.addLast(12);
        list.addFirst(123);
        list.display();

        System.out.println("Размер: " + list.size());
        System.out.println("Содержит 10? " + list.contains(10));

        list.remove(10);
        list.display();

        list.removeFirst();
        list.display();

        list.removeLast();
        list.display();

        System.out.println("Пустой? " + list.isEmpty());
        list.clear();
    }
}