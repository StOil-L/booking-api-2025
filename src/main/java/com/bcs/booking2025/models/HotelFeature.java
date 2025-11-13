package com.bcs.booking2025.models;

/**
 * This enumeration lists the available features a hotel can have in the Booking API (2025 Edition).
 * <p>The features are correlated to a hotel's star count as follows:
 * <ol>
 *     <li>Limited daytime reception</li>
 *     <li>Extended daytime reception</li>
 *     <li>Limited room service, seven day reception</li>
 *     <li>Bar, concierge service, extended room service, restaurant, 24 hour reception</li>
 *     <li>Valet, porter, spa</li>
 * </ol>
 * </p>
 * <p>Room service, bar, restaurant and spa features scale with the room's capacity.</p>
 */
public enum HotelFeature {
    // 1-star
    LIMITED_DAYTIME_RECEPTION,
    // 2-star
    EXTENDED_DAYTIME_RECEPTION,
    // 3-star
    LIMITED_ROOM_SERVICE, // scales with room capacity
    SEVEN_DAY_RECEPTION,
    // 4-star
    BAR, // scales with room capacity
    CONCIERGE_SERVICE,
    EXTENDED_ROOM_SERVICE, // scales with room capacity
    RESTAURANT, // scales with room capacity
    TWENTY_FOUR_HOUR_RECEPTION,
    // 5-star
    VALET,
    PORTER,
    SPA, // scales with room capacity
}
