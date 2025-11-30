package com.busreservation.datastructure.queue;

import com.busreservation.model.Passenger;

/**
 * Kuyruğun düğüm sınıfı.
 * Her düğüm bekleyen bir yolcu içerir ve bir sonraki düğüme işaretçi tutar.
 */
public class QueueNode {
    private Passenger passenger;    // Bekleyen yolcu
    private QueueNode next;         // Sonraki düğüm

    // Constructor
    public QueueNode(Passenger passenger) {
        this.passenger = passenger;
        this.next = null;
    }

    // Getters ve Setters
    public Passenger getPassenger() {
        return passenger;
    }

    public void setPassenger(Passenger passenger) {
        this.passenger = passenger;
    }

    public QueueNode getNext() {
        return next;
    }

    public void setNext(QueueNode next) {
        this.next = next;
    }
}
