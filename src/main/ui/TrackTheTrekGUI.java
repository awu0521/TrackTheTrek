package ui;

import java.awt.*;

import javax.swing.*;

public class TrackTheTrekGUI {
    

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Track The Trek");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(800, 600);
            frame.setVisible(true);

            // Image icon
            ImageIcon image = new ImageIcon(TrackTheTrekGUI.class.getResource("logo.jpg"));
            Image scaledImage = image.getImage().getScaledInstance(32, 32, Image.SCALE_SMOOTH);
            frame.setIconImage(scaledImage);
            frame.setLayout(new BorderLayout());

            JPanel topPanel = new JPanel(); // for menu buttons
            topPanel.setBackground(new Color(63, 110, 66));
            JPanel middlePanel = new JPanel();
            middlePanel.setLayout(new BoxLayout(middlePanel, BoxLayout.X_AXIS)); // to display the two lists side by side
            JPanel bottomPanel = new JPanel(); // for viewing hike details


            // Title
            JLabel mainTitle = new JLabel("Track The Trek 🌸", SwingConstants.CENTER);
            mainTitle.setFont( new Font("Segoe UI Emoji", Font.BOLD, 30));
            mainTitle.setForeground(new Color(240, 197, 224));
            mainTitle.setBorder(BorderFactory.createEmptyBorder(20, 5, 10, 5));

            topPanel.add(mainTitle, BorderLayout.NORTH);

            // Create left panel with title and list
            JPanel leftPanel = new JPanel(new BorderLayout());
            JLabel title1 = new JLabel("My Hiking Wishlist", SwingConstants.CENTER);
            title1.setFont(new Font("Arial", Font.ITALIC, 16));

            DefaultListModel<String> wishlist = new DefaultListModel<>();
            JList<String> wishlistList = new JList<>(wishlist); // LIST OF WISHLIST HIKES

            leftPanel.add(title1, BorderLayout.NORTH);
            leftPanel.add(new JScrollPane(wishlistList), BorderLayout.CENTER);

            // Create right panel with title and list
            JPanel rightPanel = new JPanel(new BorderLayout());
            JLabel title2 = new JLabel("My Completed Hikes", SwingConstants.CENTER);
            title2.setFont(new Font("Arial", Font.ITALIC, 16));

            DefaultListModel<String> completed = new DefaultListModel<>();
            JList<String> completedList = new JList<>(completed); //LIST OF COMPLETED HIKES

            rightPanel.add(title2, BorderLayout.NORTH);
            rightPanel.add(new JScrollPane(completedList), BorderLayout.CENTER);

            middlePanel.add(Box.createHorizontalStrut(40));
            middlePanel.add(leftPanel);
            middlePanel.add(Box.createHorizontalStrut(20));
            middlePanel.add(rightPanel);
            middlePanel.add(Box.createHorizontalStrut(40));

            // turn the panels visible
            frame.add(topPanel, BorderLayout.NORTH);
            frame.add(middlePanel, BorderLayout.CENTER);
            frame.add(bottomPanel, BorderLayout.SOUTH);
            frame.setVisible(true);

        });
    }
}