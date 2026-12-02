import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.Timer;
import javax.swing.border.EmptyBorder;

public class AFrame extends JFrame implements ActionListener {

    // UI Components
    private JPanel panel;
    private JButton button;
    private JPanel imgPanel;
    private JLabel label;
    private JButton closeButton;
    private JPanel topBar;
    private JPanel quizPanel;
    private JRadioButton[] radioButtons;
    private ButtonGroup buttonGroup;
    private JLabel feedbackLabel;
    private Timer timer;
    JPanel bottomPanel;

    public AFrame(){
        setupFrame();
        setupPanel();
        setupButton();
        setupBottomPanel();
        setupImagePanel();
        setupQuizPanel();

        // Display the window only after all components are initialized
        this.setVisible(true);
    }

    //Configures the main JFrame window properties
    private void setupFrame(){
        // Load and set the custom window and taskbar icon
        ImageIcon flag = new ImageIcon("images/flag.png");
        this.setIconImage(flag.getImage());
        this.setTitle("Window");
        this.setSize(600,400);
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
    }

    //Initializes the root container panel using BorderLayout
    private void setupPanel(){
        panel = new JPanel();
        // Set the background color to magenta for the main panel
        panel.setBackground(Color.MAGENTA);
        panel.setLayout(new BorderLayout());
        this.add(panel);
    }

    //Creates and styles the main action button
    private void setupButton(){
        button = new JButton("New Zealand");
        // Buttonn's background color
        button.setBackground(Color.CYAN);
        // Buttonn's text color
        button.setForeground(Color.BLUE);
        // Buttonn's font style and size
        button.setFont(new Font("Comic Sans MS", Font.BOLD, 24));
        // Set the button's preferred size to ensure consistent dimensions
        button.setPreferredSize(new Dimension(200, 50));
        // Remove the default focus painting to enhance visual appeal
        button.setFocusPainted(false);
        button.addActionListener(this);
    }

    //Wraps the button inside a bottom-aligned container to preserve its preferred size and add bottom padding
    private void setupBottomPanel(){
        bottomPanel = new JPanel();
        // SetOpaque(false) allows the background color of the parent panel to show through
        bottomPanel.setOpaque(false);
        bottomPanel.setBorder(new EmptyBorder(0,0,25,0));
        bottomPanel.add(button);
        panel.add(bottomPanel, BorderLayout.SOUTH);
    }

    // Handles click events for showing and hiding the image panel
    @Override 
    public void actionPerformed(ActionEvent e){
    if (e.getSource() == button) {
        // Hide the quiz and bottom panel and show the image panel when the main button is clicked
        quizPanel.setVisible(false);
        bottomPanel.setVisible(false);
        showImage("images/nz.png");
    } else if (e.getSource() == closeButton) {
        // Hide the image panel and show the quiz and bottom panel when the close button is clicked
        quizPanel.setVisible(true);
        bottomPanel.setVisible(true);
        imgPanel.setVisible(false);
    }
    }

    // Initializes the center container for the image and close button
    private void setupImagePanel(){
        imgPanel = new JPanel(new BorderLayout());
        imgPanel.setOpaque(false);
        // Add padding around the image panel to prevent it from touching the edges of the window
        imgPanel.setBorder(new EmptyBorder(20, 40, 10, 40));
        imgPanel.setVisible(false);

        closeButtonPanel();

        label = new JLabel();
        label.setHorizontalAlignment(JLabel.CENTER);

        imgPanel.add(topBar,BorderLayout.NORTH);
        imgPanel.add(label,BorderLayout.CENTER);

        panel.add(imgPanel, BorderLayout.CENTER);
    }

    // Creates the top-right bar containing the close ("X") button
    private void closeButtonPanel(){
        topBar = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        topBar.setOpaque(false);

        closeButton = new JButton("X");
        closeButton.setBackground(Color.RED);
        closeButton.setForeground(Color.WHITE);
        closeButton.setFocusPainted(false);
        closeButton.addActionListener(this);
        topBar.add(closeButton);
    }

    // Loads, scales, and displays the image from the given file path
    private void showImage(String path){
        ImageIcon img = new ImageIcon(path);
        Image scaledImg = img.getImage().getScaledInstance(1100, 650, Image.SCALE_SMOOTH);
        label.setIcon(new ImageIcon(scaledImg));
        imgPanel.setVisible(true);
    }

    // Initializes the top container that holds the quiz question and options
    private void setupQuizPanel() {
        quizPanel = new JPanel();
        quizPanel.setLayout(new BoxLayout(quizPanel, BoxLayout.Y_AXIS));
        quizPanel.setOpaque(false);
        quizPanel.setBorder(new EmptyBorder(30, 0, 10, 0));

        // Create and style the question label
        questionLabel();
        // Space between question and options
        quizPanel.add(Box.createVerticalStrut(40));
        // Inner panel with 2 rows x 2 columns GridLayout for the radio buttons
        optionsPanel();
        // Creates and styles the submit button
        submitButton();

        panel.add(quizPanel, BorderLayout.NORTH);
    }

    // Create and style the question label
    private void questionLabel(){
        JLabel questionLabel = new JLabel("What is the capital of New Zealand?");
        questionLabel.setFont(new Font("Comic Sans MS", Font.BOLD, 28));
        questionLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        quizPanel.add(questionLabel);
    }

    // Inner panel with 2 rows x 2 columns GridLayout for the radio buttons
    private void optionsPanel(){
        JPanel optionsPanel = new JPanel(new GridLayout(2, 2, 300, 40));
        optionsPanel.setOpaque(false);
        optionsPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        String[] options = {"Auckland", "Wellington", "Christchurch", "Hamilton"};
        radioButtons = new JRadioButton[options.length];
        buttonGroup = new ButtonGroup();
        // Create and style the radio buttons for each option
        for (int i = 0; i < options.length; i++) {
            radioButtons[i] = new JRadioButton(options[i]);
            radioButtons[i].setFont(new Font("Comic Sans MS", Font.PLAIN, 28));
            radioButtons[i].setAlignmentX(Component.CENTER_ALIGNMENT);
            radioButtons[i].setOpaque(false);
            radioButtons[i].setFocusPainted(false);

            buttonGroup.add(radioButtons[i]);
            optionsPanel.add(radioButtons[i]);
        }

        // Prevents BoxLayout from stretching the 2x2 grid across the full screen width
        optionsPanel.setMaximumSize(optionsPanel.getPreferredSize());
        quizPanel.add(optionsPanel);
    }

    // Creates and styles the submit button
    private void submitButton(){
        JButton submitButton = new JButton("Submit");
        submitButton.setBackground(Color.CYAN);
        submitButton.setForeground(Color.BLUE);
        submitButton.setFont(new Font("Comic Sans MS", Font.BOLD, 24));
        submitButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        submitButton.setFocusPainted(false);

        // Add action listener to handle answer checking when the submit button is clicked
        submitButton.addActionListener(e -> checkedAnswer());

        quizPanel.add(submitButton);

        // Δημιουργία του label για το timed μήνυμα (αρχικά κενό)
        feedbackLabel = new JLabel(" ");
        feedbackLabel.setFont(new Font("Comic Sans MS", Font.BOLD, 22));
        feedbackLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        quizPanel.add(feedbackLabel);
    }

    //  Checks the selected answer and displays feedback accordingly
    private void checkedAnswer(){
        if (radioButtons[1].isSelected()){
            showTimedMessage("Correct!", Color.GREEN);
        }
        else if(buttonGroup.getSelection() == null){
            showTimedMessage("Please select an answer.", Color.ORANGE);
        }
        else{
            showTimedMessage("Incorrect. Try again!", Color.RED);
        }
    }

    // Displays a message for 3 seconds and then clears it
    private void showTimedMessage(String message, Color color) {
        feedbackLabel.setText(message);
        feedbackLabel.setForeground(color);

        // If a timer is already running, stop it before starting a new one
        if (timer != null && timer.isRunning()) {
            timer.stop();
        }

        // Create a new timer that will clear the message after 3 seconds
        timer = new Timer(3000, e -> feedbackLabel.setText(" "));
        timer.setRepeats(false); // Ensure the timer only runs once
        timer.start();
    }
}