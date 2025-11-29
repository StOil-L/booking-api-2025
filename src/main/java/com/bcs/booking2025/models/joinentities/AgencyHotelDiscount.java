package com.bcs.booking2025.models.joinentities;

import com.bcs.booking2025.models.Agency;
import com.bcs.booking2025.models.Hotel;
import jakarta.persistence.*;

@Entity
@Table(name = "agency_hotel_discount",
        uniqueConstraints = @UniqueConstraint(columnNames = {"agency_id", "hotel_id"}))
public class AgencyHotelDiscount {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "agency_id")
    private Agency agency;

    @ManyToOne(optional = false)
    @JoinColumn(name = "hotel_id")
    private Hotel hotel;

    @Column(nullable = false)
    private float discount;

    protected AgencyHotelDiscount() {}

    public AgencyHotelDiscount(Agency agency, Hotel hotel, float discount) {
        this.agency = agency;
        this.hotel = hotel;
        this.discount = discount;
    }

    public Long getId() { return id; }

    public Agency getAgency() { return agency; }

    public Hotel getHotel() { return hotel; }

    public float getDiscount() { return discount; }

    public void setDiscount(float discount) { this.discount = discount; }
}

