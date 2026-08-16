package com.prabhat.view.map;

import java.awt.Desktop;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

public class GoogleMapsOpener {
    
    // USE THE OFFICIAL GOOGLE MAPS DOMAIN
    private static final String GOOGLE_MAPS_BASE = "https://www.google.com/maps";
    
    /**
     * Opens a specific location in Google Maps
     */
    public static void openInGoogleMaps(String location) throws IOException, URISyntaxException {
        String encodedLocation = URLEncoder.encode(location, StandardCharsets.UTF_8);
        String fullUrl = GOOGLE_MAPS_BASE + "/search/" + encodedLocation;
        
        System.out.println("Opening location: " + location);
        
        if (!openInChrome(fullUrl)) {
            openInDefaultBrowser(fullUrl);
        }
    }
    
    /**
     * Opens directions between two points correctly using /dir/ syntax
     */
    public static void openWithDirections(String fromLocation, String toLocation) throws IOException, URISyntaxException {
    // 1. URL encode the locations
    String encodedFrom = URLEncoder.encode(fromLocation, StandardCharsets.UTF_8);
    String encodedTo = URLEncoder.encode(toLocation, StandardCharsets.UTF_8);
    
    // 2. Use the official Google Maps API URL structure for directions
    // Syntax: https://www.google.com/maps/dir/?api=1&origin=...&destination=...
    String directionsUrl = "https://www.google.com/maps/dir/?api=1&origin=" + encodedFrom + "&destination=" + encodedTo;
    
    System.out.println("Opening Route: " + directionsUrl);
    
    // 3. Open in browser
    if (!openInChrome(directionsUrl)) {
        openInDefaultBrowser(directionsUrl);
    }
}
    
    // --- Helper Methods ---

    private static boolean openInChrome(String url) {
        try {
            String os = System.getProperty("os.name").toLowerCase();
            Runtime runtime = Runtime.getRuntime();
            
            if (os.contains("win")) {
                String[] chromePaths = {
                    "C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe",
                    "C:\\Program Files (x86)\\Google\\Chrome\\Application\\chrome.exe"
                };
                for (String path : chromePaths) {
                    try {
                        runtime.exec(new String[]{path, url});
                        return true;
                    } catch (IOException e) { /* continue */ }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    
    private static void openInDefaultBrowser(String url) throws IOException, URISyntaxException {
        if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
            Desktop.getDesktop().browse(new URI(url));
        } else {
            // Fallback for systems like Linux servers
            String os = System.getProperty("os.name").toLowerCase();
            if (os.contains("win")) Runtime.getRuntime().exec("rundll32 url.dll,FileProtocolHandler " + url);
            else if (os.contains("mac")) Runtime.getRuntime().exec("open " + url);
            else if (os.contains("nix") || os.contains("nux")) Runtime.getRuntime().exec("xdg-open " + url);
        }
    }
}