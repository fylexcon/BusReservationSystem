package com.busreservation.datastructure.linkedlist;

import com.busreservation.model.Seat;

/**
 * Bağlı listenin düğüm sınıfı.
 * Her düğüm bir Seat (koltuk) referansı ve bir sonraki düğüme işaretçi içerir.
 */
public class LinkedListNode {
    private Seat seat;              // Koltuk verisi
    private LinkedListNode next;    // Sonraki düğüme işaretçi

    // Constructor
    public LinkedListNode(Seat seat) {
        this.seat = seat;
        this.next = null;
    }

    // Getters ve Setters
    public Seat getSeat() {
        return seat;
    }

    public void setSeat(Seat seat) {
        this.seat = seat;
    }

    public LinkedListNode getNext() {
        return next;
    }

    public void setNext(LinkedListNode next) {
        this.next = next;
    }
}
