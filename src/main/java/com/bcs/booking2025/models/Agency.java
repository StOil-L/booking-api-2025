package com.bcs.booking2025.models;

import com.bcs.booking2025.models.joinentities.AgencyHotelDiscount;
import com.bcs.booking2025.utils.Constants;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * An agency has a name and is partnered with hotels, with each having their own discount.
 * They are involved in subscriptions and have their own rate, which subscribing clients need to pay for.
 */
@Entity
@Table(name = "agency")
public class Agency {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    /**
     * Mapping for Map<Hotel, Float> requires a join entity:
     * AgencyHotelDiscount holds (agency_id, hotel_id, discount)
     */
    @OneToMany(
            mappedBy = "agency",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    @MapKey(name = "hotel")  // use the hotel relation as map key
    private final Map<Hotel, AgencyHotelDiscount> partneredHotelDiscounts = new HashMap<>();

    @OneToMany(
            mappedBy = "agency",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private final List<Subscription> subscribedClients = new ArrayList<>();

    @Column(nullable = false, precision = Constants.DECIMAL_PRECISION)
    private float subscriptionRate;

    public Agency() {}

    public Agency(String name, float subscriptionRate) {
        this.name = name;
        this.subscriptionRate = subscriptionRate;
    }

    public Long getId() { return id; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    // Convert internal join-entity map → exposed Map<Hotel, Float>
    @Transient
    public Map<Hotel, Float> getPartneredHotelDiscounts() {
        Map<Hotel, Float> result = new HashMap<>();
        partneredHotelDiscounts.forEach(
                (hotel, partneredHotelDiscount) -> result.put(hotel,
                        partneredHotelDiscount.getDiscount())
        );
        return result;
    }

    public void addPartneredHotelDiscount(Hotel hotel, float discount) {
        if (discount <= 0.0f || discount > 1.0f) return;

        AgencyHotelDiscount partneredHotelDiscount = new AgencyHotelDiscount(this, hotel, discount);
        partneredHotelDiscounts.put(hotel, partneredHotelDiscount);
    }

    public void removePartneredHotelDiscount(Hotel hotel) {
        partneredHotelDiscounts.remove(hotel);
    }

    public List<Subscription> getSubscribedClients() {
        return subscribedClients;
    }

    public void addSubscribedClient(Subscription subscription) {
        subscription.setAgency(this);
        subscribedClients.add(subscription);
    }

    public void removeSubscribedClient(Subscription subscription) {
        subscribedClients.remove(subscription);
        subscription.setAgency(null);
    }

    public float getSubscriptionRate() {
        return subscriptionRate;
    }

    public void setSubscriptionRate(float subscriptionRate) {
        this.subscriptionRate = subscriptionRate;
    }
}