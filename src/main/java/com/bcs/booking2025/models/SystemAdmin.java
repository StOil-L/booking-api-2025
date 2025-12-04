package com.bcs.booking2025.models;

import com.bcs.booking2025.data.Database;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

/**
 * System admins are the users with the most permissions on the API. They are able to delete any entity that isn't
 * another system admin. All operations have a cascade effect on the database.
 */
@Entity
@DiscriminatorValue("SYSTEM_ADMIN")
public class SystemAdmin extends User {

    public SystemAdmin() {
        super(UserRole.SYSTEM_ADMIN);
    }

    public SystemAdmin(String email, String password) {
        super(email, password, UserRole.SYSTEM_ADMIN);
    }

    //TODO: migrate methods into proper services

    /**
     * Deletes a user from the database.
     * <p>Deleting a client from the database deletes their subscriptions as well.</p>
     * @param user the user to be deleted from the database
     */
    public void deleteUser(User user) {
        if(!(user instanceof SystemAdmin)) {
            if(user instanceof Client client) {
                client.getSubscriptions()
                        .forEach(subscription ->
                                subscription.getAgency().removeSubscribedClient(subscription));
                Database.INSTANCE.getSubscriptions().removeAll(client.getSubscriptions());
                client.getBookings().forEach(booking -> booking.setBookingClient(null));
            }
            Database.INSTANCE.getUsers().remove(user);
        }
    }

    /**
     * Deletes a booking from the database.
     * @param booking the booking to be deleted from the database
     */
    public void deleteBooking(Booking booking) {
        booking.getBookingClient().getBookings().remove(booking);
        booking.getBookedRoom().getUpcomingBookings().remove(booking);
        Database.INSTANCE.getBookings().remove(booking);
    }

    /**
     * Deletes a room from the database.
     * @param room the room to be deleted from the database
     */
    public void deleteRoom(Room room) {
        room.getUpcomingBookings().forEach(upcomingBooking -> {
            upcomingBooking.setBookedRoom(null);
            if(upcomingBooking.isPaid()) {
                Client bookingClient = upcomingBooking.getBookingClient();
                bookingClient.setWalletAmount(bookingClient.getWalletAmount() + upcomingBooking.getPrice());
            }
        });
        Database.INSTANCE.getRooms().remove(room);
    }

    /**
     * Deletes a hotel from the database, including the hotel's rooms and agency partnerships.
     * @param hotel the hotel to be deleted from the database
     */
    public void deleteHotel(Hotel hotel) {
        hotel.getRooms().forEach(this::deleteRoom);
        Database.INSTANCE.getAgencies().stream()
                .filter(agency -> agency.getPartneredHotelDiscounts().containsKey(hotel))
                .forEach(agency -> agency.getPartneredHotelDiscounts().remove(hotel));
        Database.INSTANCE.getUsers().stream()
                .filter(user -> user instanceof HotelStaff && ((HotelStaff) user).getHotel().equals(hotel))
                .forEach(user -> ((HotelStaff) user).setHotel(null));
        Database.INSTANCE.getHotels().remove(hotel);
    }

    /**
     * Deletes an agency from the database.
     * @param agency the agency to be deleted from the database
     */
    public void deleteAgency(Agency agency) {
        agency.getSubscribedClients().forEach(subscription ->
                subscription.getClient().getSubscriptions().remove(subscription));
        Database.INSTANCE.getAgencies().remove(agency);
    }

    /**
     * Deletes a subscription from the database.
     * @param subscription the subscription to be deleted from the database
     */
    public void deleteSubscription(Subscription subscription) {
        subscription.getAgency().removeSubscribedClient(subscription);
        subscription.getClient().getSubscriptions().remove(subscription);
        Database.INSTANCE.getSubscriptions().remove(subscription);
    }
}
