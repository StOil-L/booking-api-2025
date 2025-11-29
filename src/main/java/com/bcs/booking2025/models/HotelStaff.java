package com.bcs.booking2025.models;

import com.bcs.booking2025.data.Database;

import jakarta.persistence.*;
import java.util.Map;

/**
 * Hotel staff are users with a first and last name. They manage their respective hotel's room listings and can approve
 * bookings when clients check in during reception.
 */
@Entity
@DiscriminatorValue("HOTEL_STAFF")
public class HotelStaff extends User {

    @Column(nullable = false)
    private String firstName;

    @Column(nullable = false)
    private String lastName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "hotel_id", nullable = false)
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

    /**
     * Approves the booking as long as the client can afford it.
     * @param booking the booking waiting for approval
     */
    public void approveBooking(Booking booking) {
        Client bookingClient = booking.getBookingClient();
        if(this.canApproveBooking(booking) && !booking.isFraudulent()
                && bookingClient.hasSufficientFunds(booking.getPrice()))
                bookingClient.payBooking(booking);
    }

    /**
     * Checks if this booking belongs to the staff's hotel.
     * @param booking the booking waiting for approval
     * @return <code>true</code> if the booking's hotel matches the staff's hotel
     */
    private boolean canApproveBooking(Booking booking) {
        return this.hotel.equals(booking.getBookedRoom().getHotel());
    }

    /**
     * Creates a room listing for the staff's hotel, then adds it to the Database and the hotel's list of rooms.
     * @param roomNumber the room's number
     * @param roomCapacity the number of people this room hosts
     * @param features the room's features
     */
    public void createRoomListing(int roomNumber, int roomCapacity, Map<RoomFeature, Float> features) {
        Room room = new Room(this.hotel, roomNumber, roomCapacity);
        if(features != null && !features.isEmpty()) room.getFeaturesPricing().putAll(features);
        this.hotel.addRoom(room);
        Database.INSTANCE.getRooms().add(room);
    }
}
