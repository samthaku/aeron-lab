package com.aeron.lab;

import io.aeron.Aeron;
import io.aeron.Publication;
import org.agrona.concurrent.UnsafeBuffer;

import java.nio.ByteBuffer;

/**
 * Publishes messages to an Aeron channel.
 */
public class Publisher {
    private static final String CHANNEL = "aeron:udp?endpoint=localhost:40123";
    private static final int STREAM_ID = 1001;

    public static void main(String[] args) throws InterruptedException {
        try (Aeron aeron = Aeron.connect()) {
            Publication publication = aeron.addPublication(CHANNEL, STREAM_ID);
            
            System.out.println("Publisher connected to " + CHANNEL);
            System.out.println("Waiting for subscribers...");
            
            // Wait a bit for subscribers to connect
            Thread.sleep(2000);

            UnsafeBuffer buffer = new UnsafeBuffer(ByteBuffer.allocateDirect(256));
            
            for (int i = 0; i < 10; i++) {
                String message = "Message " + i + " from Publisher";
                buffer.putBytes(0, message.getBytes());
                
                long result = publication.offer(buffer, 0, message.length());
                
                if (result > 0) {
                    System.out.println("[" + i + "] Published: " + message);
                } else if (result == Publication.BACK_PRESSURED) {
                    System.out.println("[" + i + "] Back pressured, retrying...");
                    i--;
                } else if (result == Publication.NOT_CONNECTED) {
                    System.out.println("[" + i + "] Not connected to subscribers, retrying...");
                    i--;
                } else {
                    System.out.println("[" + i + "] Offer failed: " + result);
                    i--;
                }
                
                Thread.sleep(500);
            }
            
            System.out.println("\n✓ Publisher completed successfully.");
        }
    }
}