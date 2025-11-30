package com.busreservation.datastructure.tree;

import com.busreservation.model.BusTrip;
import java.util.ArrayList;
import java.util.List;

/**
 * İkili Arama Ağacı (BST) sınıfı.
 * Seferleri tripId'ye göre alfabetik sırada tutar.
 *
 * İşlemler:
 * - insert(BusTrip): Sefer ekle - O(log n) ortalama
 * - search(String): Sefer ara - O(log n) ortalama
 * - delete(String): Sefer sil - O(log n) ortalama
 * - inorderTraversal(): Sıralı olarak tüm seferleri döndür
 */
public class BinarySearchTree {
    private TreeNode root;

    // Constructor
    public BinarySearchTree() {
        this.root = null;
    }

    /**
     * Ağaca yeni bir sefer ekle.
     * TripId'ye göre alfabetik sıraya göre yerleştirilir.
     */
    public void insert(BusTrip trip) {
        root = insertRecursive(root, trip);
    }

    /**
     * Recursive ekleme yöntemi.
     */
    private TreeNode insertRecursive(TreeNode node, BusTrip trip) {
        if (node == null) {
            return new TreeNode(trip);
        }

        int comparison = trip.compareById(node.getData());

        if (comparison < 0) {
            // Tripid küçükse, sol tarafa ekle
            node.setLeft(insertRecursive(node.getLeft(), trip));
        } else if (comparison > 0) {
            // Tripid büyükse, sağ tarafa ekle
            node.setRight(insertRecursive(node.getRight(), trip));
        }
        // comparison == 0: Aynı tripId zaten var, ekleme yapma (duplicate yok)

        return node;
    }

    /**
     * TripId'ye göre bir sefer ara.
     * Bulunursa BusTrip döndür, yoksa null.
     */
    public BusTrip search(String tripId) {
        TreeNode result = searchRecursive(root, tripId);
        return result != null ? result.getData() : null;
    }

    /**
     * Recursive arama yöntemi.
     */
    private TreeNode searchRecursive(TreeNode node, String tripId) {
        if (node == null) {
            return null;
        }

        int comparison = tripId.compareTo(node.getData().getTripId());

        if (comparison < 0) {
            return searchRecursive(node.getLeft(), tripId);
        } else if (comparison > 0) {
            return searchRecursive(node.getRight(), tripId);
        } else {
            // Bulundu
            return node;
        }
    }

    /**
     * Bir sefer sil.
     */
    public void delete(String tripId) {
        root = deleteRecursive(root, tripId);
    }

    /**
     * Recursive silme yöntemi.
     */
    private TreeNode deleteRecursive(TreeNode node, String tripId) {
        if (node == null) {
            return null;
        }

        int comparison = tripId.compareTo(node.getData().getTripId());

        if (comparison < 0) {
            node.setLeft(deleteRecursive(node.getLeft(), tripId));
        } else if (comparison > 0) {
            node.setRight(deleteRecursive(node.getRight(), tripId));
        } else {
            // Silinecek düğüm bulundu

            // Durum 1: Çocuğu yok
            if (node.getLeft() == null && node.getRight() == null) {
                return null;
            }

            // Durum 2: Bir çocuğu var
            if (node.getLeft() == null) {
                return node.getRight();
            }
            if (node.getRight() == null) {
                return node.getLeft();
            }

            // Durum 3: İki çocuğu var
            // Sağ subtree'nin minimum düğümünü bul (inorder successor)
            TreeNode minRight = findMin(node.getRight());
            node.setRight(deleteRecursive(node.getRight(), minRight.getData().getTripId()));
            // Silinen düğümün yerine minRight'ı koy
            node = new TreeNode(minRight.getData());
            node.setLeft(node.getLeft());
            node.setRight(node.getRight());
        }

        return node;
    }

    /**
     * Bir subtree'deki minimum tripId'ye sahip düğümü bul.
     */
    private TreeNode findMin(TreeNode node) {
        while (node.getLeft() != null) {
            node = node.getLeft();
        }
        return node;
    }

    /**
     * In-order traversal: Tüm seferleri alfabetik sırada döndür.
     * BST'de in-order = sıralı.
     */
    public List<BusTrip> inorderTraversal() {
        List<BusTrip> result = new ArrayList<>();
        inorderRecursive(root, result);
        return result;
    }

    /**
     * Recursive in-order traversal.
     */
    private void inorderRecursive(TreeNode node, List<BusTrip> result) {
        if (node == null) {
            return;
        }

        inorderRecursive(node.getLeft(), result);
        result.add(node.getData());
        inorderRecursive(node.getRight(), result);
    }

    /**
     * Ağaç boş mu?
     */
    public boolean isEmpty() {
        return root == null;
    }

    /**
     * Ağaçtaki toplam sefer sayısı.
     */
    public int size() {
        return sizeRecursive(root);
    }

    private int sizeRecursive(TreeNode node) {
        if (node == null) {
            return 0;
        }
        return 1 + sizeRecursive(node.getLeft()) + sizeRecursive(node.getRight());
    }
}
