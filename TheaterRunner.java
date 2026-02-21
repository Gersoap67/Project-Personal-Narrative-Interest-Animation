import org.code.theater.*;
import org.code.media.*;

/**
 * Runs the entire animation by initializing and displaying each scene.
 * Plays SceneOne followed by SceneTwo.
 */
public class TheaterRunner {
    public static void main(String[] args) {

        // Initialize scenes
        SceneOne scene1 = new SceneOne();
        SceneTwo scene2 = new SceneTwo();

        // Draw each scene
        scene1.drawScene();
        scene2.drawScene();

        // Play scenes using Theater API
        Theater.playScenes(scene1, scene2);
    }
}