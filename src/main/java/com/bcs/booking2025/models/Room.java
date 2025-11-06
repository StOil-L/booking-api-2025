package com.bcs.booking2025.models;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class Room {

    private Hotel hotel;

    private int number;
    private int capacity;
    private Map<RoomFeature, Float> featuresPricing;
    private List<Booking> upcomingBookings;

    public Room() {
    }

    public Room(Hotel hotel, int number, int capacity) {
        this.hotel = hotel;
        this.number = number;
        this.capacity = capacity;
        this.featuresPricing = new EnumMap<>(RoomFeature.class);
        this.upcomingBookings = new ArrayList<>();
    }

    public Hotel getHotel() {
        return hotel;
    }

    public void setHotel(Hotel hotel) {
        this.hotel = hotel;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public Map<RoomFeature, Float> getFeaturesPricing() {
        return featuresPricing;
    }

    public void addFeature(RoomFeature feature, float price) {
        this.featuresPricing.put(feature, price);
    }

    public void removeFeature(RoomFeature feature) {
        this.featuresPricing.remove(feature);
    }

    public List<Booking> getUpcomingBookings() {
        return upcomingBookings;
    }

    public void addBooking(Booking booking) {
        this.upcomingBookings.add(booking);
    }

    public void removeBooking(Booking booking) {
        this.upcomingBookings.remove(booking);
    }

    public boolean hasOverlapsWithBooking(LocalDateTime from, LocalDateTime to) {
        return this.upcomingBookings.stream().anyMatch(
                        booking -> dateTimeDuringBooking(from, booking) || dateTimeDuringBooking(to, booking)
        );
    }

    private boolean dateTimeDuringBooking(LocalDateTime time, Booking booking) {
        return time.isAfter(booking.getFromDateTime()) || time.isBefore(booking.getToDateTime());
    }
}
