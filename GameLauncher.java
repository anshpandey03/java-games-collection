import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.sound.sampled.Clip;
import javax.swing.*;

public class GameLauncher extends JFrame {

    Clip backgroundMusicClip;

    // ---- Theme colors ----
    private static final Color BG_TOP      = new Color(18, 18, 28);
    private static final Color BG_BOTTOM   = new Color(30, 30, 46);
    private static final Color ACCENT      = new Color(255, 196, 0);
    private static final Color TEXT_LIGHT  = new Color(235, 235, 245);
    private static final Color TEXT_DIM    = new Color(150, 150, 165);
    private static final Color CARD_DESC   = new Color(255, 255, 255, 235);

    public GameLauncher() {
        setTitle("Multi-Game Arcade");
        setSize(640, 520);
        setMinimumSize(new Dimension(560, 460));
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setIconImage(buildIcon());
        backgroundMusicClip = SoundManager.playBackgroundMusic("background_music.wav");
        setContentPane(buildRootPanel());
    }

    // ---------------------------------------------------------------
    // Root background panel (vertical gradient)
    // ---------------------------------------------------------------
    private JPanel buildRootPanel() {
        JPanel root = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, BG_TOP, 0, getHeight(), BG_BOTTOM);
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.dispose();
            }
        };
        root.setBorder(BorderFactory.createEmptyBorder(28, 32, 28, 32));
        root.add(buildHeader(), BorderLayout.NORTH);
        root.add(buildGameGrid(), BorderLayout.CENTER);
        root.add(buildFooter(), BorderLayout.SOUTH);
        return root;
    }

    // ---------------------------------------------------------------
    // Header: title + subtitle
    // ---------------------------------------------------------------
    private JPanel buildHeader() {
        JPanel header = new JPanel();
        header.setOpaque(false);
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        JLabel titleIcon = new JLabel("\uD83D\uDD79\uFE0F");
        titleIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 28));
        JLabel titleText = new JLabel("MULTI-GAME ARCADE");
        titleText.setFont(new Font("Segoe UI", Font.BOLD, 30));
        titleText.setForeground(ACCENT);
        JPanel titleRow = new JPanel();
        titleRow.setOpaque(false);
        titleRow.setLayout(new BoxLayout(titleRow, BoxLayout.X_AXIS));
        titleRow.add(titleIcon);
        titleRow.add(Box.createHorizontalStrut(10));
        titleRow.add(titleText);
        titleRow.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel subtitle = new JLabel("Choose a game to play");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitle.setForeground(TEXT_DIM);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        subtitle.setBorder(BorderFactory.createEmptyBorder(6, 0, 18, 0));
        header.add(titleRow);
        header.add(subtitle);
        return header;
    }

    // ---------------------------------------------------------------
    // 2x2 grid of game cards
    // ---------------------------------------------------------------
    private JPanel buildGameGrid() {
        JPanel grid = new JPanel(new GridLayout(2, 2, 18, 18));
        grid.setOpaque(false);

        grid.add(buildGameCard("\uD83E\uDD96", "Chrome Dinosaur", "Jump over cacti",
                new Color(255, 138, 91), e -> launchGame("DinosaurApp")));
        grid.add(buildGameCard("\uD83D\uDC26", "Flappy Bird", "Dodge the pipes",
                new Color(91, 192, 235), e -> launchGame("FlappyBirdApp")));
        grid.add(buildGameCard("\u274C\u2B55", "Tic Tac Toe", "Classic 2-player",
                new Color(149, 117, 250), e -> launchGame("TicTacToeApp")));
        grid.add(buildGameCard("\uD83D\uDC0D", "Snake", "Eat & grow longer",
                new Color(96, 200, 130), e -> launchGame("SnakeApp")));

        return grid;
    }

    private GameCard buildGameCard(String emoji, String name, String desc, Color accent,
                                    java.awt.event.ActionListener onPlay) {
        GameCard card = new GameCard(emoji, name, desc, accent);
        card.addActionListener(e -> {
            SoundManager.playSound("button_click.wav");
            SoundManager.stopBackgroundMusic(backgroundMusicClip);
            onPlay.actionPerformed(e);
        });
        return card;
    }

    private void launchGame(String which) {
        try {
            switch (which) {
                case "DinosaurApp"   -> DinosaurApp.main(null);
                case "FlappyBirdApp" -> FlappyBirdApp.main(null);
                case "TicTacToeApp"  -> TicTacToeApp.main(null);
                case "SnakeApp"      -> SnakeApp.main(null);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    // ---------------------------------------------------------------
    // Footer
    // ---------------------------------------------------------------
    private JPanel buildFooter() {
        JPanel footer = new JPanel();
        footer.setOpaque(false);
        JLabel credit = new JLabel("Multi-Game Arcade  •  Sem 2 Java Project");
        credit.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        credit.setForeground(TEXT_DIM.darker());
        footer.add(credit);
        return footer;
    }

    // ---------------------------------------------------------------
    // Small generated taskbar icon (no external image needed)
    // ---------------------------------------------------------------
    private Image buildIcon() {
        BufferedImageHelper helper = new BufferedImageHelper(48, 48);
        Graphics2D g2 = helper.graphics();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(BG_BOTTOM);
        g2.fillRoundRect(0, 0, 48, 48, 12, 12);
        g2.setColor(ACCENT);
        g2.setFont(new Font("Segoe UI", Font.BOLD, 26));
        g2.drawString("M", 12, 33);
        g2.dispose();
        return helper.image();
    }

    // ---------------------------------------------------------------
    // Custom card "button" — rounded, gradient, hover lift effect
    // ---------------------------------------------------------------
    private static class GameCard extends JButton {
        private final Color accent;
        private boolean hovering = false;

        GameCard(String emoji, String name, String desc, Color accent) {
            this.accent = accent;
            setLayout(new BorderLayout());
            setOpaque(false);
            setContentAreaFilled(false);
            setBorderPainted(false);
            setFocusPainted(false);
            setCursor(new Cursor(Cursor.HAND_CURSOR));

            JLabel emojiLabel = new JLabel(emoji, SwingConstants.CENTER);
            emojiLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 34));

            JLabel nameLabel = new JLabel(name, SwingConstants.CENTER);
            nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 17));
            nameLabel.setForeground(TEXT_LIGHT);

            JLabel descLabel = new JLabel(desc, SwingConstants.CENTER);
            descLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            descLabel.setForeground(CARD_DESC);

            JPanel textWrap = new JPanel();
            textWrap.setOpaque(false);
            textWrap.setLayout(new BoxLayout(textWrap, BoxLayout.Y_AXIS));
            nameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            descLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            textWrap.add(nameLabel);
            textWrap.add(Box.createVerticalStrut(4));
            textWrap.add(descLabel);

            add(emojiLabel, BorderLayout.CENTER);
            add(textWrap, BorderLayout.SOUTH);
            setBorder(BorderFactory.createEmptyBorder(14, 10, 16, 10));

            addMouseListener(new MouseAdapter() {
                @Override public void mouseEntered(MouseEvent e) { hovering = true; repaint(); }
                @Override public void mouseExited(MouseEvent e)  { hovering = false; repaint(); }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth(), h = getHeight();
            int lift = hovering ? 4 : 0;
            Color top = hovering ? accent.brighter() : accent;
            Color bottom = accent.darker();

            GradientPaint gp = new GradientPaint(0, 0, top, 0, h, bottom);
            g2.setPaint(gp);
            g2.fillRoundRect(0, lift, w, h - lift, 20, 20);

            if (hovering) {
                g2.setColor(new Color(255, 255, 255, 60));
                g2.setStroke(new BasicStroke(2f));
                g2.drawRoundRect(1, lift + 1, w - 3, h - lift - 3, 20, 20);
            }
            g2.dispose();
            super.paintComponent(g);
        }
    }

    // Tiny helper so we don't need an extra import block for BufferedImage at top
    private static class BufferedImageHelper {
        private final java.awt.image.BufferedImage img;
        BufferedImageHelper(int w, int h) {
            img = new java.awt.image.BufferedImage(w, h, java.awt.image.BufferedImage.TYPE_INT_ARGB);
        }
        Graphics2D graphics() { return img.createGraphics(); }
        Image image() { return img; }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GameLauncher().setVisible(true));
    }
}