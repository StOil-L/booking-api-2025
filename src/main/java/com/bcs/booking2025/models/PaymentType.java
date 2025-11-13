package com.bcs.booking2025.models;

/**
 * A payment type is used as part of a booking's payment status.
 * <p>The booking client can pay online immediately as they book a room, or pay during reception with the help of a
 * hotel's staff.</p>
 */
public enum PaymentType {
    IMMEDIATE_ONLINE,
    PAYMENT_DURING_RECEPTION,
}
