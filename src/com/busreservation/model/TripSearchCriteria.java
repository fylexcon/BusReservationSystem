package com.busreservation.model;

import java.time.LocalDate;


public class TripSearchCriteria {
    private String startCity;
    private String endCity;
    private LocalDate date;
    private Double minPrice;
    private Double maxPrice;

    public TripSearchCriteria(String startCity, String endCity, LocalDate date,
                              Double minPrice, Double maxPrice) {
        this.startCity = startCity;
        this.endCity = endCity;
        this.date = date;
        this.minPrice = minPrice;
        this.maxPrice = maxPrice;
    }

    // Getters
    public String getStartCity() { return startCity; }
    public String getEndCity() { return endCity; }
    public LocalDate getDate() { return date; }
    public Double getMinPrice() { return minPrice; }
    public Double getMaxPrice() { return maxPrice; }
}
