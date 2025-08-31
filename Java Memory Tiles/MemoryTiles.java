
import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;

public class MemoryTiles extends JFrame {
    private JPanel gameInfo;
    private JLabel roundLabel;
    private JLabel scoreLabel;
    private JPanel strikesPanel;
    private JLabel[] strikesLabels;
    private TilesBoard tBoard;

    private JButton startButton;

    private final int TOTAL_STRIKES = 3;

    public MemoryTiles() {
        initUI();
    }

    private void initUI() {
        setTitle("Memory Tiles");
        setLayout(new BorderLayout());

        // Add Game Info UI
        gameInfo = new JPanel(new FlowLayout(FlowLayout.CENTER, 60, 0));

        roundLabel = new JLabel();
        gameInfo.add(roundLabel);
        scoreLabel = new JLabel();
        gameInfo.add(scoreLabel);

        strikesPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 1, 0));
        strikesLabels = new JLabel[TOTAL_STRIKES];
        for (int i = 0; i < strikesLabels.length; i++) {
            strikesLabels[i] = new JLabel();
            strikesLabels[i].setHorizontalAlignment(SwingConstants.CENTER);
            strikesLabels[i].setForeground(Color.red);
            strikesLabels[i].setPreferredSize(new Dimension(15, 15));
            strikesLabels[i].setOpaque(true);
            strikesLabels[i].setBackground(Color.white);
            strikesLabels[i].setBorder(BorderFactory.createLineBorder(Color.black));
            strikesPanel.add(strikesLabels[i]);
        }
        gameInfo.add(strikesPanel, BorderLayout.LINE_END);

        add(gameInfo, BorderLayout.PAGE_START);

        // Add Start Button
        JPanel startPanel = new JPanel(new FlowLayout());
        startButton = new JButton();
        startPanel.add(startButton);
        add(startPanel, BorderLayout.PAGE_END);

        // Add Tiles Panel
        tBoard = new TilesBoard(this);
        add(tBoard, BorderLayout.CENTER);
        tBoard.restart();

        setTitle("Memory Tiles");
        //setSize(750, 600);
        pack();
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(null);
    }

    JLabel getRoundLabel() {
        return roundLabel;
    }

    JLabel getScoreLabel() {
        return scoreLabel;
    }

    JLabel[] getStrikesLabels() {
        return strikesLabels;
    }

    JButton getStartButton() {
        return startButton;
    }

    int getTotalStrikes() {
        return TOTAL_STRIKES;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MemoryTiles game = new MemoryTiles();
            game.setVisible(true);
        });
    }
}