import org.code.theater.*;
import org.code.media.*;

/**
 * ImageFilter extends ImagePlus and provides multiple filters
 * that can be applied to images for customization and mood enhancement.
 */
public class ImageFilter extends ImagePlus {

    /** Initializes the image from a file */
    public ImageFilter(String fileName) {
        super(fileName);
    }

    /** Applies sepia tone to the image, used for the logo */
    public void applySepia() {
        Pixel[][] pixels = getImagePixels();
        for (Pixel[] row : pixels) {
            for (Pixel pixel : row) {
                int newRed = (int)(0.393 * pixel.getRed() + 0.769 * pixel.getGreen() + 0.189 * pixel.getBlue());
                int newGreen = (int)(0.349 * pixel.getRed() + 0.686 * pixel.getGreen() + 0.168 * pixel.getBlue());
                int newBlue = (int)(0.272 * pixel.getRed() + 0.534 * pixel.getGreen() + 0.131 * pixel.getBlue());
                pixel.setRed(newRed);
                pixel.setGreen(newGreen);
                pixel.setBlue(newBlue);
            }
        }
    }

    /** Shifts all colors by a specified value, used for Killers */
    public void colorShift(int value) {
        Pixel[][] pixels = getImagePixels();
        for (Pixel[] row : pixels) {
            for (Pixel pixel : row) {
                int newRed = Math.min(255, pixel.getRed() + value);
                int newGreen = Math.min(255, pixel.getGreen() + value);
                int newBlue = Math.min(255, pixel.getBlue() + value);
                pixel.setRed(newRed);
                pixel.setGreen(newGreen);
                pixel.setBlue(newBlue);
            }
        }
    }

    /** Adjusts image contrast by a multiplier, used for Survivors */
    public void adjustContrast(int multiplier) {
        Pixel[][] pixels = getImagePixels();
        for (Pixel[] row : pixels) {
            for (Pixel pixel : row) {
                int newRed = Math.min(255, pixel.getRed() * multiplier);
                int newGreen = Math.min(255, pixel.getGreen() * multiplier);
                int newBlue = Math.min(255, pixel.getBlue() * multiplier);
                pixel.setRed(newRed);
                pixel.setGreen(newGreen);
                pixel.setBlue(newBlue);
            }
        }
    }

    /** Applies a bloody/horror red filter, used for perk images */
    public void horrorRedFilter() {
        Pixel[][] pixels = getImagePixels();
        for (Pixel[] row : pixels) {
            for (Pixel pixel : row) {
                int newRed = Math.min(255, pixel.getRed() + 50);
                int newGreen = pixel.getGreen() / 2;
                int newBlue = pixel.getBlue() / 2;
                pixel.setRed(newRed);
                pixel.setGreen(newGreen);
                pixel.setBlue(newBlue);
            }
        }
    }
}