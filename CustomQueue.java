class Node<T> {
  T data;
  Node<T> next;

  Node(T data) {
    this.data = data;
    this.next = null;
  }
}

public class CustomQueue<T> {

  private Node<T> head;
  private Node<T> tail;
  private int size;

  public CustomQueue() {
    head = null;
    tail = null;
    size = 0;
  }

  public void enqueue(T data) {
    Node<T> newNode = new Node<>(data);

    if (isEmpty()) {
      head = newNode;
      tail = newNode;
    } else {
      tail.next = newNode;
      tail = newNode;
    }
    size++;
  }

  public T dequeue() {
    if (isEmpty()) {
      throw new RuntimeException("Antrian kosong! Tidak ada kendaraan yang bisa keluar.");
    }

    T data = head.data;
    head = head.next;

    if (head == null) {
      tail = null;
    }
    size--;
    return data;
  }

  public T peek() {
    if (isEmpty()) {
      throw new RuntimeException("Antrian kosong!");
    }
    return head.data;
  }

  public int cariKendaraan(String platNomor) {
    Node<T> current = head;
    int posisi = 1;

    while (current != null) {
      if (current.data instanceof Kendaraan) {
        Kendaraan k = (Kendaraan) current.data;
        if (k.getPlatNomor().equalsIgnoreCase(platNomor)) {
          return posisi;
        }
      }
      current = current.next;
      posisi++;
    }
    return -1;
  }

  public void tampilkanAntrian() {
    if (isEmpty()) {
      System.out.println("   [Antrian kosong]");
      return;
    }

    Node<T> current = head;
    int urutan = 1;

    while (current != null) {
      if (current.data instanceof Kendaraan) {
        Kendaraan k = (Kendaraan) current.data;
        System.out.println("   " + urutan + ". " + k.getInfo());
      }
      current = current.next;
      urutan++;
    }
  }

  public boolean isEmpty() {
    return size == 0;
  }

  public int getSize() {
    return size;
  }
}