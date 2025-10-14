package renatius;


import java.util.NoSuchElementException;

public class CustomLinkedList<T> {

    transient int size;
    transient Node<T> first;
    transient Node<T> last;

    public CustomLinkedList() {
        this.first = null;
        this.last = null;
        this.size = 0;
    }

    public class Node<T>{
        T data;
        Node<T> next;
        Node<T> prev;

        public Node(T data){
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }

    public int size(){
        return size;
    }

    public void addFirst(T data){
        Node<T> newNode = new Node<>(data);
        if (first == null){
            first = last = newNode;
        }
        else{
            first.prev = newNode;
            newNode.next = first;
            first = newNode;
        }
        size++;
    }

    public void addLast(T data){
        Node<T> newNode = new Node<>(data);
        if (last == null){
            first = last = newNode;
        }
        else{
            last.next = newNode;
            newNode.prev = last;
            last = newNode;
        }
        size++;
    }

    public void add(T data, int index) {
        Node<T> newNode = new Node<>(data);
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Нет такого индекса");
        }
        if (index == 0) {
            addFirst(data);
            return;
        } else if (index == size) {
            addLast(data);
            return;
        } else {
            Node<T> current;
            if (index < size / 2) {
                current = first;
                for (int i = 0; i < index; i++) {
                    current = current.next;
                }
            } else {
                current = last;
                for (int i = size - 1; i > index; i--) {
                    current = current.prev;
                }
            }
            Node<T> prevNode = current.prev;
            newNode.next = current;
            newNode.prev = prevNode;
            prevNode.next = newNode;
            current.prev = newNode;
        }
        size++;
    }

    public T getFirst(){
        if(first == null){
            throw new NoSuchElementException("Нет элементов");
        }
        return first.data;
    }


    public T getLast(){
        if(last == null){
            throw new NoSuchElementException("Нет элементов");
        }
        return last.data;
    }

    public T get(int index){
        if(index < 0 || index >= size){
            throw new IndexOutOfBoundsException("Нет такого индекса");
        }
        if(index == 0){
            return first.data;
        }
        else if(index == size - 1){
            return last.data;
        }
        else{
            Node<T> current;
            if (index < size / 2) {
                current = first;
                for (int i = 0; i < index; i++){
                    current = current.next;
                }
            } else {
                current = last;
                for (int i = size - 1; i > index; i--){
                    current = current.prev;
                }
            }
            return current.data;
        }

    }

    public T removeFirst(){

        if (first == null){
            throw new NoSuchElementException("нет элементов");
        }
        T data = first.data;
        if (first == last){
            first = last = null;
        } else{
            first = first.next;
            first.prev = null;
        }
        size--;
        return data;
    }

    public T removeLast(){
        if (last == null){
            throw new NoSuchElementException("нет элементов");
        }
        T data = last.data;
        if (last == first){
            first = last = null;
        } else{
            last = last.prev;
            last.next = null;
        }
        size--;
        return data;
    }

    public T remove(int index){
        if (index < 0 || index >= size){
            throw new NoSuchElementException("Нет такого индекса");
        }
        T data;
        if (index == 0){
            data = removeFirst();
            return data;
        }
        else if(index == size - 1){
            data = removeLast();
            return data;
        }
        else{
            Node<T> current;
            if (index < size / 2) {
                current = first;
                for (int i = 0; i < index; i++){
                    current = current.next;
                }
            }
            else{
                current = last;
                for (int i = size - 1; i > index; i--){
                    current = current.prev;
                }
            }
            data = current.data;
            Node<T> prevNode = current.prev;
            Node<T> nextNode = current.next;
            prevNode.next = nextNode;
            nextNode.prev = prevNode;
            current.prev = null;
            current.next = null;
            size--;
            return data;
        }
    }
}
