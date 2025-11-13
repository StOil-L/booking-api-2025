package com.bcs.booking2025.models;

/**
 * This enumeration lists the available features a hotel room can have in the Booking API (2025 Edition).
 * <p>The features are correlated to a hotel's star count as follows:
 * <ol start="0">
 *     <li>Base room, bed</li>
 *     <li>Balcony, shower, television</li>
 *     <li>Wi-Fi</li>
 *     <li>Desk</li>
 *     <li>Bathtub</li>
 * </ol>
 * </p>
 * <p>Bed and desk features scale with the room's capacity.</p>
 */
public enum RoomFeature {
    // 0-star
    BASE_ROOM,
    BED, // scales with room capacity
    // 1-star
    BALCONY,
    SHOWER,
    TELEVISION,
    // 2-star
    WIFI,
    // 3-star
    DESK, // scales with room capacity
    // 4-star
    BATHTUB,
    // 5-star
}
