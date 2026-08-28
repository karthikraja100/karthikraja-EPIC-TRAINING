package ff;

import java.io.InputStream;
import java.net.URI;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

public class SimpleQRCode {

    public static void main(String[] args) {
        // 1. Your Google Forms URL
        String targetUrl = "https://forms.gle/SSfF6XKeYS3PL6w6A";
        
        // 2. The name of the file it will create
        String fileName = "GoogleFormDA-QR.png";

        try {
            System.out.println("Connecting to QR API to generate image...");
            
            // Encode your URL so it's safe to send over the internet
            String encodedUrl = URLEncoder.encode(targetUrl, "UTF-8");
            
            // We use a free, public API that generates QR codes instantly
            String apiEndpoint = "https://api.qrserver.com/v1/create-qr-code/?size=300x300&data=" + encodedUrl;
            
            // Create a web connection
            URL url = new URI(apiEndpoint).toURL();
            
            // Download the image and save it directly to your Eclipse project folder
            try (InputStream in = url.openStream()) {
                Path outputPath = Paths.get(fileName);
                Files.copy(in, outputPath, StandardCopyOption.REPLACE_EXISTING);
                
                System.out.println("Success! Your QR code is ready.");
                System.out.println("Saved at: " + outputPath.toAbsolutePath());
            }

        } catch (Exception e) {
            System.err.println("An error occurred: " + e.getMessage());
        }
    }
}
