package com.bcs.booking2025.models;

import java.time.LocalDateTime;

/**
 * Subscriptions bind together an agency and a subscribing client. A rate interval, alongside a first and last charge
 * date allow for easier tracking of fraudulent subscriptions.
 */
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

    /**
     * Calculates the date at which the client is charged for subscription renewal.
     * @return the next charge date for the client's subscription renewal
     */
    private LocalDateTime getNextChargeDate() {
        return lastChargeDate.plusMonths(rateInterval);
    }

    /**
     * Check if a subscription is fraudulent: if funds are insufficient the day after the next charge date.
     * <p>This function is to be run in a scheduler every day in order to automate fraudulent subscription tracking.</p>
     * <p>Fraudulent clients either before or on the day of the next charge, otherwise their subscription is
     * deleted.</p>
     * @return <code>true</code> if the client's funds are insufficient past the next charge date
     */
    public boolean isFraudulent() {
        return !client.hasSufficientFunds(agency.getSubscriptionRate())
                && LocalDateTime.now().getDayOfYear() >= this.getNextChargeDate().getDayOfYear()+1;
    }
}
