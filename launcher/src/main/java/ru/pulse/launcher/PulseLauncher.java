package ru.pulse.launcher;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;

public final class PulseLauncher {
    private static final Color BACKGROUND = new Color(14, 17, 25);
    private static final Color PANEL = new Color(25, 31, 45);
    private static final Color ACCENT = new Color(70, 195, 255);
    private static final Path GAME_DIR = defaultGameDirectory();

    private final JFrame frame = new JFrame("Pulse Launcher");
    private final JLabel status = new JLabel("Ready to launch Minecraft");
    private final JComboBox<String> version = new JComboBox<>(new String[]{"1.21.11"});
    private final JTextField gameDirectory = new JTextField(GAME_DIR.toString());

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PulseLauncher().show());
    }

    private void show() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) { }

        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setMinimumSize(new Dimension(760, 500));
        frame.setSize(900, 580);
        frame.setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout(0, 18));
        root.setBackground(BACKGROUND);
        root.setBorder(new EmptyBorder(28, 34, 24, 34));

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        JLabel logo = new JLabel("PULSE");
        logo.setForeground(ACCENT);
        logo.setFont(new Font("SansSerif", Font.BOLD, 34));
        JLabel subtitle = new JLabel("MINECRAFT JAVA LAUNCHER");
        subtitle.setForeground(new Color(160, 174, 198));
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 12));
        JPanel branding = new JPanel();
        branding.setOpaque(false);
        branding.setLayout(new BoxLayout(branding, BoxLayout.Y_AXIS));
        branding.add(logo);
        branding.add(Box.createVerticalStrut(3));
        branding.add(subtitle);
        header.add(branding, BorderLayout.WEST);
        JLabel build = new JLabel("EARLY ACCESS  •  0.1.0");
        build.setForeground(new Color(125, 143, 170));
        header.add(build, BorderLayout.EAST);

        JPanel center = new JPanel();
        center.setOpaque(false);
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        JPanel hero = card();
        hero.setLayout(new BoxLayout(hero, BoxLayout.Y_AXIS));
        JLabel title = new JLabel("Your game. Your style.");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 25));
        JLabel description = new JLabel("<html>Launch Minecraft and use Pulse as your Fabric client.<br>Microsoft sign-in and game installation are handled by the official launcher.</html>");
        description.setForeground(new Color(174, 187, 207));
        description.setFont(new Font("SansSerif", Font.PLAIN, 14));
        hero.add(title);
        hero.add(Box.createVerticalStrut(12));
        hero.add(description);

        JPanel settings = card();
        settings.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(7, 6, 7, 6);
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 0;
        c.gridx = 0; c.gridy = 0;
        settings.add(label("Minecraft version"), c);
        c.gridx = 1; c.weightx = 1;
        version.setSelectedItem("1.21.11");
        styleCombo(version);
        settings.add(version, c);
        c.gridx = 0; c.gridy = 1; c.weightx = 0;
        settings.add(label("Game directory"), c);
        c.gridx = 1; c.weightx = 1;
        gameDirectory.setEditable(false);
        styleField(gameDirectory);
        settings.add(gameDirectory, c);
        c.gridx = 2; c.weightx = 0;
        JButton browse = button("Open folder");
        browse.addActionListener(e -> openGameFolder());
        settings.add(browse, c);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        actions.setOpaque(false);
        JButton play = button("PLAY");
        play.setFont(new Font("SansSerif", Font.BOLD, 16));
        play.setPreferredSize(new Dimension(190, 48));
        play.addActionListener(e -> launchOfficialLauncher());
        JButton mods = button("Open mods folder");
        mods.setPreferredSize(new Dimension(175, 48));
        mods.addActionListener(e -> openModsFolder());
        actions.add(play);
        actions.add(mods);

        center.add(hero);
        center.add(Box.createVerticalStrut(16));
        center.add(settings);
        center.add(Box.createVerticalStrut(18));
        center.add(actions);

        JPanel footer = new JPanel(new BorderLayout());
        footer.setOpaque(false);
        status.setForeground(new Color(155, 174, 199));
        footer.add(status, BorderLayout.WEST);
        JLabel note = new JLabel("Fabric client • Minecraft Java");
        note.setForeground(new Color(100, 118, 145));
        footer.add(note, BorderLayout.EAST);

        root.add(header, BorderLayout.NORTH);
        root.add(center, BorderLayout.CENTER);
        root.add(footer, BorderLayout.SOUTH);
        frame.setContentPane(root);
        frame.setVisible(true);
    }

    private JPanel card() {
        JPanel panel = new JPanel();
        panel.setBackground(PANEL);
        panel.setBorder(new EmptyBorder(22, 22, 22, 22));
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        return panel;
    }

    private JLabel label(String value) {
        JLabel label = new JLabel(value);
        label.setForeground(new Color(190, 202, 220));
        return label;
    }

    private JButton button(String text) {
        JButton button = new JButton(text);
        button.setFocusPainted(false);
        button.setForeground(Color.WHITE);
        button.setBackground(new Color(38, 52, 73));
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(59, 78, 106)),
                new EmptyBorder(10, 16, 10, 16)));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return button;
    }

    private void styleCombo(JComboBox<String> combo) {
        combo.setForeground(Color.WHITE);
        combo.setBackground(new Color(36, 44, 61));
    }

    private void styleField(JTextField field) {
        field.setForeground(new Color(210, 220, 235));
        field.setBackground(new Color(36, 44, 61));
        field.setBorder(new EmptyBorder(8, 10, 8, 10));
    }

    private void launchOfficialLauncher() {
        String os = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);
        try {
            if (os.contains("win")) {
                String local = System.getenv("LOCALAPPDATA");
                Path launcher = local == null ? null :
                        Path.of(local, "Programs", "Minecraft Launcher", "MinecraftLauncher.exe");
                if (launcher != null && Files.exists(launcher)) {
                    new ProcessBuilder(launcher.toString()).start();
                } else {
                    new ProcessBuilder("cmd", "/c", "start", "", "minecraft://").start();
                }
            } else if (os.contains("mac")) {
                new ProcessBuilder("open", "-a", "Minecraft").start();
            } else {
                new ProcessBuilder("minecraft-launcher").start();
            }
            status.setText("Official Minecraft Launcher opened. Sign in and select Fabric " + version.getSelectedItem() + ".");
        } catch (IOException ex) {
            status.setText("Launcher not found. Install/open the official Minecraft Launcher first.");
            JOptionPane.showMessageDialog(frame,
                    "Could not open Minecraft Launcher. Please install it from minecraft.net and try again.",
                    "Launcher not found", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void openGameFolder() {
        try {
            Files.createDirectories(GAME_DIR);
            Desktop.getDesktop().open(GAME_DIR.toFile());
        } catch (Exception ex) {
            status.setText("Could not open the game directory.");
        }
    }

    private void openModsFolder() {
        try {
            Path mods = GAME_DIR.resolve("mods");
            Files.createDirectories(mods);
            Desktop.getDesktop().open(mods.toFile());
            status.setText("Opened mods folder. Add the Pulse Fabric .jar here once it is built.");
        } catch (Exception ex) {
            status.setText("Could not open mods folder.");
        }
    }

    private static Path defaultGameDirectory() {
        String os = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);
        String home = System.getProperty("user.home");
        if (os.contains("win")) {
            String appData = System.getenv("APPDATA");
            return Path.of(appData == null ? home : appData, ".minecraft");
        }
        if (os.contains("mac")) return Path.of(home, "Library", "Application Support", "minecraft");
        return Path.of(home, ".minecraft");
    }
}
