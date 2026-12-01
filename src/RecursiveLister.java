
import javax.swing.*;
import java.awt.*;
import java.io.File;

public class RecursiveLister extends JFrame {

    JTextArea area = new JTextArea();

    public RecursiveLister() {
        setTitle("Recursive File Lister");
        setSize(700, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel title = new JLabel("Recursive File Lister", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));

        JButton start = new JButton("Start");
        JButton quit = new JButton("Quit");

        JPanel buttons = new JPanel();
        buttons.add(start);
        buttons.add(quit);

        area.setEditable(false);

        add(title, BorderLayout.NORTH);
        add(new JScrollPane(area), BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);

        start.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);

            if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                area.setText("");
                listFiles(chooser.getSelectedFile());
                area.append("\nListing Complete!");
            }
        });

        quit.addActionListener(e -> System.exit(0));

        setVisible(true);
    }

    public void listFiles(File folder) {
        File[] files = folder.listFiles();

        if (files == null) return;

        for (File file : files) {
            if (java.nio.file.Files.isSymbolicLink(file.toPath())) {
                continue;
            }

            if (file.isDirectory()) {
                listFiles(file);
            } else {
                area.append(file.getAbsolutePath() + "\n");
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(RecursiveLister::new);
    }
}
