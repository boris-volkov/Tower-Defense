package towerdefense;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

/**
 * Entry point for the Swing-based tower defense demo.
 */
public final class TowerDefense {

    private TowerDefense() {
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Tower Defense (Java)");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setResizable(false);

            GamePanel panel = new GamePanel();
            frame.add(panel);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);

            panel.startGameLoop();
        });
    }
}
