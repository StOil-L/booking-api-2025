package com.bcs.booking2025.models;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/**
 * A hotel has a name and address (broken down in street, city, zip code and country). It is the sole owner of its
 * rooms.
 * <p>Although not linked, a hotel's star count and features are correlated. More information is available in the
 * documentation of {@link com.bcs.booking2025.models.HotelFeature}.</p>
 */
public class Hotel {

    private String name;
    private String street;
    private String city;
    private String country;
    private int zipCode;

    private int starCount;
    private List<Room> rooms;
    private Map<HotelFeature, Float> featuresPricing;

    public Hotel() {
    }

    public Hotel(String name, String street, String city, String country, int zipCode, int starCount) {
        this.name = name;
        this.street = street;
        this.city = city;
        this.country = country;
        this.zipCode = zipCode;
        this.starCount = Math.clamp(starCount, 0, 5);
        this.rooms = new ArrayList<>();
        this.featuresPricing = new EnumMap<>(HotelFeature.class);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public int getZipCode() {
        return zipCode;
    }

    public void setZipCode(int zipCode) {
        this.zipCode = zipCode;
    }

    public int getStarCount() {
        return starCount;
    }

    public void setStarCount(int starCount) {
        this.starCount = starCount;
    }

    public List<Room> getRooms() {
        return rooms;
    }

    public void setRooms(List<Room> rooms) {
        this.rooms = rooms;
    }

    public void addRoom(Room room) {
        this.rooms.add(room);
    }

    public void removeRoom(Room room) {
        this.rooms.remove(room);
    }

    public Map<HotelFeature, Float> getFeaturesPricing() {
        return featuresPricing;
    }

    public void addFeature(HotelFeature hotelFeature, float price) {
        this.featuresPricing.put(hotelFeature, price);
    }

    public void removeFeature(HotelFeature hotelFeature) {
        this.featuresPricing.remove(hotelFeature);
    }
}
