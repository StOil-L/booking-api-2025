package com.bcs.booking2025.models;

import com.bcs.booking2025.utils.Constants;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * This object is the main focus of the Booking API (2025 Edition). It binds together a room, a client and booking
 * details, such as the start and end date, the price and the payment status.
 * <p>If the client is subscribed to an agency partnered with the hotel the room belongs to, the calculated price of
 * the features from both room and hotel is discounted.</p>
 */
@Entity
@Table(name = "booking")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "room_id")
    private Room bookedRoom;

    @ManyToOne(optional = false)
    @JoinColumn(name = "client_id")
    private Client bookingClient;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(
            name = "booked_hotel_features",
            joinColumns = @JoinColumn(name = "booking_id")
    )
    @Column(name = "hotel_feature")
    @Enumerated(EnumType.STRING)
    private List<HotelFeature> bookedHotelFeatures = new ArrayList<>();

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(
            name = "booked_room_features",
            joinColumns = @JoinColumn(name = "booking_id")
    )
    @Column(name = "room_feature")
    @Enumerated(EnumType.STRING)
    private List<RoomFeature> bookedRoomFeatures = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "agency_id")
    private Agency bookingAgency;

    @Column(nullable = false)
    private LocalDateTime fromDateTime;

    @Column(nullable = false)
    private LocalDateTime toDateTime;

    @Column(nullable = false, precision = Constants.DECIMAL_PRECISION)
    private float price;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentType paymentType;

    @Column(nullable = false)
    private boolean paid;

    public Booking() {
    }

    public Booking(Room bookedRoom,
                   Client bookingClient,
                   Agency bookingAgency,
                   LocalDateTime fromDateTime,
                   LocalDateTime toDateTime,
                   PaymentType paymentType) {

        this.bookedRoom = bookedRoom;
        this.bookingClient = bookingClient;

        this.bookedHotelFeatures = new ArrayList<>();
        this.bookedRoomFeatures = new ArrayList<>();

        populateFeatures(bookedRoom);

        this.bookingAgency = bookingAgency;
        this.fromDateTime = fromDateTime;
        this.toDateTime = toDateTime;
        this.paymentType = paymentType;

        this.price = calculatePrice();
        this.paid = false;
    }

    public Room getBookedRoom() {
        return bookedRoom;
    }

    public void setBookedRoom(Room bookedRoom) {
        this.bookedRoom = bookedRoom;
    }

    public Client getBookingClient() {
        return bookingClient;
    }

    public void setBookingClient(Client bookingClient) {
        this.bookingClient = bookingClient;
    }

    public List<HotelFeature> getBookedHotelFeatures() {
        return bookedHotelFeatures;
    }

    public List<RoomFeature> getBookedRoomFeatures() {
        return bookedRoomFeatures;
    }

    public void addBookedFeature(HotelFeature hotelFeature) {
        this.bookedHotelFeatures.add(hotelFeature);
    }

    public void addBookedFeature(RoomFeature roomFeature) {
        this.bookedRoomFeatures.add(roomFeature);
    }

    public void removeBookedFeature(HotelFeature hotelFeature) {
        this.bookedHotelFeatures.remove(hotelFeature);
    }

    public void removeBookedFeature(RoomFeature roomFeature) {
        this.bookedRoomFeatures.remove(roomFeature);
    }

    public Agency getBookingAgency() {
        return bookingAgency;
    }

    public void setBookingAgency(Agency bookingAgency) {
        this.bookingAgency = bookingAgency;
    }

    public LocalDateTime getFromDateTime() {
        return fromDateTime;
    }

    public void setFromDateTime(LocalDateTime fromDateTime) {
        this.fromDateTime = fromDateTime;
    }

    public LocalDateTime getToDateTime() {
        return toDateTime;
    }

    public void setToDateTime(LocalDateTime toDateTime) {
        this.toDateTime = toDateTime;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public PaymentType getPaymentType() {
        return paymentType;
    }

    public void setPaymentType(PaymentType paymentType) {
        this.paymentType = paymentType;
    }

    public boolean isPaid() {
        return paid;
    }

    public void setPaid(boolean paid) {
        this.paid = paid;
    }

    /**
     * Checks if a booking is considered fraudulent: unpaid after its end date.
     * <p>This function is to be run every day by a scheduler in order to automate fraudulent booking tracking.</p>
     * <p>Fraudulent clients have 30 days to pay for a booking, after which their account is deleted.</p>
     * @return <code>true</code> if the booking is unpaid the day after its end date
     */
    public boolean isFraudulent() {
        return LocalDateTime.now().getDayOfYear() >= toDateTime.getDayOfYear()+1 && !paid;
    }

    /**
     * Calculates the price of a booking based on the booking's <code>bookedRoom</code> and their features (in
     * <code>bookedHotelFeatures</code> and <code>bookedRoomFeatures</code>).
     * <p>If the client is subscribed to an agency partnered with the hotel the room belongs to, the total price is
     * discounted by the corresponding percentage in the <code>bookedAgency</code>'s
     * <code>partneredHotelDiscounts</code> map.</p>
     * @return the calculated price value of a booking
     */
    private float calculatePrice() {
        Float bookingAgencyDiscount = bookingAgency == null ? null :
                bookingAgency.getPartneredHotelDiscounts().get(bookedRoom.getHotel());
        return (float) bookedRoom.getHotel().getFeaturesPricing().keySet().stream()
                .filter(hotelFeature -> bookedHotelFeatures.contains(hotelFeature))
                .mapToDouble(this::getScaledHotelFeaturePricing).sum()
                + (float) bookedRoom.getFeaturesPricing().keySet().stream()
                .filter(roomFeature -> bookedRoomFeatures.contains(roomFeature))
                .mapToDouble(this::getScaledRoomFeaturePricing).sum()
                * (1.0f - (bookingAgencyDiscount == null ? 0 : bookingAgencyDiscount));
    }

    /**
     * Adjusts the hotel feature price depending on the feature value and the <code>capacity</code> of the booking's
     * <code>bookedRoom</code>.
     * <p>This method is used to calculate the final price of a booking.</p>
     * @param hotelFeature the hotel feature to adjust the price of
     * @return the adjusted hotel feature price based on capacity
     */
    private float getScaledHotelFeaturePricing(HotelFeature hotelFeature) {
        final float featurePricing = bookedRoom.getHotel().getFeaturesPricing().get(hotelFeature);
        return switch (hotelFeature) {
            case LIMITED_ROOM_SERVICE, BAR, EXTENDED_ROOM_SERVICE, RESTAURANT, SPA ->
                    bookedRoom.getCapacity() * featurePricing;
            default -> featurePricing;
        };
    }

    /**
     * Adjusts the room feature price depending on the feature value and the <code>capacity</code> of the booking's
     * <code>bookedRoom</code>.
     * <p>This method is used to calculate the final price of a booking.</p>
     * @param roomFeature the room feature to adjust the price of
     * @return the adjusted room feature price based on capacity
     */
    private float getScaledRoomFeaturePricing(RoomFeature roomFeature) {
        final float featurePricing = bookedRoom.getFeaturesPricing().get(roomFeature);
        return switch (roomFeature) {
            case BED, DESK -> bookedRoom.getCapacity() * featurePricing;
            default -> featurePricing;
        };
    }

    /**
     * Populates this booking's <code>bookedHotelFeatures</code> and <code>bookedRoomFeatures</code> lists with the
     * <code>room</code> parameter's hotel and room features.
     * @param room the room to populate the booking's features from
     */
    private void populateFeatures(Room room) {
        this.bookedHotelFeatures.addAll(room.getHotel().getFeaturesPricing().keySet());
        this.bookedRoomFeatures.addAll(room.getFeaturesPricing().keySet());
    }
}
