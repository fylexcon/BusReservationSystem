package com.busreservation.service;

import com.busreservation.model.*;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Sefer arama ve filtreleme servisi.
 * Dolu, boş, fiyat gibi kriterlere göre sefer bulma.
 */
public class SearchService {
    private BusTripService busTripService;
    private SeatService seatService;

    public SearchService(BusTripService busTripService, SeatService seatService) {
        this.busTripService = busTripService;
        this.seatService = seatService;
    }

    /**
     * Gelişmiş arama: şehir, tarih, fiyat filtreleri.
     */
    public List<BusTrip> searchTrips(TripSearchCriteria criteria) {
        List<BusTrip> allTrips = busTripService.getAllTrips();

        return allTrips.stream()
                .filter(trip -> {
                    // Başlangıç şehrini kontrol et
                    if (criteria.getStartCity() != null &&
                            !trip.getStartCity().toLowerCase()
                                    .contains(criteria.getStartCity().toLowerCase())) {
                        return false;
                    }

                    // Varış şehrini kontrol et
                    if (criteria.getEndCity() != null &&
                            !trip.getEndCity().toLowerCase()
                                    .contains(criteria.getEndCity().toLowerCase())) {
                        return false;
                    }

                    // Tarihi kontrol et
                    if (criteria.getDate() != null &&
                            !trip.getDepartureTime().toLocalDate()
                                    .equals(criteria.getDate())) {
                        return false;
                    }

                    // Minimum fiyatı kontrol et
                    if (criteria.getMinPrice() != null &&
                            trip.getPrice() < criteria.getMinPrice()) {
                        return false;
                    }

                    // Maksimum fiyatı kontrol et
                    if (criteria.getMaxPrice() != null &&
                            trip.getPrice() > criteria.getMaxPrice()) {
                        return false;
                    }

                    return true;
                })
                .collect(Collectors.toList());
    }

    /**
     * Seferleri fiyata göre sırala (artan).
     */
    public List<BusTrip> sortByPrice(List<BusTrip> trips) {
        return trips.stream()
                .sorted(Comparator.comparingDouble(BusTrip::getPrice))
                .collect(Collectors.toList());
    }

    /**
     * Seferleri saate göre sırala (erken saatler önce).
     */
    public List<BusTrip> sortByDepartureTime(List<BusTrip> trips) {
        return trips.stream()
                .sorted(Comparator.comparing(BusTrip::getDepartureTime))
                .collect(Collectors.toList());
    }

    /**
     * Seferleri dolu koltuk sayısına göre sırala.
     */
    public List<BusTrip> sortByAvailability(List<BusTrip> trips) {
        return trips.stream()
                .sorted(Comparator.comparingInt(trip ->
                        seatService.getAvailableSeatsCount()).reversed())
                .collect(Collectors.toList());
    }
}
