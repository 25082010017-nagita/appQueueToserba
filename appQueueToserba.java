package pkgQueue;
import java.util.Scanner;

// -------------------------------------------------------
// Class Order - menyimpan data pembelian barang
// -------------------------------------------------------
class Order {
    String name;
    String item;
    int price;
    int qty;

    Order(String n, String i, int p, int q) {
        name  = n;
        item  = i;
        price = p;
        qty   = q;
    }

    String getName() { return name; }
    String getItem() { return item; }
    int getPrice()   { return price; }
    int getQty()     { return qty; }
}

// -------------------------------------------------------
// Class Node - elemen linked list
// -------------------------------------------------------
class Node {
    Order order;
    Node next;

    Node() {}
}

// -------------------------------------------------------
// Class Queue - operasi antrian
// -------------------------------------------------------
class Queue {
    Node front, rear;
    int count, total;

    Queue() {}

    // ENQUEUE - tambah order ke belakang antrian
    void enqueue(Node OrderNode) {
        if (rear == null) {
            front = rear = OrderNode;
        } else {
            rear.next = OrderNode;
            rear = OrderNode;
        }
        count++;
        total = total + (OrderNode.order.price * OrderNode.order.qty);
        System.out.println("[+] " + OrderNode.order.item
                + " x" + OrderNode.order.qty
                + " berhasil ditambahkan ke antrian.");
    }

    // DEQUEUE - proses order dari depan antrian
    void dequeue() {
        Node t = front;
        if (t == null) {
            System.out.println("Antrian kosong! Tidak ada yang bisa diproses.");
        } else if (t.next == null) {
            front = rear = null;
            count--;
            total = total - (t.order.price * t.order.qty);
        } else {
            front = front.next;
            t.next = null;
            count--;
            total = total - (t.order.price * t.order.qty);
        }

        if (t != null) {
            System.out.println("================================================");
            System.out.println("  [PROSES] Order milik : " + t.order.name);
            System.out.println("  Item     : " + t.order.item);
            System.out.println("  Qty      : " + t.order.qty);
            System.out.println("  Subtotal : Rp " + (t.order.price * t.order.qty));
            System.out.println("  Status   : SELESAI DIPROSES");
            System.out.println("================================================");
        }
    }

    // VIEW - tampilkan seluruh isi antrian
    void view() {
        if (front == null) {
            System.out.println("Antrian kosong!");
            return;
        }

        System.out.println("================================================");
        System.out.println("         DAFTAR ANTRIAN PEMBELIAN BARANG        ");
        System.out.println("================================================");

        int no = 1;
        for (Node t = front; t != null; t = t.next) {
            String label = (no == 1) ? " <-- diproses berikutnya" : "";
            System.out.println("  " + no + ". [" + t.order.name + "] "
                    + t.order.item
                    + " x" + t.order.qty
                    + " - Rp " + (t.order.price * t.order.qty)
                    + label);
            no++;
        }

        System.out.println("------------------------------------------------");
        System.out.println("  Total antrian : " + count + " order");
        System.out.println("  Total tagihan : Rp " + total);
        System.out.println("================================================");
    }
}

// -------------------------------------------------------
// Main App
// -------------------------------------------------------
public class appQueueToserba {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Queue queue = new Queue();
        int choice = 0;

        System.out.println("================================================");
        System.out.println("      APLIKASI ANTRIAN PEMBELIAN BARANG         ");
        System.out.println("================================================");

        do {
            System.out.println("\nApp Antrian");
            System.out.println("1. Order");
            System.out.println("2. Proses Antrian");
            System.out.println("3. View Antrian");
            System.out.println("4. Exit");
            System.out.print("Choice = ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("\nBuyer's name : ");
                    String buyer = sc.next();
                    int isSelesai = 0;

                    // Loop input barang
                    do {
                        System.out.println("\nList of Goods :");
                        System.out.println("1. Shoes    - Rp 250000");
                        System.out.println("2. Sandals  - Rp 120000");
                        System.out.println("3. Jackets  - Rp 450000");
                        System.out.println("4. T-Shirt  - Rp 150000");
                        System.out.println("5. Pants    - Rp 200000");
                        System.out.print("Choice = ");
                        int choice2 = sc.nextInt();

                        String item  = null;
                        int    price = 0;

                        switch (choice2) {
                            case 1: item = "Shoes";   price = 250000; break;
                            case 2: item = "Sandals"; price = 120000; break;
                            case 3: item = "Jackets"; price = 450000; break;
                            case 4: item = "T-Shirt"; price = 150000; break;
                            case 5: item = "Pants";   price = 200000; break;
                            default:
                                System.out.println("Barang tidak tersedia!");
                                continue;
                        }

                        System.out.print("Quantity : ");
                        int qty = sc.nextInt();

                        Order ord  = new Order(buyer, item, price, qty);
                        Node  node = new Node();
                        node.order = ord;
                        queue.enqueue(node);

                        System.out.println("\nSelesai ?");
                        System.out.println("1. Yes");
                        System.out.println("2. No");
                        System.out.print("Choice = ");
                        isSelesai = sc.nextInt();

                    } while (isSelesai == 2);

                    System.out.println("\nOrder tersimpan! Silakan tunggu.\n");
                    break;

                case 2:
                    System.out.println("\nMemproses antrian...");
                    queue.dequeue();
                    break;

                case 3:
                    queue.view();
                    break;

                case 4:
                    System.out.println("\nThankyou! Sampai jumpa :)");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }

        } while (choice != 4);

        sc.close();
    }
}