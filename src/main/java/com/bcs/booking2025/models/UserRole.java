package com.bcs.booking2025.models;

/**
 * User roles define the different permissions users have when using the Booking API (2025 Edition).
 * <p>A client can pay for, edit, cancel a booking. They can pay for and cancel a subscription.</p>
 * <p>Hotel staff can approve bookings in their hotel. They can create, edit and delete room listings.</p>
 * <p>Agency staff can adjust agency rates and approve partnered hotels in their agency.</p>
 * <p>A system admin can delete anything in the database.</p>
 */
public enum UserRole {
    CLIENT,
    HOTEL_STAFF,
    AGENCY_STAFF,
    SYSTEM_ADMIN,
}
