package com.busreservation.datastructure.tree;

import com.busreservation.model.BusTrip;

/**
 * İkili Arama Ağacının düğüm sınıfı.
 * Her düğüm bir BusTrip nesnesi içerir ve sol/sağ çocuk referanslarına sahiptir.
 */
public class TreeNode {
    private BusTrip data;       // Sefer verisi
    private TreeNode left;      // Sol çocuk
    private TreeNode right;     // Sağ çocuk

    // Constructor
    public TreeNode(BusTrip data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }

    // Getters ve Setters
    public BusTrip getData() {
        return data;
    }

    public TreeNode getLeft() {
        return left;
    }

    public void setLeft(TreeNode left) {
        this.left = left;
    }

    public TreeNode getRight() {
        return right;
    }

    public void setRight(TreeNode right) {
        this.right = right;
    }
}
