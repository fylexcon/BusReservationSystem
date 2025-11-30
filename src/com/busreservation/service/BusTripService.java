package com.busreservation.service;

import com.busreservation.model.BusTrip;
import com.busreservation.datastructure.tree.BinarySearchTree;
import java.util.List;

/**
 * Sefer yönetim servisi.
 * Tüm seferleri BST'de tutarak ekle, ara, sil işlemlerini gerçekleştirir.
 *
 * Veri Yapısı: Binary Search Tree (ağaç)
 * - Ekleme/Arama/Silme: O(log n) ortalama
 * - In-order traversal (sıralı liste): O(n)
 */
public class BusTripService {
    private BinarySearchTree tripTree;

    // Constructor
    public BusTripService() {
        this.tripTree = new BinarySearchTree();
    }

    /**
     * Yeni bir sefer ekle.
     */
    public void addTrip(BusTrip trip) {
        tripTree.insert(trip);
    }

    /**
     * TripId'ye göre sefer ara.
     */
    public BusTrip getTripById(String tripId) {
        return tripTree.search(tripId);
    }

    /**
     * Tüm seferleri alfabetik sıraya göre döndür.
     */
    public List<BusTrip> getAllTrips() {
        return tripTree.inorderTraversal();
    }

    /**
     * Sefer sil.
     */
    public void deleteTrip(String tripId) {
        tripTree.delete(tripId);
    }

    /**
     * Toplam sefer sayısı.
     */
    public int getTotalTripsCount() {
        return tripTree.size();
    }

    /**
     * Sistemde herhangi bir sefer var mı?
     */
    public boolean hasTrips() {
        return !tripTree.isEmpty();
    }
}
