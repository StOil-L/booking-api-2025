package com.bcs.booking2025.models;

import com.bcs.booking2025.data.Database;

import java.util.List;

public class SystemAdmin extends User {

    public SystemAdmin() {
        super(UserRole.SYSTEM_ADMIN);
    }

    public SystemAdmin(String email, String password) {
        super(email, password, UserRole.SYSTEM_ADMIN);
    }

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
}
