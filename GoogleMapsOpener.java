package com.prabhat.view.map;

import java.awt.Desktop;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

/**
 * Utility class to open locations in Google Maps using Google Chrome
 */
public class GoogleMapsOpener {
    
    private static final String GOOGLE_MAPS_URL = "https://www.google.com/maps/search/?api=1&query=";
    
    /**
     * Opens the specified location in Google Maps using the default browser (preferably Chrome)
     */
    public static void openInGoogleMaps(String location) throws IOException, URISyntaxException {
        String encodedLocation = URLEncoder.encode(location, StandardCharsets.UTF_8);
        String fullUrl = GOOGLE_MAPS_URL + encodedLocation;
        
        System.out.println("Opening location in Google Maps: " + location);
        System.out.println("URL: " + fullUrl);
        
        // Try to open in Chrome specifically first, then fall back to default browser
        if (!openInChrome(fullUrl)) {
            openInDefaultBrowser(fullUrl);
        }
    }
    
    /**
     * Attempts to open the URL specifically in Google Chrome
     */
    private static boolean openInChrome(String url) {
        try {
            String os = System.getProperty("os.name").toLowerCase();
            Runtime runtime = Runtime.getRuntime();
            
            if (os.contains("win")) {
                // Windows - try Chrome paths
                String[] chromePaths = {
                    "C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe",
                    "C:\\Program Files (x86)\\Google\\Chrome\\Application\\chrome.exe",
                    "chrome"
                };
                
                for (String chromePath : chromePaths) {
                    try {
                        runtime.exec(new String[]{chromePath, url});
                        System.out.println("Opened in Chrome: " + chromePath);
                        return true;
                    } catch (IOException e) {
                        // Try next path
                    }
                }
                
            } else if (os.contains("mac")) {
                // macOS
                try {
                    runtime.exec(new String[]{"open", "-a", "Google Chrome", url});
                    System.out.println("Opened in Chrome on macOS");
                    return true;
                } catch (IOException e) {
                    // Fall back to default browser
                }
                
            } else if (os.contains("nix") || os.contains("nux")) {
                // Linux
                String[] chromeCommands = {"google-chrome", "chrome", "chromium-browser", "chromium"};
                
                for (String chromeCommand : chromeCommands) {
                    try {
                        runtime.exec(new String[]{chromeCommand, url});
                        System.out.println("Opened in Chrome on Linux: " + chromeCommand);
                        return true;
                    } catch (IOException e) {
                        // Try next command
                    }
                }
            }
            
        } catch (Exception e) {
            System.err.println("Error trying to open in Chrome: " + e.getMessage());
        }
        
        return false;
    }
    
    /**
     * Opens the URL in the default browser as fallback
     */
    private static void openInDefaultBrowser(String url) throws IOException, URISyntaxException {
        if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
            Desktop.getDesktop().browse(new URI(url));
            System.out.println("Opened in default browser");
        } else {
            // Fallback for systems where Desktop is not supported
            String os = System.getProperty("os.name").toLowerCase();
            Runtime runtime = Runtime.getRuntime();
            
            if (os.contains("win")) {
                runtime.exec("rundll32 url.dll,FileProtocolHandler " + url);
            } else if (os.contains("mac")) {
                runtime.exec("open " + url);
            } else if (os.contains("nix") || os.contains("nux")) {
                runtime.exec("xdg-open " + url);
            } else {
                throw new IOException("Cannot open browser on this operating system");
            }
            
            System.out.println("Opened using system command");
        }
    }
    
    /**
     * Opens location with specific Google Maps features
     */
    public static void openWithDirections(String fromLocation, String toLocation) throws IOException, URISyntaxException {
        String encodedFrom = URLEncoder.encode(fromLocation, StandardCharsets.UTF_8);
        String encodedTo = URLEncoder.encode(toLocation, StandardCharsets.UTF_8);
        String directionsUrl = "https://www.google.com/maps/dir/" + encodedFrom + "/" + encodedTo;
        
        if (!openInChrome(directionsUrl)) {
            openInDefaultBrowser(directionsUrl);
        }
    }
    
    /**
     * Opens location in satellite view
     */
    public static void openInSatelliteView(String location) throws IOException, URISyntaxException {
        String encodedLocation = URLEncoder.encode(location, StandardCharsets.UTF_8);
        String satelliteUrl = GOOGLE_MAPS_URL + encodedLocation + "&t=k"; // t=k for satellite view
        
        if (!openInChrome(satelliteUrl)) {
            openInDefaultBrowser(satelliteUrl);
        }
    }
}