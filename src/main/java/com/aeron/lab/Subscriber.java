package com.aeron.lab;

import io.aeron.Aeron;
import io.aeron.Subscription;
import org.agrona.concurrent.SigInt;

/**
 * Subscribes to an Aeron channel and receives messages.
 */
public class Subscriber {
    private static final String CHANNEL = "aeron:udp?endpoint=localhost:40123";
    private static final int STREAM_ID = 1001;

    public static void main(String[] args) {
        try (Aeron aeron = Aeron.connect();
             Subscription subscription = aeron.addSubscription(CHANNEL, STREAM_ID)) {

            System.out.println("✓ Subscriber listening on " + CHANNEL);
            System.out.println("✓ Stream ID: " + STREAM_ID);
            System.out.println("✓ Waiting for messages... (Press Ctrl+C to exit)\n");

            int messageCount = 0;
            
            while (!SigInt.isSignalled()) {
                int fragmentsRead = subscription.poll(
                    (buffer, offset, length, header) -> {
                        byte[] data = new byte[length];
                        buffer.getBytes(offset, data);
                        String message = new String(data);
                        System.out.println("[RECEIVED] " + message);
                    },
                    10
                );

                if (fragmentsRead == 0) {
                    Thread.yield();
                }
            }

            System.out.println("\n✓ Subscriber shutting down...");
        }
    }
}