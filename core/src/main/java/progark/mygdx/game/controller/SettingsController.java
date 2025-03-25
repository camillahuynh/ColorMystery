package progark.mygdx.game.controller;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.math.Vector3;

import progark.mygdx.game.manager.MusicManager;
import progark.mygdx.game.view.SettingsView;

public class SettingsController {
    private final SettingsView settingsView;
    private OrthographicCamera camera;

    public SettingsController(SettingsView settingsView) {
        this.settingsView = settingsView;
        camera = new OrthographicCamera(); // endre til at camera hentes fra state?
    }

    public void handleInput() {
        if (Gdx.input.justTouched()) {
            Vector3 touchPosition = new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0);
            camera.unproject(touchPosition);

            if (settingsView.getToggleMusicBounds().contains(touchPosition.x, touchPosition.y)) {
                MusicManager.getInstance().toggleMusic();
            }

            if (settingsView.getToggleColorBlindBounds().contains(touchPosition.x, touchPosition.y)) {
                System.out.print("Colorblind mode changed."); // placeholder for colorblind mode handling
            }

            if (settingsView.getCrossButtonBounds().contains(touchPosition.x, touchPosition.y)) {
                System.out.println("Closing settings.."); // placeholder for state handling
                // state.getStateManager().returnToPreviousState();
            }
        }
    }
}
