/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;

/**
 *
 * @author YEHIA
 */
public class Medication implements Serializable {

    private static final long serialVersionUID = 1L;

    private String id;
    private String name;
    private int quantityInStock;
    private int reorderThreshold;

    public Medication(String id, String name, int quantityInStock, int reorderThreshold) {
        this.id = id;
        this.name = name;
        this.quantityInStock = quantityInStock;
        this.reorderThreshold = reorderThreshold;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getQuantityInStock() {
        return quantityInStock;
    }

    public int getReorderThreshold() {
        return reorderThreshold;
    }

    public boolean isLowStock() {
        return quantityInStock <= reorderThreshold;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setQuantityInStock(int quantityInStock) {
        this.quantityInStock = quantityInStock;
    }

    public void setReorderThreshold(int reorderThreshold) {
        this.reorderThreshold = reorderThreshold;
    }
}
