import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class AFrame extends JFrame implements ActionListener {

    // UI Components
    private JPanel panel;
    private JButton button;
    private JPanel imgPanel;
    private JLabel label;
    private JButton closeButton;
    private JPanel topBar;

    public AFrame(){
        setupFrame();
        setupPanel();
        setupButton();
        setupBottomPanel();
        setupImagePanel();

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
        panel.setBackground(Color.MAGENTA);
        panel.setLayout(new BorderLayout());
        this.add(panel);
    }

    //Creates and styles the main action button
    private void setupButton(){
        button = new JButton("New Zealand");
        button.setBackground(Color.CYAN);
        button.setForeground(Color.BLUE);
        button.setFont(new Font("Comic Sans MS", Font.BOLD, 24));
        button.setPreferredSize(new Dimension(200, 50));
        button.setFocusPainted(false);
        button.addActionListener(this);
    }

    //Wraps the button inside a bottom-aligned container to preserve its preferred size and add bottom padding
    private void setupBottomPanel(){
        JPanel bottomPanel = new JPanel();
        bottomPanel.setOpaque(false);
        bottomPanel.setBorder(new EmptyBorder(0,0,25,0));
        bottomPanel.add(button);
        panel.add(bottomPanel, BorderLayout.SOUTH);
    }

    // Handles click events for showing and hiding the image panel
    @Override 
    public void actionPerformed(ActionEvent e){
    if (e.getSource() == button) {
        showImage("images/nz.png");
    } else if (e.getSource() == closeButton) {
        imgPanel.setVisible(false);
    }
    }

    // Initializes the center container for the image and close button
    private void setupImagePanel(){
        imgPanel = new JPanel(new BorderLayout());
        imgPanel.setOpaque(false);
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
}