/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author YEHIA
 */
public class Prescription implements Serializable {

    private static final long serialVersionUID = 1L;

    private String id;
    private String consultationId;
    private List<PrescriptionItem> items;

    public Prescription(String id, String consultationId) {
        this.id = id;
        this.consultationId = consultationId;
        this.items = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getConsultationId() {
        return consultationId;
    }

    public List<PrescriptionItem> getItems() {
        return items;
    }

    public void addItem(PrescriptionItem item) {
        items.add(item);
    }
}
