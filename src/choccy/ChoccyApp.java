package choccy;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.io.IOException;
import java.nio.file.*;
import java.util.prefs.Preferences;

public final class ChoccyApp {
    private static final Preferences PREFS = Preferences.userNodeForPackage(ChoccyApp.class);
    private static final String AZAHAR_KEY = "azaharPath";
    private static final String TITLE = "Choccy";

    private final JFrame frame = new JFrame(TITLE);
    private final JLabel pcStatus = new JLabel("Not connected — ready to configure");
    private final JTextField ipField = new JTextField(18);
    private final JTextField azaharPath = new JTextField(34);

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ChoccyApp().show());
    }

    private void show() {
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setMinimumSize(new Dimension(760, 540));
        frame.setSize(850, 620);
        frame.setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("3DS-side rendering", buildMirrorTab());
        tabs.addTab("PC-side rendering", buildPcTab());

        JPanel root = new JPanel(new BorderLayout(12, 12));
        root.setBorder(new EmptyBorder(16, 18, 16, 18));
        JLabel heading = new JLabel("Choccy", SwingConstants.LEFT);
        heading.setFont(heading.getFont().deriveFont(Font.BOLD, 24f));
        root.add(heading, BorderLayout.NORTH);
        root.add(tabs, BorderLayout.CENTER);

        JLabel footer = new JLabel("Choccy integrates upstream tools; their original credits and licenses remain in force.");
        footer.setForeground(new Color(105, 105, 105));
        root.add(footer, BorderLayout.SOUTH);
        frame.setContentPane(root);
        frame.setVisible(true);
    }

    private JPanel buildMirrorTab() {
        JPanel panel = panel();
        panel.add(title("3DS-side rendering"));
        panel.add(wrap("This mode displays the actual screens captured by the Old 3DS."));
        panel.add(wrap("Signal path: Old 3DS → ChirunoMod → local network → Chokistream."));
        panel.add(wrap("The current receiver is the upstream Chokistream application. Choccy starts it; it does not replace its receiver interface."));
        JButton launch = new JButton("Launch Chokistream receiver");
        launch.addActionListener(e -> launchReceiver());
        panel.add(launch);
        panel.add(wrap("For steadier delivery, use a private local network you control, with the PC on Ethernet and the 3DS on the same 2.4 GHz Wi-Fi LAN when possible. Managed/public networks may isolate devices."));
        panel.add(Box.createVerticalGlue());
        return panel;
    }

    private JPanel buildPcTab() {
        JPanel panel = panel();
        panel.add(title("PC-side rendering"));
        panel.add(wrap("<html>The PC runs Azahar and renders the game. The physical 3DS serves requested game resources through Artic Base. <b>This is not screen mirroring.</b></html>"));
        panel.add(wrap("1. Install and configure a compatible Azahar build from its official project."));
        panel.add(wrap("2. On the 3DS, install and start Artic Base Server, then select the game to broadcast. The console displays its network address."));
        panel.add(wrap("3. Enter that address below, launch Azahar, then use File → Connect to Artic Base inside Azahar."));
        panel.add(wrap("Artic Base requires Luma3DS 13.1.1 or newer according to its upstream instructions. Back up the game's save before first use."));
        panel.add(new JSeparator());
        panel.add(new JLabel("Azahar executable"));
        azaharPath.setText(PREFS.get(AZAHAR_KEY, ""));
        azaharPath.setEditable(false);
        JButton browse = new JButton("Browse…");
        browse.addActionListener(e -> chooseAzahar());
        JPanel pathRow = new JPanel(new BorderLayout(8, 0));
        pathRow.add(azaharPath, BorderLayout.CENTER);
        pathRow.add(browse, BorderLayout.EAST);
        panel.add(pathRow);
        panel.add(new JLabel("3DS Artic Base address (shown on the console)"));
        JPanel ipRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        ipField.setToolTipText("Enter the address shown by Artic Base Server on your 3DS");
        ipRow.add(ipField);
        JButton copy = new JButton("Copy address");
        copy.addActionListener(e -> {
            String value = ipField.getText().trim();
            if (!value.isEmpty()) Toolkit.getDefaultToolkit().getSystemClipboard().setContents(new StringSelection(value), null);
        });
        ipRow.add(copy);
        panel.add(ipRow);
        panel.add(pcStatus);
        JButton launch = new JButton("Launch Azahar");
        launch.addActionListener(e -> launchAzahar());
        panel.add(launch);
        panel.add(wrap("<html><b>Performance notes:</b> Artic already uses an in-memory cache for resources requested again. Choccy does not add a second cache, compress/rewrite the protocol, or alter console timing; those changes could break compatibility or increase Old 3DS work. First test on a stable private LAN. Initial loads can be slower than local game data.</html>"));
        panel.add(Box.createVerticalGlue());
        return panel;
    }

    private JPanel panel() {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBorder(new EmptyBorder(18, 18, 18, 18));
        return p;
    }

    private Component title(String text) {
        JLabel label = new JLabel(text);
        label.setFont(label.getFont().deriveFont(Font.BOLD, 19f));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        label.setBorder(new EmptyBorder(0, 0, 12, 0));
        return label;
    }

    private Component wrap(String text) {
        JLabel label = new JLabel(text.startsWith("<html>") ? text : "<html><div style='width:680px'>" + text + "</div></html>");
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        label.setBorder(new EmptyBorder(5, 0, 7, 0));
        return label;
    }

    private void chooseAzahar() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Select Azahar executable");
        chooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
        if (chooser.showOpenDialog(frame) == JFileChooser.APPROVE_OPTION) {
            Path selected = chooser.getSelectedFile().toPath().toAbsolutePath();
            azaharPath.setText(selected.toString());
            PREFS.put(AZAHAR_KEY, selected.toString());
        }
    }

    private void launchAzahar() {
        String selected = azaharPath.getText().trim();
        if (selected.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Choose the Azahar executable first.", TITLE, JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        Path exe = Paths.get(selected);
        if (!Files.isRegularFile(exe)) {
            JOptionPane.showMessageDialog(frame, "That Azahar executable could not be found. Browse for it again.", TITLE, JOptionPane.ERROR_MESSAGE);
            return;
        }
        String address = ipField.getText().trim();
        try {
            new ProcessBuilder(exe.toString()).directory(exe.getParent().toFile()).start();
            pcStatus.setText(address.isEmpty()
                    ? "Azahar launched. Start Artic Base on the 3DS, then connect from Azahar's File menu."
                    : "Azahar launched. In File → Connect to Artic Base, enter: " + address);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(frame, "Could not start Azahar: " + ex.getMessage(), TITLE, JOptionPane.ERROR_MESSAGE);
        }
    }

    private void launchReceiver() {
        try {
            Path classPath = Paths.get(System.getProperty("java.class.path")).toAbsolutePath();
            Path receiver = classPath.getParent().resolve("chokistream.jar");
            if (!Files.isRegularFile(receiver)) {
                JOptionPane.showMessageDialog(frame, "The bundled Chokistream JAR is missing. Re-download the complete Choccy Windows bundle.", TITLE, JOptionPane.ERROR_MESSAGE);
                return;
            }
            Path java = Paths.get(System.getProperty("java.home"), "bin", "javaw.exe");
            if (!Files.isRegularFile(java)) java = Paths.get(System.getProperty("java.home"), "bin", "java.exe");
            new ProcessBuilder(java.toString(), "-jar", receiver.toString()).directory(receiver.getParent().toFile()).start();
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(frame, "Could not start Chokistream: " + ex.getMessage(), TITLE, JOptionPane.ERROR_MESSAGE);
        }
    }
}
