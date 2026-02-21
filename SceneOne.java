import org.code.theater.*;
import org.code.media.*;

/**
 * SceneOne displays the introduction of the animation including
 * the logo, Killers, and Survivors images. 
 */
public class SceneOne extends Scene {

    private ImageFilter logo;       // Logo image
    private ImageFilter killers;    // Killers image
    private ImageFilter survivors;  // Survivors image

    /** Initializes all images for the intro scene */
    public SceneOne() {
        logo = new ImageFilter("tally.jpg");
        killers = new ImageFilter("Screenshot-2026-02-10-103425.png");
        survivors = new ImageFilter("hDXlZoseuqOws9wyLWRJetk_4dcgInuXi6z34qkEFyQcaJOyZ2rQ2FVtKBKO93CsEX3WgnV9i5-l2GVfgH-mUA.jpg");
    }

    /** Draws the full scene by showing the intro and side images */
    public void drawScene() {
        drawIntroScene();
        drawSideScene();
    }

    /** Displays the logo with sepia filter and introductory text */
    private void drawIntroScene() {
        clear("black");

        setTextHeight(30);
        setTextColor("Red");
        setTextStyle(Font.MONO, FontStyle.BOLD);

        drawText("Short Intro to", 80, 50);
        drawText("Dead by Daylight", 50, 80);

        // Apply sepia filter to logo and display it
        logo.applySepia();
        drawImage(logo, 80, 100, 250);
        pause(2);
    }

    /** Shows the Killers and Survivors images with filters */
    private void drawSideScene() {
        clear("black");

        // Killers image with color shift filter
        killers.colorShift(50);
        drawImage(killers, 120, 50, 150);
        drawText("Killers", 120, 40);

        // Survivors image with contrast adjustment filter
        survivors.adjustContrast(2);
        drawImage(survivors, 50, 250, 300);
        drawText("Survivors", 120, 250);

        pause(3);
    }
}