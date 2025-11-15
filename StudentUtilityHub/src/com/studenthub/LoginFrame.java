package com.studenthub;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginFrame extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;

    public LoginFrame() {
    setTitle("Student Utility Hub - Login");
    setDefaultCloseOperation(EXIT_ON_CLOSE);
    // prefer a reasonable default size and let pack() adjust to content
    setPreferredSize(new Dimension(640, 420));

        // try to load the app logo image from common locations (classpath first, then project folders)
        Image logo = loadLogoImage();
        if (logo != null) setIconImage(logo);

        // Try to load a specific login picture and show it on the left side.
        Image loginPic = null;
        try { loginPic = loadLoginImage(); } catch (Exception ignored) {}

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(new Color(230, 245, 255));

        // Left: picture area
        JLabel picLabel = new JLabel();
        picLabel.setHorizontalAlignment(SwingConstants.CENTER);
        picLabel.setVerticalAlignment(SwingConstants.CENTER);
        if (loginPic != null) {
            int targetW = 360;
            int targetH = 320;
            Image scaled = loginPic.getScaledInstance(targetW, targetH, Image.SCALE_SMOOTH);
            picLabel.setIcon(new ImageIcon(scaled));
        }
    picLabel.setPreferredSize(new Dimension(360, 320));
    main.add(picLabel, BorderLayout.WEST);

        // Right: form panel
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(new Color(251, 249, 247));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(8,8,8,8);
        c.gridx = 0; c.gridy = 0; c.anchor = GridBagConstraints.WEST; form.add(new JLabel("Username:"), c);
        c.gridx = 1; usernameField = new JTextField(16); usernameField.setBackground(Color.WHITE); form.add(usernameField, c);
        c.gridx = 0; c.gridy = 1; c.anchor = GridBagConstraints.WEST; form.add(new JLabel("Password:"), c);
        c.gridx = 1; passwordField = new JPasswordField(16); passwordField.setBackground(Color.WHITE); form.add(passwordField, c);

        JButton loginBtn = new JButton("Login");
        JButton signBtn = new JButton("Sign Up");
        // button colors
        signBtn.setBackground(new Color(8, 102, 255)); signBtn.setForeground(Color.WHITE);
        loginBtn.setBackground(new Color(66, 183, 42)); loginBtn.setForeground(Color.WHITE);
        c.gridx = 0; c.gridy = 2; c.anchor = GridBagConstraints.CENTER; form.add(loginBtn, c);
        c.gridx = 1; form.add(signBtn, c);

        loginBtn.addActionListener(e -> doLogin());
        signBtn.addActionListener(e -> doSignup());

        main.add(form, BorderLayout.CENTER);

        add(main);
        // let layout compute sizes based on preferred sizes, then center on screen
        pack();
        setLocationRelativeTo(null);
        // enforce fixed window size (width x height)
        setSize(720, 360);
        setResizable(false);
        
        setVisible(true);
    }

    // Try several common locations to load an image named "app logo.png" or "applogo.png".
    private Image loadLogoImage() {
        // Directly load the known file in the project source folder.
        // This avoids any recursive search and is deterministic.
        String direct = "src" + java.io.File.separator + "com" + java.io.File.separator + "studenthub" + java.io.File.separator + "color app logo.png";
        try {
            java.io.File f = new java.io.File(direct);
            if (f.exists()) return new ImageIcon(f.getAbsolutePath()).getImage();
        } catch (Exception ignored) {}

        // Fallback: try classpath resource at /com/studenthub/color app logo.png
        try {
            java.net.URL u = getClass().getResource("/com/studenthub/color app logo.png");
            if (u != null) return new ImageIcon(u).getImage();
        } catch (Exception ignored) {}

        return null;
    }

    // Load the login page picture `loginpic.png` directly from src/com/studenthub or classpath
    private Image loadLoginImage() {
        String direct = "src" + java.io.File.separator + "com" + java.io.File.separator + "studenthub" + java.io.File.separator + "loginpic.png";
        try {
            java.io.File f = new java.io.File(direct);
            if (f.exists()) return new ImageIcon(f.getAbsolutePath()).getImage();
        } catch (Exception ignored) {}
        try {
            java.net.URL u = getClass().getResource("/com/studenthub/loginpic.png");
            if (u != null) return new ImageIcon(u).getImage();
        } catch (Exception ignored) {}

        return null;
    }

    private static class BackgroundPanel extends JPanel {
        private final Image bg;
        BackgroundPanel(Image bg) {
            this.bg = bg;
            setLayout(new GridBagLayout());
        }
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (bg != null) {
                g.drawImage(bg, 0, 0, getWidth(), getHeight(), this);
            } else {
                // fallback background color
                g.setColor(new Color(230, 245, 255));
                g.fillRect(0,0,getWidth(),getHeight());
            }
        }
    }

    private void doLogin() {
        String user = usernameField.getText().trim();
        String pass = new String(passwordField.getPassword()).trim();
        if(user.isEmpty() || pass.isEmpty()) { JOptionPane.showMessageDialog(this, "Enter username & password"); return; }
        boolean ok = Utils.checkCredentials(user, pass);
        if(ok) {
            dispose();
            new MainDashboard(user);
        } else {
            JOptionPane.showMessageDialog(this, "Invalid credentials");
        }
    }

    private void doSignup() {
        String user = usernameField.getText().trim();
        String pass = new String(passwordField.getPassword()).trim();
        if(user.isEmpty() || pass.isEmpty()) { JOptionPane.showMessageDialog(this, "Enter username & password"); return; }
        boolean created = Utils.createUser(user, pass);
        if(created) JOptionPane.showMessageDialog(this, "Account created. You can now login.");
        else JOptionPane.showMessageDialog(this, "User already exists.");
    }
}
