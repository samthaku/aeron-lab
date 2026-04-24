package com.aeron.lab;

import io.aeron.driver.MediaDriver;

/**
 * Launches an embedded Aeron Media Driver for pub/sub communication.
 */
public class MediaDriverLauncher {
    public static void main(String[] args) throws Exception {
        final MediaDriver.Context ctx = new MediaDriver.Context();
        
        try (MediaDriver mediaDriver = MediaDriver.launch(ctx)) {
            System.out.println("Media Driver launched. Press Ctrl+C to exit.");
            System.out.println("Aerondir: " + mediaDriver.aeronDirectory());
            
            Thread.currentThread().join();
        }
    }
}