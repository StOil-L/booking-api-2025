package com.bcs.booking2025.models;

import java.time.LocalDateTime;
import java.util.List;

public class Booking {

    private Room bookedRoom;
    private Client bookingClient;
    private List<HotelFeature> bookedHotelFeatures;
    private List<RoomFeature> bookedRoomFeatures;
    private Agency bookingAgency;

    private LocalDateTime fromDateTime;
    private LocalDateTime toDateTime;
    private float price;

    private PaymentType paymentType;
    private boolean paid;

    public Booking() {
    }

    public Booking(Room bookedRoom, Client bookingClient, Agency bookingAgency,
                   LocalDateTime fromDateTime, LocalDateTime toDateTime, PaymentType paymentType) {
        this.bookedRoom = bookedRoom;
        this.bookingClient = bookingClient;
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

    public boolean isFraudulent() {
        return LocalDateTime.now().getDayOfYear() >= toDateTime.getDayOfYear()+1 && !paid;
    }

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

    private float getScaledHotelFeaturePricing(HotelFeature hotelFeature) {
        final float featurePricing = bookedRoom.getHotel().getFeaturesPricing().get(hotelFeature);
        return switch (hotelFeature) {
            case LIMITED_ROOM_SERVICE, BAR, EXTENDED_ROOM_SERVICE, RESTAURANT, SPA ->
                    bookedRoom.getCapacity() * featurePricing;
            default -> featurePricing;
        };
    }

    private float getScaledRoomFeaturePricing(RoomFeature roomFeature) {
        final float featurePricing = bookedRoom.getFeaturesPricing().get(roomFeature);
        return switch (roomFeature) {
            case BED, DESK -> bookedRoom.getCapacity() * featurePricing;
            default -> featurePricing;
        };
    }

    private void populateFeatures(Room room) {
        this.bookedHotelFeatures.addAll(room.getHotel().getFeaturesPricing().keySet());
        this.bookedRoomFeatures.addAll(room.getFeaturesPricing().keySet());
    }
}
