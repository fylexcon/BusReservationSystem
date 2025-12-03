package com.busreservation.datastructure.stack;

import com.busreservation.model.Reservation;

/**
 * İşlem Geçmişi Yığını.
 * Yapılan operasyonları (Undo mantığı için) tutar.
 *
 * Veri Yapısı: Stack (LIFO)
 * - push(): O(1)
 * - pop(): O(1)
 * - peek(): O(1)
 */
public class OperationStack {
    public static class OperationNode {
        public Reservation reservation;
        public String operationType;  // "RESERVE", "CANCEL"
        public OperationNode next;

        public OperationNode(Reservation reservation, String operationType) {
            this.reservation = reservation;
            this.operationType = operationType;
            this.next = null;
        }

        public Reservation getReservation() {
            return reservation;
        }

        public String getOperationType() {
            return operationType;
        }

        public OperationNode getNext() {
            return next;
        }

        public void setNext(OperationNode next) {
            this.next = next;
        }
    }

    private OperationNode top;
    private int size;

    public OperationStack() {
        this.top = null;
        this.size = 0;
    }

    /**
     * İşlemi yığına ekle (push).
     */
    public void push(Reservation reservation, String operationType) {
        OperationNode newNode = new OperationNode(reservation, operationType);
        newNode.next = top;
        top = newNode;
        size++;
    }

    /**
     * En üstteki işlemi çıkar (pop).
     */
    public OperationNode pop() {
        if (isEmpty()) {
            return null;
        }
        OperationNode removed = top;
        top = top.next;
        size--;
        return removed;
    }

    /**
     * En üstteki işlemi gör, çıkarmadan (peek).
     */
    public OperationNode peek() {
        return top;
    }

    /**
     * Yığın boş mu?
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Yığındaki işlem sayısı.
     */
    public int size() {
        return size;
    }

    /**
     * Yığını temizle.
     */
    public void clear() {
        top = null;
        size = 0;
    }
}
