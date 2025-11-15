package com.studenthub;

import javax.swing.*;
import java.awt.*;

public class MainDashboard extends JFrame {
    private String username;
    private JPanel contentArea;

    public MainDashboard(String username) {
        this.username = username;
        setTitle("Student Assistant - " + username);
        // set title font size larger
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);

        JPanel left = new JPanel();
        left.setBackground(Color.LIGHT_GRAY);
        left.setLayout(new GridLayout(5,1,6,6));
        JButton btnAssign = new JButton("Assignments & Notes");
        JButton btnQuiz = new JButton("Offline Quiz");

        JButton btnTime = new JButton("Daily Time Sheet");
        JButton btnTodo = new JButton("To-Do List");
        JButton btnLogout = new JButton("Logout");



        // coloring buttons---------------------------///
        btnAssign.setBackground(new Color(112, 178, 178));
        btnAssign.setForeground(Color.WHITE);
        btnQuiz.setBackground(new Color(12, 43, 78));
        btnQuiz.setForeground(Color.WHITE);
        // expense tracker removed
        btnTime.setBackground(new Color(255, 198, 157));
        btnTime.setForeground(Color.WHITE);
        btnTodo.setBackground(new Color(230, 245, 255));
        btnTodo.setForeground(Color.BLACK);
        btnLogout.setBackground(new Color(226, 65, 65));
        btnLogout.setForeground(Color.WHITE);
        //-----------------------------------------/////


        left.add(btnAssign); left.add(btnQuiz);  left.add(btnTime); left.add(btnTodo); left.add(btnLogout);

    // content area (no background image)
    contentArea = new JPanel();
    contentArea.setLayout(new BorderLayout());
    contentArea.setBackground(new Color(230,245,255));

    // welcome label centered in the middle of the content area
    JLabel welcome = new JLabel("Welcome to Student Assistant, " + username);
    welcome.setFont(new Font("Arial", Font.BOLD, 32));
    welcome.setHorizontalAlignment(SwingConstants.CENTER);
    welcome.setVerticalAlignment(SwingConstants.CENTER);
    welcome.setForeground(Color.BLACK);

    JPanel centerPanel = new JPanel(new GridBagLayout());
    centerPanel.setOpaque(false);
    centerPanel.add(welcome);
    contentArea.add(centerPanel, BorderLayout.CENTER);
    
        ///-----------------------------------------/////
    
    
        btnAssign.addActionListener(e -> switchTo(new AssignmentUI(username)));
        btnQuiz.addActionListener(e -> switchTo(new QuizUI(username)));
        btnTime.addActionListener(e -> switchTo(new DailyTimeUI(username)));
        btnTodo.addActionListener(e -> switchTo(new TodoUI(username)));
        btnLogout.addActionListener(e -> { dispose(); new LoginFrame(); });

        getContentPane().setLayout(new BorderLayout(8,8));
        getContentPane().add(left, BorderLayout.WEST);
        getContentPane().add(contentArea, BorderLayout.CENTER);

        setVisible(true);
    }

    private void switchTo(BaseUI ui) {
        contentArea.removeAll();
        contentArea.add(ui.getPanel(), BorderLayout.CENTER);
        contentArea.revalidate();
        contentArea.repaint();
    }

    // No image-loading helpers: dashboard uses a plain background to avoid depending on external images.
}
