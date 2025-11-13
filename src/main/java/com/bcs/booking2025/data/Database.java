package com.bcs.booking2025.data;

import com.bcs.booking2025.models.*;

import java.util.ArrayList;
import java.util.List;

/**
 * This mock database
 */
public enum Database {
    INSTANCE;
    private final List<Agency> agencies;
    private final List<Hotel> hotels;
    private final List<Room> rooms;
    private final List<Booking> bookings;
    private final List<Subscription> subscriptions;
    private final List<User> users;

    Database() {
        agencies = new ArrayList<>();
        hotels = new ArrayList<>();
        rooms = new ArrayList<>();
        bookings = new ArrayList<>();
        subscriptions = new ArrayList<>();
        users = new ArrayList<>();
    }

    public List<Agency> getAgencies() {
        return agencies;
    }

    public List<Hotel> getHotels() {
        return hotels;
    }

    public List<Room> getRooms() {
        return rooms;
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public List<Subscription> getSubscriptions() {
        return subscriptions;
    }

    public List<User> getUsers() {
        return users;
    }
}
