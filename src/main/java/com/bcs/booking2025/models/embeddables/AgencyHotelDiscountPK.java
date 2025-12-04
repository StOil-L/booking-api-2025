package com.bcs.booking2025.models.embeddables;

import com.bcs.booking2025.models.Agency;
import com.bcs.booking2025.models.Hotel;
import jakarta.persistence.Embeddable;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Embeddable
public class AgencyHotelDiscountPK {
    @ManyToOne(optional = false)
    @JoinColumn(name = "agency_id")
    private Agency agency;
    @ManyToOne(optional = false)
    @JoinColumn(name = "hotel_id")
    private Hotel hotel;

    protected AgencyHotelDiscountPK() {}

    public AgencyHotelDiscountPK(Agency agency, Hotel hotel) {
        this.agency = agency;
        this.hotel = hotel;
    }

    public Agency getAgency() {
        return agency;
    }

    public void setAgency(Agency agency) {
        this.agency = agency;
    }

    public Hotel getHotel() {
        return hotel;
    }

    public void setHotel(Hotel hotel) {
        this.hotel = hotel;
    }
}
