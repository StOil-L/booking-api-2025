package com.bcs.booking2025.models;

import com.bcs.booking2025.data.Database;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Client extends User {
    private String firstName;
    private String lastName;

    private List<Booking> bookings;
    private List<Subscription> subscriptions;

    private float walletAmount;

    public Client() {
        super(UserRole.CLIENT);
    }

    public Client(String email, String password, String firstName, String lastName) {
        super(email, password, UserRole.CLIENT);
        this.firstName = firstName;
        this.lastName = lastName;
        this.bookings = new ArrayList<>();
        this.subscriptions = new ArrayList<>();
        this.walletAmount = 0;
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

    public List<Booking> getBookings() {
        return bookings;
    }

    public void addBooking(Booking booking) {
        this.bookings.add(booking);
    }

    public void removeBooking(Booking booking) {
        this.bookings.remove(booking);
    }

    public List<Subscription> getSubscriptions() {
        return subscriptions;
    }

    public void addSubscription(Subscription subscription) {
        this.subscriptions.add(subscription);
    }

    public void removeSubscription(Subscription subscription) {
        this.subscriptions.remove(subscription);
    }

    public float getWalletAmount() {
        return walletAmount;
    }

    public void setWalletAmount(float walletAmount) {
        this.walletAmount = walletAmount;
    }

    public void book(Room room, Agency agency, LocalDateTime from, LocalDateTime to, PaymentType paymentType) {
        if(!room.hasOverlapsWithBooking(from, to)) {
            Booking booking = new Booking(room, this, agency, from, to, paymentType);
            float price = booking.getPrice();
            if(paymentType == PaymentType.IMMEDIATE_ONLINE) {
                if(this.hasSufficientFunds(price)) {
                    payBooking(booking);
                } else booking.setPaymentType(PaymentType.PAYMENT_DURING_RECEPTION);
            }
            bookings.add(booking);
            Database.INSTANCE.getBookings().add(booking);
        }
    }

    public boolean hasSufficientFunds(float price) {
        return walletAmount >= price;
    }

    public void payBooking(Booking booking) {
        setWalletAmount(getWalletAmount() - booking.getPrice());
        booking.setPaid(true);
    }
}
