package com.bcs.booking2025.models;

public enum HotelFeature {
    // 1-star
    LIMITED_DAYTIME_RECEPTION,
    // 2-star
    EXTENDED_DAYTIME_RECEPTION,
    // 3-star
    LIMITED_ROOM_SERVICE, // scales with room capacity
    SEVEN_DAYS_RECEPTION,
    // 4-star
    BAR, // scales with room capacity
    CONCIERGE_SERVICE,
    EXTENDED_ROOM_SERVICE, // scales with room capacity
    RESTAURANT, // scales with room capacity
    TWENTY_FOUR_HOURS_RECEPTION,
    // 5-star
    VALET,
    PORTER,
    SPA, // scales with room capacity
}
