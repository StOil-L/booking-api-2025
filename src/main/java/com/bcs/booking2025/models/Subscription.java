package com.bcs.booking2025.models;

import java.time.LocalDateTime;

public class Subscription {

    private Client client;
    private Agency agency;

    private int rateInterval;

    private LocalDateTime firstChargeDate;
    private LocalDateTime lastChargeDate;

    public Subscription() {
    }

    public Subscription(Client client, Agency agency, int rateInterval) {
        this.client = client;
        this.agency = agency;
        this.rateInterval = rateInterval;
        LocalDateTime now = LocalDateTime.now().toLocalDate().atTime(0, 0, 0);
        this.firstChargeDate = now;
        this.lastChargeDate = now;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public Agency getAgency() {
        return agency;
    }

    public void setAgency(Agency agency) {
        this.agency = agency;
    }

    public int getRateInterval() {
        return rateInterval;
    }

    public void setRateInterval(int rateInterval) {
        this.rateInterval = rateInterval;
    }

    public LocalDateTime getFirstChargeDate() {
        return firstChargeDate;
    }

    public void setFirstChargeDate(LocalDateTime firstChargeDate) {
        this.firstChargeDate = firstChargeDate;
    }

    public LocalDateTime getLastChargeDate() {
        return lastChargeDate;
    }

    public void setLastChargeDate(LocalDateTime lastChargeDate) {
        this.lastChargeDate = lastChargeDate;
    }

    public LocalDateTime getNextChargeDate() {
        return lastChargeDate.plusMonths(rateInterval);
    }

    public boolean isFraudulent() {
        return !client.hasSufficientFunds(agency.getSubscriptionRate())
                && LocalDateTime.now().getDayOfYear() == this.getNextChargeDate().getDayOfYear()+1;
    }
}
