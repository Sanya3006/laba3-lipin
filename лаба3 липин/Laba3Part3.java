class Node {
    int data;
    Node next;

    public Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class CircularLinkedList {
    private Node tail;
    private int size;

    public CircularLinkedList() {
        this.tail = null;
        this.size = 0;
    }

    private Node getHead() {
        return (tail == null) ? null : tail.next;
    }

    public void addFirst(int data) {
        Node newNode = new Node(data);
        if (tail == null) {
            tail = newNode;
            tail.next = tail;
        } else {
            newNode.next = tail.next;
            tail.next = newNode;
        }
        size++;
    }

    public void addLast(int data) {
        addFirst(data);
        tail = tail.next;
    }

    public void removeFirst() {
        if (tail == null) {
            throw new RuntimeException("Список пуст");
        }
        if (tail.next == tail) {
            tail = null;
        } else {
            tail.next = tail.next.next;
        }
        size--;
    }

    public void removeLast() {
        if (tail == null) {
            throw new RuntimeException("Список пуст");
        }
        if (tail.next == tail) {
            tail = null;
        } else {
            Node current = tail.next;
            while (current.next != tail) {
                current = current.next;
            }
            current.next = tail.next;
            tail = current;
        }
        size--;
    }

    public void remove(int data) {
        if (tail == null) return;

        if (tail.next.data == data) {
            removeFirst();
            return;
        }

        Node current = tail.next;
        while (current.next != tail && current.next.data != data) {
            current = current.next;
        }

        if (current.next.data == data) {
            if (current.next == tail) {
                tail = current;
            }
            current.next = current.next.next;
            size--;
        }
    }

    public boolean contains(int data) {
        return find(data) != -1;
    }

    public int find(int data) {
        if (tail == null) return -1;

        Node current = tail.next;
        int index = 0;

        do {
            if (current.data == data) {
                return index;
            }
            current = current.next;
            index++;
        } while (current != tail.next);

        return -1;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return tail == null;
    }

    public void display() {
        if (tail == null) {
            System.out.println("Список пуст");
            return;
        }

        Node current = tail.next;
        do {
            System.out.print(current.data + " -> ");
            current = current.next;
        } while (current != tail.next);
        System.out.println("(циклически возвращаемся к " + tail.next.data + ")");
    }

    public void clear() {
        tail = null;
        size = 0;
    }

    public void rotate() {
        if (tail == null || tail.next == tail) {
            return;
        }
        tail = tail.next;
    }

    public boolean findCycle() {
        return true;
    }

    public CircularLinkedList[] splitIntoTwo() {
        if (tail == null) {
            throw new RuntimeException("Нельзя разделить пустой список");
        }
        if (size == 1) {
            throw new RuntimeException("Нельзя разделить список из одного элемента");
        }

        CircularLinkedList first = new CircularLinkedList();
        CircularLinkedList second = new CircularLinkedList();

        Node head = tail.next;
        Node slow = head;
        Node fast = head;

        int mid = size / 2;

        for (int i = 0; i < mid; i++) {
            first.addLast(slow.data);
            slow = slow.next;
        }

        for (int i = mid; i < size; i++) {
            second.addLast(slow.data);
            slow = slow.next;
        }

        return new CircularLinkedList[]{first, second};
    }
}

public class Laba3Part3 {
    public static void main(String[] args) {
        CircularLinkedList list = new CircularLinkedList();

        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        list.addLast(4);
        list.display();

        System.out.println("Размер: " + list.size());
        System.out.println("Содержит 3? " + list.contains(3));
        System.out.println("Индекс 3: " + list.find(3));

        list.rotate();
        list.display();

        System.out.println("Есть цикл? " + list.findCycle());

        CircularLinkedList[] parts = list.splitIntoTwo();
        System.out.println("Первая половина:");
        parts[0].display(); 
        System.out.println("Вторая половина:");
        parts[1].display();

        list.remove(3);
        list.display();
    }
}
