package Adapter;

import java.util.UUID;
import java.util.Random;

public class RazorPayAdapter implements PaymentGateWayAdapter {
    
    @Override
    public boolean pay(UUID ticketId, double amount) {
        // Simulate payment processing
        System.out.println("[ADAPTER] RazorPayAdapter processing payment for ticket: " + ticketId + " amount: " + amount);
        
        // Simulate 90% success rate
        Random random = new Random();
        boolean success = random.nextDouble() < 0.9;
        
        System.out.println("[ADAPTER] RazorPayAdapter payment result: " + (success ? "SUCCESS" : "FAILED"));
        
        return success;
    }
} 