package com.bcs.booking2025.models;

import com.bcs.booking2025.data.Database;

import java.util.Map;

public class HotelStaff extends User {
    private String firstName;
    private String lastName;

    private Hotel hotel;

    public HotelStaff() {
        super(UserRole.HOTEL_STAFF);
    }

    public HotelStaff(String email, String password, String firstName, String lastName, Hotel hotel) {
        super(email, password, UserRole.HOTEL_STAFF);
        this.firstName = firstName;
        this.lastName = lastName;
        this.hotel = hotel;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public Hotel getHotel() {
        return hotel;
    }

    public void setHotel(Hotel hotel) {
        this.hotel = hotel;
    }

    public void approveBooking(Booking booking) {
        Client bookingClient = booking.getBookingClient();
        if(this.canApproveBooking(booking) && !booking.isFraudulent()
                && bookingClient.hasSufficientFunds(booking.getPrice()))
                bookingClient.payBooking(booking);
    }

    private boolean canApproveBooking(Booking booking) {
        return this.hotel.equals(booking.getBookedRoom().getHotel());
    }

    public void createRoomListing(int roomNumber, int roomCapacity, Map<RoomFeature, Float> features) {
        Room room = new Room(this.hotel, roomNumber, roomCapacity);
        if(features != null && !features.isEmpty()) room.getFeaturesPricing().putAll(features);
        this.hotel.addRoom(room);
        Database.INSTANCE.getRooms().add(room);
    }
}
