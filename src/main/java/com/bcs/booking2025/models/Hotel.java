package com.bcs.booking2025.models;

import jakarta.persistence.*;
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
@Entity
public class Hotel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String street;

    @Column(nullable = false)
    private String city;

    @Column(nullable = false)
    private String country;

    @Column(nullable = false)
    private int zipCode;

    @Column(nullable = false)
    private int starCount;

    @OneToMany(
            mappedBy = "hotel",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<Room> rooms = new ArrayList<>();

    @ElementCollection
    @CollectionTable(
            name = "hotel_feature_pricing",
            joinColumns = @JoinColumn(name = "hotel_id")
    )
    @MapKeyEnumerated(EnumType.STRING)
    @MapKeyColumn(name = "feature")
    @Column(name = "price")
    private Map<HotelFeature, Float> featuresPricing = new EnumMap<>(HotelFeature.class);

    public Hotel() {}

    public Hotel(String name, String street, String city, String country,
                 int zipCode, int starCount) {

        this.name = name;
        this.street = street;
        this.city = city;
        this.country = country;
        this.zipCode = zipCode;

        // JPA-safe clamping (Math.clamp doesn't exist in Java 17)
        this.starCount = Math.max(0, Math.min(5, starCount));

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
