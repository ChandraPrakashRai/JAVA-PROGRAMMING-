public class SinglyLinkedList {
    private static class Node {
        int data;
        Node next;
        Node(int data) { this.data = data; }
    }

    private Node head;

    public void addLast(int value) {
        Node node = new Node(value);
        if (head == null) {
            head = node;
            return;
        }
        Node current = head;
        while (current.next != null) current = current.next;
        current.next = node;
    }

    public boolean delete(int value) {
        if (head == null) return false;
        if (head.data == value) {
            head = head.next;
            return true;
        }
        Node current = head;
        while (current.next != null && current.next.data != value) {
            current = current.next;
        }
        if (current.next == null) return false;
        current.next = current.next.next;
        return true;
    }

    public boolean contains(int value) {
        for (Node current = head; current != null; current = current.next) {
            if (current.data == value) return true;
        }
        return false;
    }

    public void display() {
        Node current = head;
        while (current != null) {
            System.out.print(current.data);
            System.out.print(current.next == null ? System.lineSeparator() : " -> ");
            current = current.next;
        }
        if (head == null) System.out.println("(empty)");
    }

    public static void main(String[] args) {
        SinglyLinkedList list = new SinglyLinkedList();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);
        list.display();
        System.out.println("Contains 20: " + list.contains(20));
        list.delete(20);
        list.display();
    }
}
