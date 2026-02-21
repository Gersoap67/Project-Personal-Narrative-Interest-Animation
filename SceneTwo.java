import org.code.theater.*;
import org.code.media.*;

/**
 * SceneTwo displays each character with their perk images and names.
 * The perk images use a bloody filter to match the horror theme.
 * 2D arrays store character names and their perk names for looping.
 */
public class SceneTwo extends Scene {

    private String[] characterNames;        // Names of the characters
    private ImageFilter[][] characterPerks; // Images for each character's perks
    private String[][] perkNames;           // Names of each character's perks

    /** Initializes character names, perk images, and perk names */
    public SceneTwo() {
        characterNames = new String[] { "Dwight", "Meg", "Claudette", "Jake", "Trapper", "Wraith", "Hillbilly" };

        // Perk images for each character
        characterPerks = new ImageFilter[][] {
            { new ImageFilter("Screenshot-2026-02-10-102214.png") },
            { new ImageFilter("Screenshot-2026-02-10-102502.png") },
            { new ImageFilter("Screenshot-2026-02-10-102805.png") },
            { new ImageFilter("Screenshot-2026-02-10-103025.png") },
            { new ImageFilter("Screenshot-2026-02-10-103552.png") },
            { new ImageFilter("Screenshot-2026-02-10-103720.png") },
            { new ImageFilter("Screenshot-2026-02-10-104005.png") }
        };

        // Each character has 3 perks
        perkNames = new String[][] {
            { "Bond", "Prove Thyself", "Leader" },
            { "Quick & Quiet", "Sprint Burst", "Adrenaline" },
            { "Empathy", "Botany Knowledge", "Self Care" },
            { "Saboteur", "Calm Spirit", "Iron Will" },
            { "Unnerving Presence", "Brutal Strength", "Agitation" },
            { "Shadowborn", "Predator", "Bloodhound" },
            { "Lightborn", "Enduring", "Tinkerer" }
        };
    }

    /** Draws all characters with their perk images and perk names below the image */
    public void drawScene() {
        for (int i = 0; i < characterNames.length; i++) {
            clear("black");

            // Draw character name at the top
            setTextHeight(35);
            setTextColor("red");
            setTextStyle(Font.MONO, FontStyle.BOLD);
            drawText(characterNames[i], 120, 60);

            drawText("Perks:", 50, 230);

            // Draw perk image and apply bloody filter
            ImageFilter perkImage = characterPerks[i][0];
            int imageX = 50;
            int imageY = 100;
            int imageHeight = 300;

            perkImage.horrorRedFilter();
            drawImage(perkImage, imageX, imageY, imageHeight);

            // Draw the perk names just under the image
            setTextHeight(25);
            setTextColor("white");
            int startY = imageY + imageHeight - 120; // Position names under the image
            for (int j = 0; j < perkNames[i].length; j++) {
                drawText(perkNames[i][j], 80, startY + j * 30);
            }

            pause(3); // Pause to allow viewer to see the scene
        }
    }
}