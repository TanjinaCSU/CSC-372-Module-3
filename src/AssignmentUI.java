import javax.swing.*;
import java.awt.*;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class AssignmentUI extends JFrame {

    private JTextArea textArea;
    private Color currentGreenColor; // stores one random green color per run

    public AssignmentUI() {
        setTitle("Menu UI Assignment");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Text area
        textArea = new JTextArea();
        add(new JScrollPane(textArea), BorderLayout.CENTER);

        // Menu bar
        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("Menu");

        JMenuItem item1 = new JMenuItem("Date & Time");
        JMenuItem item2 = new JMenuItem("Save to File");
        JMenuItem item3 = new JMenuItem("Green Background");
        JMenuItem item4 = new JMenuItem("Exit");

        // 1. Date & Time
        item1.addActionListener(e -> {
            String time = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            textArea.setText(time);
        });

        // 2. Save to file
        item2.addActionListener(e -> {
            try {
                FileWriter writer = new FileWriter("log.txt");
                writer.write(textArea.getText());
                writer.close();
                JOptionPane.showMessageDialog(this, "Saved to log.txt");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Error saving file");
            }
        });

        // 3. FIXED Green background (IMPORTANT PART)
        item3.addActionListener(e -> {

            // Generate ONLY ONCE per program run
            if (currentGreenColor == null) {
                Random rand = new Random();
                int green = 100 + rand.nextInt(156); // green range
                currentGreenColor = new Color(0, green, 0);

                textArea.append("\nGenerated Green RGB: (0, " + green + ", 0)");
            }

            // Apply to BOTH frame and text area so it is visible
            getContentPane().setBackground(currentGreenColor);
            textArea.setBackground(currentGreenColor);
        });

        // 4. Exit
        item4.addActionListener(e -> System.exit(0));

        menu.add(item1);
        menu.add(item2);
        menu.add(item3);
        menu.add(item4);

        menuBar.add(menu);
        setJMenuBar(menuBar);

        setVisible(true);
    }

    public static void main(String[] args) {
        new AssignmentUI();
    }
}