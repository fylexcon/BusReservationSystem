package com.busreservation.service;

import com.busreservation.model.*;
import java.util.*;

/**
 * Müşteri geçmişi yönetimi.
 * Sık yolcuları takip eder.
 */
public class CustomerService {
    private Map<String, CustomerHistory> customers;  // ID -> CustomerHistory

    public CustomerService() {
        this.customers = new HashMap<>();
    }

    /**
     * Yeni müşteri veya mevcut müşteri ekle/güncelle.
     */
    public void recordReservation(Passenger passenger) {
        String customerId = passenger.getId();

        if (customers.containsKey(customerId)) {
            // Müşteri zaten varsa, sayacı artır
            customers.get(customerId).incrementReservationCount();
        } else {
            // Yeni müşteri ekle
            CustomerHistory history = new CustomerHistory(
                    customerId,
                    passenger.getFirstName(),
                    passenger.getLastName(),
                    passenger.getPhoneNumber()
            );
            history.incrementReservationCount();
            customers.put(customerId, history);
        }
    }

    /**
     * Müşteri geçmişini getir.
     */
    public CustomerHistory getCustomerHistory(String customerId) {
        return customers.get(customerId);
    }

    /**
     * Tüm müşterileri getir.
     */
    public List<CustomerHistory> getAllCustomers() {
        return new ArrayList<>(customers.values());
    }

    /**
     * Sık yolcuları getir (5+ rezervasyon).
     */
    public List<CustomerHistory> getFrequentCustomers() {
        return customers.values().stream()
                .filter(c -> c.getTotalReservations() >= 5)
                .sorted(Comparator.comparingInt(CustomerHistory::getTotalReservations).reversed())
                .toList();
    }

    /**
     * Müşteri sayısı.
     */
    public int getTotalCustomers() {
        return customers.size();
    }
}
