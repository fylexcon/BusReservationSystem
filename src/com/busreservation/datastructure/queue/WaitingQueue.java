package com.busreservation.datastructure.queue;

import com.busreservation.model.Passenger;
import java.util.ArrayList;
import java.util.List;

/**
 * Bekleme Kuyruğu (FIFO - First In First Out).
 * Bir sefer doluysa, bekleyen yolcuları tutar.
 * İlk bekleyen (front), bir koltuk boşalınca ilk olarak koltuk verilir.
 *
 * İşlemler:
 * - enqueue(Passenger): Yolcuyu kuyruğa ekle (sona) - O(1)
 * - dequeue(): Kuyruğun başından yolcuyu çıkar - O(1)
 * - peek(): Başdaki yolcuyu gör, çıkarmadan - O(1)
 * - getAll(): Tüm bekleyen yolcuları döndür - O(n)
 * - isEmpty(): Kuyruk boş mu? - O(1)
 * - size(): Kuyruktaki yolcu sayısı - O(n)
 */
public class WaitingQueue {
    private QueueNode front;        // Kuyruğun başı (bekleyen ilk kişi)
    private QueueNode rear;         // Kuyruğun sonu (bekleyen son kişi)
    private int count;              // Kuyruktaki yolcu sayısı

    // Constructor
    public WaitingQueue() {
        this.front = null;
        this.rear = null;
        this.count = 0;
    }

    /**
     * Yolcuyu kuyruğa ekle (sona).
     * FIFO mantığında, yeni gelen sona eklenir.
     * O(1) - sadece sona ekleme.
     */
    public void enqueue(Passenger passenger) {
        QueueNode newNode = new QueueNode(passenger);

        if (rear == null) {
            // Kuyruk boşsa, hem başı hem sonu yeni düğüm olur
            front = newNode;
            rear = newNode;
        } else {
            // Aksi takdirde, sona ekle
            rear.setNext(newNode);
            rear = newNode;
        }

        count++;
    }

    /**
     * Baştan yolcuyu çıkar ve döndür.
     * FIFO mantığında, ilk gelen ilk çıkar.
     * O(1) - sadece başı bir sonrakine kaydır.
     */
    public Passenger dequeue() {
        if (isEmpty()) {
            return null;
        }

        Passenger passenger = front.getPassenger();
        front = front.getNext();

        // Kuyruk boşaldıysa, rear'ı da null yap
        if (front == null) {
            rear = null;
        }

        count--;
        return passenger;
    }

    /**
     * Başdaki yolcuyu gör, çıkarmadan.
     * O(1).
     */
    public Passenger peek() {
        if (isEmpty()) {
            return null;
        }
        return front.getPassenger();
    }

    /**
     * Tüm bekleyen yolcuları döndür (sırayla).
     * O(n).
     */
    public List<Passenger> getAll() {
        List<Passenger> result = new ArrayList<>();
        QueueNode current = front;

        while (current != null) {
            result.add(current.getPassenger());
            current = current.getNext();
        }

        return result;
    }

    /**
     * Kuyruk boş mu?
     * O(1).
     */
    public boolean isEmpty() {
        return count == 0;
    }

    /**
     * Kuyruktaki yolcu sayısı.
     * O(1) - count tutuyoruz.
     */
    public int size() {
        return count;
    }

    /**
     * Kuyruğu temizle (sıfırla).
     */
    public void clear() {
        front = null;
        rear = null;
        count = 0;
    }
}
