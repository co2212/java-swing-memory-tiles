import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

import javax.swing.*;

public class TilesBoard extends JPanel implements ActionListener {
    private JLabel roundLabel;
    private JLabel scoreLabel;
    private JLabel[] strikesLabels;
    private JButton startButton;
    private ArrayList<Tile> tiles;

    private int round, score, strikes, matched, pairs;
    private boolean gameOn;
    private Tile toMatch;
    private int totalStrikes;

    private Timer showAllTimer;
    private Timer winTimer;
    private Timer mismatchTimer;

    private final int BORDER_SIZE = 3;
    private final int TOTAL_ROWS = 8;
    private final int TOTAL_COLS = 11;
    private final int GAPS = 10;
    private final int BOARD_WIDTH = TOTAL_COLS * (Tile.SIZE + GAPS);
    private final int BOARD_HEIGHT = TOTAL_ROWS * (Tile.SIZE + GAPS);
    private final Color BACKGROUND_COLOR = new Color(73, 160, 252);

    public TilesBoard(MemoryTiles parent) {
        initBoard(parent);
    }

    private void initBoard(MemoryTiles parent) {
        setFocusable(true);
        setBackground(BACKGROUND_COLOR);
        setBorder(BorderFactory.createLineBorder(getBackground().darker(), BORDER_SIZE));
        setLayout(new GridLayout(TOTAL_ROWS, TOTAL_COLS, GAPS, GAPS));
        setPreferredSize(new Dimension(BOARD_WIDTH, BOARD_HEIGHT));

        this.roundLabel = parent.getRoundLabel();
        this.scoreLabel = parent.getScoreLabel();
        this.strikesLabels = parent.getStrikesLabels();
        this.startButton = parent.getStartButton();
        this.totalStrikes = parent.getTotalStrikes();
        tiles = new ArrayList<>();

        TimerListener timerListener = new TimerListener();
        showAllTimer = new Timer(3000, timerListener);
        showAllTimer.setRepeats(false);
        showAllTimer.setActionCommand("s");

        mismatchTimer = new Timer(2000, timerListener);
        mismatchTimer.setRepeats(false);
        mismatchTimer.setActionCommand("m");

        winTimer = new Timer(2000, timerListener);
        winTimer.setRepeats(false);
        winTimer.setActionCommand("p");

        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (gameOn) {
                    restart();
                } else {
                    System.out.println("Game start");
                    start();
                }
            }
        });
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Tile pressed = (Tile) e.getSource();
        pressed.setShowed(true);

        if (toMatch == null) {
            toMatch = pressed;
        } else {
            checkChoice(pressed);
        }
    }

    private void start() {
        gameOn = true;
        startButton.setText("RESTART");
        nextRound();
    }

    private void nextRound() {
        round++;
        matched = 0;
        roundLabel.setText("Round: " + round);
        pairs = round + 2;
        System.out.println(pairs);

        Tile tile1;
        Tile tile2;
        for (int i = 1; i <= pairs; i++) {
            tile1 = new Tile(i, null);
            tile2 = new Tile(i, tile1);
            tile1.setMatching(tile2);

            tiles.add(tile1);
            tiles.add(tile2);
        }
        Collections.shuffle(tiles);

        displayTiles();
        setShowAll(true);
        toMatch = null;
        showAllTimer.start();
    }

    private void checkChoice(Tile pressed) {
        if (pressed.matches(toMatch)) {
            score++;
            matched++;
            scoreLabel.setText("Score: " + score);
            pressed.setMatched(true);
            toMatch.setMatched(true);
            if (matched == pairs) {
                setBackground(Color.GREEN.brighter());
                winTimer.start();
            }
        } else {
            strikesLabels[strikes].setText("X");
            strikes++;
            if (strikes == totalStrikes) {
                endGame();
                return;
            }

            setBackground(Color.RED.brighter());
            for (Tile t : tiles)
                t.setEnabled(false);
            mismatchTimer.start();
        }

        toMatch = null;
    }

    private void endGame() {
        setBackground(Color.GRAY);
        setShowAll(true);
        JOptionPane.showMessageDialog(this, "Game over!\nFinal score: " + score + "\nTotal Rounds: " + round,
                "Game Over", JOptionPane.PLAIN_MESSAGE);
    }

    private void displayTiles() {
        int[] tilePos = RandNoDupe.generateUniqueNumbers(tiles.size(), 1, TOTAL_ROWS * TOTAL_COLS);
        Arrays.sort(tilePos);
        int tilesIndex = 0;

        for (int i = 1; i <= TOTAL_ROWS * TOTAL_COLS; i++) {
            if (Arrays.binarySearch(tilePos, i) >= 0) {
                add(tiles.get(tilesIndex));
                tiles.get(tilesIndex).addActionListener(this);
                tilesIndex++;
            } else {
                add(new JLabel());
            }
        }
    }

    public void restart() {
        gameOn = false;
        clearBoard();
        round = 0;
        score = 0;
        matched = 0;
        strikes = 0;
        pairs = 0;
        gameOn = false;

        setBackground(BACKGROUND_COLOR);
        roundLabel.setText("Round: " + round);
        scoreLabel.setText("Score: " + score);
        for (JLabel s : strikesLabels)
            s.setText("");
        startButton.setText("START");
    }

    private void clearBoard() {
        removeAll();
        repaint();
        tiles.clear();
    }

    private void setShowAll(boolean enabled) {
        for (Tile t : tiles) {
            t.setShowed(enabled);
        }
    }

    class TimerListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            System.out.println("Command: " + e.getActionCommand());
            if (e.getActionCommand().equals("s")) {
                setShowAll(false);
            } else if (e.getActionCommand().equals("m")) {
                setBackground(BACKGROUND_COLOR);
                for (Tile t : tiles) {
                    t.setShowed(t.getMatched());
                }
            } else if (e.getActionCommand().equals("p")) {
                setBackground(BACKGROUND_COLOR);
                clearBoard();
                nextRound();
            }
        }
    }
}
