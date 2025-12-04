package com.bcs.booking2025.models;

import com.bcs.booking2025.data.Database;

import com.bcs.booking2025.utils.Constants;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Clients are users that have a first and last name, as well as a wallet amount.
 * <p>The latter allows them to book a hotel room and to subscribe to agencies. They are the only user role to be able
 * to do so.</p>
 */
@Entity
@DiscriminatorValue("CLIENT")
public class Client extends User {

    @Column(nullable = false)
    private String firstName;

    @Column(nullable = false)
    private String lastName;

    @OneToMany(
            mappedBy = "bookingClient",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private final List<Booking> bookings = new ArrayList<>();

    @OneToMany(
            mappedBy = "client",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private final List<Subscription> subscriptions = new ArrayList<>();

    @Column(nullable = false, precision = Constants.DECIMAL_PRECISION)
    private float walletAmount;

    public Client() {
        super(UserRole.CLIENT);
    }

    public Client(String email, String password,
                  String firstName, String lastName) {
        super(email, password, UserRole.CLIENT);
        this.firstName = firstName;
        this.lastName = lastName;
        this.walletAmount = 0;
    }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public List<Booking> getBookings() { return bookings; }

    public void addBooking(Booking booking) {
        booking.setBookingClient(this);
        bookings.add(booking);
    }

    public void removeBooking(Booking booking) {
        bookings.remove(booking);
        booking.setBookingClient(null);
    }

    public List<Subscription> getSubscriptions() { return subscriptions; }

    public void addSubscription(Subscription subscription) {
        subscription.setClient(this);
        subscriptions.add(subscription);
    }

    public void removeSubscription(Subscription subscription) {
        subscriptions.remove(subscription);
        subscription.setClient(null);
    }

    public float getWalletAmount() { return walletAmount; }
    public void setWalletAmount(float walletAmount) { this.walletAmount = walletAmount; }

    /**
     * Creates a new Booking object with the caller instance as the booking client, if the datespan allows it.
     * <p>The booking is then added to the Database and the caller instance's list of bookings.</p>
     * @param room the room booked by the client
     * @param agency if the client is subscribed, the agency that provides the discount
     * @param from the start date and time of the booking
     * @param to the end date and time of the booking
     * @param paymentType the type of payment
     */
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

    /**
     * Checks if the client has sufficient funds to pursue the transaction.
     * @param price the price to compare with the client's <code>walletAmount</code>
     * @return true if the client's <code>walletAmount</code> is greater than the <code>price</code> parameter
     */
    public boolean hasSufficientFunds(float price) {
        return walletAmount >= price;
    }

    /**
     * Pays for the booking and deducts the booking's price off the client's wallet.
     * @param booking the booking the client is paying for
     */
    public void payBooking(Booking booking) {
        setWalletAmount(getWalletAmount() - booking.getPrice());
        booking.setPaid(true);
    }
}
