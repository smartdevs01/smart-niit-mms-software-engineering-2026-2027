/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author USER
 */
public class autosystemframe {

    private void setVisible(boolean b) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    



public class AutoSystemFrame extends JFrame {

    // Colours
    private final Color lavender = new Color(204, 204, 255);
    private final Color purple = new Color(166, 166, 255);
    private final Color coral = new Color(255, 112, 112);
    private final Color borderColor = new Color(245, 245, 255);

    public AutoSystemFrame() {

        setTitle("Auto System");
        setSize(1536, 768);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(null);
        mainPanel.setBackground(lavender);
        setContentPane(mainPanel);

        createMenu();
        createProfileSelection(mainPanel);
        createRegistrationPanel(mainPanel);
        createProfilePicture(mainPanel);
        createStatistics(mainPanel);
        createUserTable(mainPanel);
    }

    // MENU BAR
    private void createMenu() {

        JMenuBar menuBar = new JMenuBar();

        JMenu fileMenu = new JMenu("File");

        menuBar.add(fileMenu);

        setJMenuBar(menuBar);
    }

    // PROFILE SELECTION
    private void createProfileSelection(JPanel main) {

        addHeading(main, "SELECT USER NAME", 14, 91, 260);

        JPanel panel = createPanel(8, 126, 493, 165);
        main.add(panel);

        JComboBox<String> userCombo = new JComboBox<>(
                new String[]{"-- Select Profile --"}
        );

        userCombo.setFont(new Font("Arial", Font.PLAIN, 16));
        userCombo.setBounds(13, 26, 466, 47);

        panel.add(userCombo);

        JButton fetchButton = createButton("FETCH PROFILE", purple);
        fetchButton.setBounds(12, 101, 162, 50);

        panel.add(fetchButton);

        JButton deleteButton = createButton("DELETE", coral);
        deleteButton.setBounds(318, 101, 163, 50);

        panel.add(deleteButton);
    }

    // REGISTRATION PANEL
    private void createRegistrationPanel(JPanel main) {

        addHeading(main, "REGISTRATION PANEL", 14, 341, 280);

        JPanel panel = createPanel(13, 368, 494, 261);
        main.add(panel);

        addInputField(panel, "FULLNAME", 7);
        addInputField(panel, "EMAIL", 94);
        addInputField(panel, "PHONE NUMBER", 176);

        JButton clearButton = createButton("CLEAR", coral);
        clearButton.setBounds(3, 276, 227, 50);

        main.add(clearButton);

        JButton submitButton = createButton("SUBMIT", purple);
        submitButton.setBounds(290, 276, 214, 50);

        main.add(submitButton);
    }

    // INPUT FIELDS
    private void addInputField(
            JPanel panel, String title, int y) {

        JLabel label = new JLabel(title);

        label.setFont(new Font("Arial", Font.BOLD, 16));
        label.setForeground(new Color(45, 45, 55));
        label.setBounds(10, y, 250, 23);

        panel.add(label);

        JTextField field = new JTextField();

        field.setFont(new Font("Arial", Font.PLAIN, 16));
        field.setBackground(Color.WHITE);

        field.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(Color.GRAY),
                        BorderFactory.createEmptyBorder(3, 6, 3, 6)
                )
        );

        field.setBounds(13, y + 28, 466, 41);

        panel.add(field);
    }

    // PROFILE PICTURE
    private void createProfilePicture(JPanel main) {

        addHeading(main, "PROFILE PICTURE", 534, 109, 250);

        JPanel panel = createPanel(561, 148, 234, 275);
        main.add(panel);

        JPanel imagePanel = new JPanel() {

            @Override
            protected void paintComponent(Graphics g) {

                super.paintComponent(g);

                Graphics2D g2 = (Graphics2D) g.create();

                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );

                int d = Math.min(
                        getWidth() - 18,
                        getHeight() - 12
                );

                int x = (getWidth() - d) / 2;
                int y = (getHeight() - d) / 2;

                g2.setColor(new Color(218, 219, 221));
                g2.fillOval(x, y, d, d);

                g2.setColor(Color.WHITE);

                int head = d / 3;

                g2.fillOval(
                        x + (d - head) / 2,
                        y + d / 4,
                        head,
                        head
                );

                g2.fillOval(
                        x + d / 5,
                        y + d * 3 / 5,
                        d * 3 / 5,
                        d / 2
                );

                g2.dispose();
            }
        };

        imagePanel.setBackground(Color.WHITE);

        imagePanel.setBorder(
                BorderFactory.createLineBorder(
                        new Color(235, 235, 245), 2
                )
        );

        imagePanel.setBounds(10, 0, 214, 209);

        panel.add(imagePanel);

        JButton passportButton = createButton(
                "SELECT PASSPORT", purple
        );

        passportButton.setBounds(5, 219, 223, 44);

        panel.add(passportButton);
    }

    // COUNT STATISTICS
    private void createStatistics(JPanel main) {

        addHeading(main, "COUNT STATISTICS", 534, 439, 250);

        JPanel panel = createPanel(533, 464, 248, 174);
        main.add(panel);

        addCount(panel, "-MASTER COUNT", "0", 27, 65);

        addCount(panel, "-RECORD COUNT", "0", 98, 135);
    }

    private void addCount(
            JPanel panel,
            String title,
            String count,
            int labelY,
            int countY) {

        JLabel label = new JLabel(title);

        label.setFont(new Font("Arial", Font.BOLD, 16));
        label.setForeground(new Color(45, 45, 55));
        label.setBounds(19, labelY, 210, 25);

        panel.add(label);

        JLabel value = new JLabel(count);

        value.setFont(new Font("Arial", Font.BOLD, 17));
        value.setForeground(new Color(190, 35, 45));
        value.setBounds(31, countY, 60, 24);

        panel.add(value);
    }

    // USER RECORDS TABLE
    private void createUserTable(JPanel main) {

        String[] columns = {
            "S/N",
            "USER ID",
            "FULLNAME",
            "EMAIL",
            "PHONE NUMBER"
        };

        DefaultTableModel model = new DefaultTableModel(
                columns, 0
        ) {
            @Override
            public boolean isCellEditable(
                    int row, int column) {

                return false;
            }
        };

        JTable table = new JTable(model);

        table.setFont(new Font("Arial", Font.PLAIN, 16));
        table.setRowHeight(27);
        table.setFillsViewportHeight(true);
        table.setBackground(new Color(214, 218, 227));
        table.setGridColor(new Color(190, 193, 202));

        table.getTableHeader().setFont(
                new Font("Arial", Font.PLAIN, 16)
        );

        table.getTableHeader().setBackground(
                new Color(235, 235, 240)
        );

        table.getTableHeader().setReorderingAllowed(false);

        int[] widths = {90, 125, 145, 145, 175};

        for (int i = 0; i < widths.length; i++) {

            table.getColumnModel()
                    .getColumn(i)
                    .setPreferredWidth(widths[i]);
        }

        JScrollPane scrollPane = new JScrollPane(table);

        scrollPane.setBounds(839, 36, 680, 652);

        scrollPane.setBorder(
                BorderFactory.createLineBorder(
                        new Color(180, 180, 190)
                )
        );

        main.add(scrollPane);
    }

    // REUSABLE PANEL
    private JPanel createPanel(
            int x, int y, int width, int height) {

        JPanel panel = new JPanel(null);

        panel.setBackground(lavender);

        panel.setBorder(
                BorderFactory.createLineBorder(
                        borderColor, 2
                )
        );

        panel.setBounds(x, y, width, height);

        return panel;
    }

    // REUSABLE HEADING
    private void addHeading(
            JPanel main,
            String title,
            int x,
            int y,
            int width) {

        JLabel label = new JLabel(title);

        label.setFont(new Font("Arial", Font.BOLD, 16));
        label.setForeground(new Color(45, 45, 55));
        label.setBounds(x, y, width, 25);

        main.add(label);
    }

    // REUSABLE BUTTON
    private JButton createButton(
            String title, Color background) {

        JButton button = new JButton(title);

        button.setFont(
                new Font("Arial", Font.BOLD, 16)
        );

        button.setForeground(Color.WHITE);
        button.setBackground(background);
        button.setOpaque(true);
        button.setFocusPainted(false);

        button.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(125, 125, 155)
                        ),
                        BorderFactory.createEmptyBorder(
                                5, 8, 5, 8
                        )
                )
        );

        return button;
    }

    // MAIN METHOD
    public static void main(String[] args) {

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new autosystemframe().setVisible(true);
            }
        });
    }
}}


