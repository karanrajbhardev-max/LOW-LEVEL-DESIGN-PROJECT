package Adapter;

import java.util.UUID;

public interface PaymentGateWayAdapter {
    boolean pay(UUID ticketId, double amount);
} 