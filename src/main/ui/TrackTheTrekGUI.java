package ui;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.io.FileNotFoundException;
import java.io.IOException;

import javax.swing.*;

import model.EventLog;

/*
 * Represents the main GUI for the TrackTheTrek application.
 */

public class TrackTheTrekGUI extends JFrame implements ActionListener {
    private static final Color LIGHT_YELLOW = new Color(255, 253, 208);
    private JFrame frame;
    private JButton save;
    private JButton load;
    private JButton addW;
    private JButton addC;
    private JButton viewDetails;
    private JLabel detailTitle;
    private JPanel hikingDetails;
    private JPanel imageArea;
    private JPanel topPanel;
    private JPanel buttonPanel;
    private JPanel subCenter;
    private JPanel subCenterTop;
    private JPanel middlePanel;
    private JPanel leftPanel;
    private JPanel rightPanel;
    private JPanel bottomPanel;
    private JPanel subTop;
    private JPanel subBot;
    private JPanel subRight;
    private JPanel subLeft;
    private JLabel mainTitle;
    private ManagerForGUI manager;
    private DefaultListModel<String> wishlist;
    private DefaultListModel<String> completed;

    public TrackTheTrekGUI() {
        manager = new ManagerForGUI();
        createFrame();

        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        frame.addWindowListener(createWindow());

        createTopPanel();
        createMainTitle();
        saveIcon();
        loadIcon();
        addButtonPanel();

        createMiddlePanel();
        createLeftPanel();
        createRightPanel();

        createBottomPanel();
        createSubs();
        createHikingDetailPanel();

        // turn the panels visible
        frame.add(topPanel, BorderLayout.NORTH);
        frame.add(middlePanel, BorderLayout.CENTER);
        frame.add(bottomPanel, BorderLayout.SOUTH);

    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TrackTheTrekGUI());
    }

    // EFFECTS: creates WindowListener for actions to display Event Logs.
    private WindowListener createWindow() {
        return new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                printEventLog();
            }
        };
    }

    // EFFECTS: initializes JFrame
    private void createFrame() {
        frame = new JFrame();
        frame.setTitle("Track The Trek");
        frame.setSize(1000, 900);
        frame.setLayout(new BorderLayout());

        ImageIcon image = new ImageIcon(TrackTheTrekGUI.class.getResource("logo.jpg"));
        Image scaledImage = image.getImage().getScaledInstance(32, 32, Image.SCALE_SMOOTH);
        frame.setIconImage(scaledImage);
        frame.setVisible(true);
    }

    //EFFECTS: helper for printing logs onto console
    private void printEventLog() {
        for (model.Event e : EventLog.getInstance()) {
            System.out.println(e.toString());
        }

        frame.dispose();
        System.exit(0);
    }

    // EFFECTS: creates Top Panel
    private void createTopPanel() {

        topPanel = new JPanel(); // for menu buttons
        topPanel.setBackground(new Color(63, 110, 66));
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));

    }

    // EFFECTS: creates a button panel for top panel
    private void addButtonPanel() {
        buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setOpaque(false);
        buttonPanel.add(save);
        buttonPanel.add(load);
        topPanel.add(buttonPanel);
        topPanel.add(Box.createVerticalStrut(10));
    }

    // EFFECTS: creates Middle Panel
    private void createMiddlePanel() {

        middlePanel = new JPanel(); // to view the lists side by side
        middlePanel.setBackground(new Color(63, 110, 66));
        middlePanel.setLayout(new BoxLayout(middlePanel, BoxLayout.X_AXIS));
    }

    // EFFECTS: creates Bottom Panel
    private void createBottomPanel() {

        bottomPanel = new JPanel(); // for viewing hike details
        bottomPanel.setLayout(new BorderLayout());
        bottomPanel.setBackground(new Color(105, 164, 110));
        bottomPanel.setPreferredSize(new Dimension(1000, 450));
    }

    // EFFECTS: creates main title for application
    private void createMainTitle() {
        // Title
        mainTitle = new JLabel("Track The Trek", SwingConstants.CENTER);
        mainTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainTitle.setFont(new Font("Arial", Font.BOLD, 60));
        mainTitle.setForeground(new Color(222, 153, 197));
        mainTitle.setBorder(BorderFactory.createEmptyBorder(20, 5, 0, 5));
        topPanel.add(mainTitle);
    }

    // EFFECTS: creates save button with icon, saves the progress
    private void saveIcon() {
        ImageIcon saveIcon = new ImageIcon(TrackTheTrekGUI.class.getResource("save.png"));
        Image scaledSave = saveIcon.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH);
        save = new JButton("Save Progress");
        save.setHorizontalTextPosition(SwingConstants.RIGHT);
        save.setIconTextGap(8);
        save.setPreferredSize(new Dimension(150, 30));
        save.setBackground(new Color(246, 224, 236));
        save.addActionListener(this);
        save.setFocusable(false);
        save.setIcon(new ImageIcon(scaledSave));
    }

    // EFFECTS: creates load icon and button, loads the progress that was saved

    private void loadIcon() {
        ImageIcon loadIcon = new ImageIcon(TrackTheTrekGUI.class.getResource("load.png"));
        Image scaledLoad = loadIcon.getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH);
        load = new JButton("Load Progress");
        load.setHorizontalTextPosition(SwingConstants.RIGHT);
        load.setIconTextGap(1);
        load.setPreferredSize(new Dimension(155, 30));
        load.setBackground(new Color(246, 224, 236));
        load.addActionListener(this);
        load.setFocusable(false);
        load.setIcon(new ImageIcon(scaledLoad));
    }

    // EFFECTS: creates left panel in middle panel for Wishlist Hikes (title +
    // button + list)
    private void createLeftPanel() {
        leftPanel = new JPanel(new BorderLayout());
        JPanel topLeftPanel = new JPanel(new BorderLayout());
        topLeftPanel.setBackground(new Color(246, 224, 236));

        JLabel title1 = new JLabel("My Hiking Wishlist", SwingConstants.CENTER);
        title1.setFont(new Font("Arial", Font.ITALIC, 16));

        addW = new JButton("Add a hike");
        styleButton(addW);

        title1.setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 0));
        topLeftPanel.add(title1, BorderLayout.NORTH);
        topLeftPanel.add(addW, BorderLayout.SOUTH);

        leftPanel.add(topLeftPanel, BorderLayout.NORTH);

        wishlist = new DefaultListModel<>();
        JList<String> wishlistList = new JList<>(wishlist); // LIST OF WISHLIST HIKES
        JScrollPane wishlistScroll = new JScrollPane(wishlistList);
        wishlistList.setFont(new Font("Arial", Font.BOLD, 15));

        wishlistScroll.getViewport().setBackground(LIGHT_YELLOW);
        wishlistScroll.setBackground(LIGHT_YELLOW);
        wishlistList.setBackground(LIGHT_YELLOW);
        leftPanel.add(wishlistScroll, BorderLayout.CENTER);
        leftPanel.setBackground(new Color(246, 224, 236));

        middlePanel.add(Box.createHorizontalStrut(40));
        middlePanel.add(leftPanel);
        middlePanel.add(Box.createHorizontalStrut(20));

    }

    // EFFECTS: creates right panel in middle panel for Completed Hikes (title +
    // button + list)
    private void createRightPanel() {
        rightPanel = new JPanel(new BorderLayout());
        JPanel topRightPanel = new JPanel(new BorderLayout());
        topRightPanel.setBackground(new Color(246, 224, 236));

        JLabel title2 = new JLabel("My Completed Hikes", SwingConstants.CENTER);
        title2.setFont(new Font("Arial", Font.ITALIC, 16));

        addC = new JButton("Add a hike");
        styleButton(addC);

        title2.setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 0));
        topRightPanel.add(title2, BorderLayout.CENTER);
        topRightPanel.add(addC, BorderLayout.SOUTH);

        rightPanel.add(topRightPanel, BorderLayout.NORTH);

        completed = new DefaultListModel<>();
        JList<String> completedList = new JList<>(completed); // LIST OF COMPLETED HIKES
        JScrollPane completedScroll = new JScrollPane(completedList);
        completedList.setFont(new Font("Arial", Font.BOLD, 15));

        completedScroll.getViewport().setBackground(LIGHT_YELLOW);
        completedScroll.setBackground(LIGHT_YELLOW);
        completedList.setBackground(LIGHT_YELLOW);
        rightPanel.add(completedScroll, BorderLayout.CENTER);
        rightPanel.setBackground(new Color(246, 224, 236));

        middlePanel.add(rightPanel);
        middlePanel.add(Box.createHorizontalStrut(40));
    }

    // MODIFIES: this
    // EFFECTS: creates subpanels for bottom panel for the view padding
    private void createSubs() {
        subTop = new JPanel();
        subTop.setBackground(new Color(63, 110, 66));
        subTop.setPreferredSize(new Dimension(1000, 20));
        subBot = new JPanel();
        subBot.setBackground(new Color(63, 110, 66));
        subBot.setPreferredSize(new Dimension(1000, 20));
        subRight = new JPanel();
        subRight.setBackground(new Color(63, 110, 66));
        subRight.setPreferredSize(new Dimension(40, 150));
        subLeft = new JPanel();
        subLeft.setBackground(new Color(63, 110, 66));
        subLeft.setPreferredSize(new Dimension(40, 150));

        bottomPanel.add(subTop, BorderLayout.NORTH);
        bottomPanel.add(subBot, BorderLayout.SOUTH);
        bottomPanel.add(subRight, BorderLayout.EAST);
        bottomPanel.add(subLeft, BorderLayout.WEST);
    }

    // MODIFIES: this
    // EFFECTS: creates Panels and ImageIcon for the bottom panel
    private void createHikingDetailPanel() {

        createSubCenter();
        JLabel hikeDetails = createHikeLabel();

        // viewing details area
        hikingDetails = new JPanel(new BorderLayout());
        hikingDetails.setPreferredSize(new Dimension(350, 250));
        subCenter.add(hikingDetails, BorderLayout.EAST);
        hikingDetails.setBackground(new Color(105, 164, 110));
        hikingDetails.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        // when nothing is inputted yet:
        hikingDetails.add(new JLabel("Nothing to view yet!"));

        // image setup
        imageArea = new JPanel(new BorderLayout());
        imageArea.setPreferredSize(new Dimension(350, 250));
        imageArea.setBackground(new Color(105, 164, 110));
        imageArea.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        subCenter.add(imageArea, BorderLayout.CENTER);

        // create image
        ImageIcon hikingIcon = new ImageIcon(TrackTheTrekGUI.class.getResource("hike.jpg"));
        Image scaled = hikingIcon.getImage().getScaledInstance(500, 300, Image.SCALE_SMOOTH);
        JLabel imageLabel = new JLabel(new ImageIcon(scaled));

        imageArea.add(imageLabel, BorderLayout.CENTER);

        // add button for user to click and choose what hike they want to see
        viewDetails = new JButton("view a hike");
        styleButton(viewDetails);

        hikeDetails.setAlignmentX(Component.CENTER_ALIGNMENT);
        viewDetails.setAlignmentX(Component.CENTER_ALIGNMENT);
        subCenterTop.add(hikeDetails);
        subCenterTop.add(viewDetails);
    }

    // EFFECTS: creates sub JPanels for bottom panel
    private void createSubCenter() {
        subCenter = new JPanel(new BorderLayout());
        subCenter.setBackground(new Color(105, 164, 110));

        subCenterTop = new JPanel();
        subCenter.add(subCenterTop, BorderLayout.NORTH);
        subCenterTop.setLayout(new BoxLayout(subCenterTop, BoxLayout.Y_AXIS));
        subCenterTop.setBackground(new Color(105, 164, 110));
        bottomPanel.add(subCenter);
    }

    // EFFECTS: returns a JLabel for bottom panel with the title "Hike Details"
    private JLabel createHikeLabel() {
        JLabel hikeDetails = new JLabel(" Hike Details!");
        hikeDetails.setFont(new Font("Arial", Font.BOLD, 30));
        hikeDetails.setForeground(LIGHT_YELLOW);
        hikeDetails.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));

        return hikeDetails;
    }

    // REQUIRES: button initialization
    // MODIFIES: this
    // EFFECTS: creates a light gray button with a light pink text
    // that will invoke the ActionListener to do something to the application.
    private void styleButton(JButton button) {
        button.addActionListener(this);
        button.setForeground(new Color(246, 237, 243));
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setBackground(Color.lightGray);
        button.setBorder(BorderFactory.createEtchedBorder());
        button.setFocusable(false);
    }

    // REQUIRES: a call to ActionListener
    // MODIFIES: this
    // EFFECTS: based on the button pressed,
    // will display and manage actions based on user interactions
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == save) {
            toSave();
        }

        if (e.getSource() == load) {
            toLoad();
        }

        if (e.getSource() == addW) {
            toAddW();
        }

        if (e.getSource() == addC) {
            toAddC();

        }

        if (e.getSource() == viewDetails) {
            toViewDetails();
        }

    }

    // MODIFIES: this
    // EFFECTS: loads the file saved, if found adds hike name to list, else returns
    // error exception
    private void toLoad() {
        try {
            wishlist.clear();
            completed.clear();
            manager.load();

            for (String hikeName : manager.getWishlistNames()) {
                wishlist.addElement(hikeName);
            }

            for (String hikeName : manager.getCompletedNames()) {
                completed.addElement(hikeName);
            }

        } catch (IOException e1) {
            JOptionPane.showMessageDialog(this, "Failed to load data: " + e1.getMessage(),
                    "Load Error", JOptionPane.ERROR_MESSAGE);
        }

    }

    // MODIFIES: this
    // EFFECTS: save the file, else returns error exception
    private void toSave() {
        try {
            manager.save();
        } catch (FileNotFoundException e1) {
            JOptionPane.showMessageDialog(this, "Failed to save data: " + e1.getMessage(),
                    "Save Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // MODIFIES: this
    // EFFECTS: shows pop ups to user and adds user input to wishlist.
    private void toAddW() {
        String hikeName = JOptionPane.showInputDialog(this, "Enter hike name:");
        String location = JOptionPane.showInputDialog(this, "Enter location:");
        String lengthStr = JOptionPane.showInputDialog(this, "Enter length of hike (km):");
        String date = JOptionPane.showInputDialog(this, "Enter planned hike date:");

        try {
            double length = Double.parseDouble(lengthStr);
            manager.addWishlistHike(hikeName, location, length, date);
            String hike = manager.getIndexW(date, hikeName) + ". " + hikeName;

            wishlist.addElement(hike);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid number for length.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // MODIFIES: this
    // EFFECTS: shows pop ups to user and adds user input to completed hike list.
    private void toAddC() {

        String hikeName = JOptionPane.showInputDialog(this, "Enter hike name:");
        String timeStr = JOptionPane.showInputDialog(this, "Enter the time it took (hrs):");
        String lengthStr = JOptionPane.showInputDialog(this, "Enter length of hike (km):");
        String date = JOptionPane.showInputDialog(this, "Enter date hiked:");
        String rate = JOptionPane.showInputDialog(this, "Rate your hike out of 5:");

        try {
            double length = Double.parseDouble(lengthStr);
            double time = Double.parseDouble(timeStr);
            int rating = Integer.parseInt(rate);
            manager.addCompletedHike(hikeName, time, length, date, rating);
            String hike = manager.getIndexC(date, hikeName) + ". " + hikeName;

            completed.addElement(hike);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid number for length.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // MODIFIES: this
    // EFFECTS: shows pop up with two options for user to view either a completed
    // hike or a wishlist hike. User chooses what hike to see its details using the
    // index shown in the wishlist/completed hikes list
    private void toViewDetails() {
        String[] options = { "Wishlist Hike", "Completed Hike" };
        int choice = JOptionPane.showOptionDialog(
                this,
                "What type of hike do you want to view?",
                "Select Hike Type",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[0]);

        if (choice == JOptionPane.CLOSED_OPTION) {
            return;
        }

        if (choice == 0) {

            choice0();

        } else if (choice == 1) {

            choice1();

        }
    }

    // MODIFIES: this
    // EFFECTS: based on user choice between two buttons => choice 0 would be to ask
    // user what wishlist hike they want to view in detail based on the index.
    // Displays change in the bottom panel by modifying and displaying the hike
    // details
    private void choice0() {
        String indexStr = JOptionPane.showInputDialog(this,
                "What is the hike number (according to the list above)?");
        Integer index = Integer.parseInt(indexStr);

        String htmlText = "<html>" + manager.getToDoHike(index).toString().replace("\n", "<br> <br>")
                + "</html>";
        detailTitle = new JLabel(htmlText);
        detailTitle.setFont(new Font("Arial", Font.BOLD, 15));

        hikingDetails.removeAll();
        hikingDetails.add(detailTitle, BorderLayout.CENTER);
        hikingDetails.revalidate();
        hikingDetails.repaint();
    }

    // MODIFIES: this
    // EFFECTS: based on user choice between two buttons => choice 1 would be to ask
    // user what completed hike they want to view in detail based on the index.
    // Displays change in the bottom panel by modifying and displaying the hike
    // details
    private void choice1() {
        String indexStr = JOptionPane.showInputDialog(this,
                "What is the hike number (according to the list above)?");
        Integer index = Integer.parseInt(indexStr);

        String htmlText = "<html>" + manager.getCompletedHike(index).toString().replace("\n", "<br> <br>")
                + "</html>";
        detailTitle = new JLabel(htmlText);
        detailTitle.setFont(new Font("Arial", Font.BOLD, 15));

        hikingDetails.removeAll();
        hikingDetails.add(detailTitle, BorderLayout.CENTER);
        hikingDetails.revalidate();
        hikingDetails.repaint();
    }

}