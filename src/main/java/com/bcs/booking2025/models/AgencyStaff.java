package com.bcs.booking2025.models;

import jakarta.persistence.*;

/**
 * Agency staff are users with first and last names, bound to their respective agency.
 * <p>They manage agency rates and approve the addition and removal of partnered hotels.</p>
 * <p>More permissions are planned for agency staff to have in the future.</p>
 */
@Entity
@DiscriminatorValue("AGENCY_STAFF")
public class AgencyStaff extends User {

    @Column(nullable = false)
    private String firstName;

    @Column(nullable = false)
    private String lastName;

    @ManyToOne(optional = false)
    @JoinColumn(name = "agency_id")
    private Agency agency;

    public AgencyStaff() {
        super(UserRole.AGENCY_STAFF);
    }

    public AgencyStaff(String email, String password,
                       String firstName, String lastName,
                       Agency agency) {
        super(email, password, UserRole.AGENCY_STAFF);
        this.firstName = firstName;
        this.lastName = lastName;
        this.agency = agency;
    }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public Agency getAgency() { return agency; }
    public void setAgency(Agency agency) { this.agency = agency; }
}
