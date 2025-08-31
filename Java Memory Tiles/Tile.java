import java.awt.Dimension;
import java.awt.Image;
import javax.swing.*;

public class Tile extends JButton {

    private Tile matching;
    private ImageIcon faceDown, faceUp;
    private boolean showed;
    private boolean matched;

    public static final int SIZE = 60;

    public Tile(int shape, Tile matching) {
        this.faceDown = new ImageIcon(
                new ImageIcon("images/hidden.png").getImage().getScaledInstance(SIZE, SIZE, Image.SCALE_DEFAULT));
        this.faceUp = new ImageIcon(new ImageIcon("images/revealed/card" + shape + ".png").getImage()
                .getScaledInstance(SIZE, SIZE, Image.SCALE_DEFAULT));
        this.matching = matching;
        this.showed = false;
        this.matched = false;

        setPreferredSize(new Dimension(SIZE, SIZE));
    }

    public void setMatching(Tile matching) {
        this.matching = matching;
    }

    public boolean isShown() {
        return showed;
    }

    public void setShowed(boolean show) {
        // Reveal tile
        if (show) {
            this.setIcon(faceUp);
            this.setDisabledIcon(faceUp);
            this.setEnabled(false);
            this.showed = true;
        } else {
            this.setIcon(faceDown);
            this.setDisabledIcon(faceDown);
            this.setEnabled(true);
            this.showed = false;
        }
    }

    public boolean matches(Tile other) {
        if (this.matching == other) {
            return true;
        }

        return false;
    }

    public void setMatched(boolean matched) {
        this.matched = matched;
    }

    public boolean getMatched() {
        return matched;
    }
}
