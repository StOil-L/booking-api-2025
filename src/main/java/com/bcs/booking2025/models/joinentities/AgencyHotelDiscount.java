package com.bcs.booking2025.models.joinentities;

import com.bcs.booking2025.models.Agency;
import com.bcs.booking2025.models.Hotel;
import com.bcs.booking2025.models.embeddables.AgencyHotelDiscountPK;
import com.bcs.booking2025.utils.Constants;
import jakarta.persistence.*;

@Entity
@Table(name = "agency_hotel_discount",
        uniqueConstraints = @UniqueConstraint(columnNames = {"agency_id", "hotel_id"}))
public class AgencyHotelDiscount {

    @EmbeddedId
    private AgencyHotelDiscountPK primaryKey;

    @Column(nullable = false, precision = Constants.DECIMAL_PRECISION)
    private float discount;

    protected AgencyHotelDiscount() {}

    public AgencyHotelDiscount(Agency agency, Hotel hotel, float discount) {
        this.primaryKey = new AgencyHotelDiscountPK(agency, hotel);
        this.discount = discount;
    }

    public Agency getAgency() { return this.primaryKey.getAgency(); }

    public Hotel getHotel() { return this.primaryKey.getHotel(); }

    public float getDiscount() { return discount; }

    public void setDiscount(float discount) { this.discount = discount; }
}

