package com.bcs.booking2025.models;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Agency {

    private String name;
    private Map<Hotel, Float> partneredHotelDiscounts;
    private List<Subscription> subscribedClients;

    private float subscriptionRate;

    public Agency() {
    }

    public Agency(String name, float subscriptionRate) {
        this.name = name;
        this.partneredHotelDiscounts = new HashMap<>();
        this.subscribedClients = new ArrayList<>();
        this.subscriptionRate = subscriptionRate;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Map<Hotel, Float> getPartneredHotelDiscounts() {
        return partneredHotelDiscounts;
    }

    public void addPartneredHotelDiscount(Hotel hotel, float discount) {
        if(discount > 0.0 && discount <= 1.0) this.partneredHotelDiscounts.put(hotel, discount);
    }

    public void removePartneredHotelDiscount(Hotel hotel) {
        this.partneredHotelDiscounts.remove(hotel);
    }

    public List<Subscription> getSubscribedClients() {
        return subscribedClients;
    }

    public void addSubscribedClient(Subscription subscription) {
        this.subscribedClients.add(subscription);
    }

    public void removeSubscribedClient(Subscription subscription) {
        this.subscribedClients.remove(subscription);
    }

    public float getSubscriptionRate() {
        return subscriptionRate;
    }

    public void setSubscriptionRate(float subscriptionRate) {
        this.subscriptionRate = subscriptionRate;
    }
}
