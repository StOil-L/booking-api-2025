package com.bcs.booking2025.models;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/**
 * A room has a number, a capacity, and a list of priced features. It is bound to a hotel and involved in bookings.
 * <p>Room listings are created by the hotel's staff.</p>
 */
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

    /**
     * Checks the list of upcoming bookings for datespan overlaps with the datespan parameters.
     * @param from the start of the booking
     * @param to the end of the booking
     * @return true if there is no overlap between the datespan parameters and the datespan of upcoming bookings
     */
    public boolean hasOverlapsWithBooking(LocalDateTime from, LocalDateTime to) {
        return this.upcomingBookings.stream().anyMatch(
                        booking -> dateTimeDuringBooking(from, booking) || dateTimeDuringBooking(to, booking)
        );
    }

    /**
     * Checks if the date and time are on a booking's datespan.
     * @param time the date and time to check for overlaps
     * @param booking the booking to get the datespan from
     * @return <code>true</code> if the date and time are on the booking's datespan
     */
    private boolean dateTimeDuringBooking(LocalDateTime time, Booking booking) {
        return time.isAfter(booking.getFromDateTime()) || time.isBefore(booking.getToDateTime());
    }
}
