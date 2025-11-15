package com.studenthub;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.util.*;
import com.studenthub.models.QuizQuestion;
public class QuizUI extends BaseUI {
    private JPanel panel;
    private java.util.List<QuizQuestion> questions;
    private int current = 0;
    private ButtonGroup grp;
    private JPanel questionArea;
    private Font examFont;
    // exam state
    private boolean inExam = false;
    private java.util.List<QuizQuestion> examQuestions;
    private java.util.Map<Integer, String> userAnswers = new java.util.HashMap<>();

    public QuizUI(String username) {
        super(username);
    panel = new JPanel(new BorderLayout(6,6));
    // Color bg = new Color rgb(15, 66, 124);
    Color bg = new Color (15, 66, 124);
    panel.setBackground(bg);
        // final
    // main question area (right side of split)
    questionArea = new JPanel(new BorderLayout());
    questionArea.setBackground(bg);

    // navigation / submit controls for exam (will be placed in the right pane)
    // larger font for exam page
    examFont = new Font("SansSerif", Font.BOLD, 16);
    JPanel controls = new JPanel();
    controls.setBackground(bg);
        JButton prev = new JButton("Prev");
        JButton next = new JButton("Next");
        JButton submit = new JButton("Submit");
        prev.setFont(examFont); next.setFont(examFont); submit.setFont(examFont);
        controls.add(prev); controls.add(next); controls.add(submit);

    // admin / upload UI (single panel, left side)
    JPanel uploadPanel = new JPanel();
    uploadPanel.setLayout(new BoxLayout(uploadPanel, BoxLayout.Y_AXIS));
    // set requested background color rgb(12, 43, 78)
    Color uploadBg = new Color (17, 61, 112);
    uploadPanel.setBackground(uploadBg);
    // larger font for the upload form
    Font formFont = new Font("SansSerif", Font.PLAIN, 16);
    // standard vertical gap used throughout the upload form
    final int GAP = 10;

    // Start Exam button used on the exam page
    JButton startExamBtn = new JButton("Start Exam");
    startExamBtn.setFont(formFont);
   
    startExamBtn.setForeground(Color.WHITE);
    ///----------button color change end-----------///
    startExamBtn.setBackground(new Color(12, 43, 78));
    prev.setBackground(new Color(12, 43, 78));
    next.setBackground(new Color(12, 43, 78));
    submit.setBackground(new Color(12, 43, 78));
    prev.setForeground(Color.WHITE);
    next.setForeground(Color.WHITE);
    submit.setForeground(Color.WHITE);

    ///----------------------------////
    JLabel uploadTitle = new JLabel("Add question (enter question, 3 options, and select correct answer):");
    uploadTitle.setFont(formFont);
    uploadTitle.setForeground(Color.WHITE);
    uploadTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
    // reduce top padding so the form starts higher
    uploadPanel.add(Box.createRigidArea(new Dimension(0,2)));
    uploadPanel.add(uploadTitle);
    uploadPanel.add(Box.createRigidArea(new Dimension(0,2)));

    JTextField qField = new JTextField();
    qField.setFont(formFont);
    Dimension questionSize = new Dimension(1000, 20);
    qField.setPreferredSize(questionSize);
    qField.setMaximumSize(questionSize);
    // dark theme for text fields
    Color fieldBg = new Color(34,34,34);
    qField.setBackground(fieldBg);
    qField.setForeground(Color.WHITE);
    qField.setCaretColor(Color.WHITE);
    
        // standard label width used for question/options alignment
        Dimension labelWidth = new Dimension(110, 28);

    // question field with a leading "Question:" label to align with options
    // use GridBagLayout so the text field sits immediately to the right of the label
    JPanel qRow = new JPanel(new GridBagLayout()); qRow.setOpaque(false);
    GridBagConstraints gbc = new GridBagConstraints();
    // reduce vertical insets so the question row sits closer to the top and options below
    gbc.insets = new Insets(0, GAP, 0, GAP);
    // label on the left, right-aligned inside its cell
    gbc.gridx = 0; gbc.gridy = 0; gbc.anchor = GridBagConstraints.EAST; gbc.fill = GridBagConstraints.NONE;
    JLabel lq = new JLabel("Question :"); lq.setFont(formFont); lq.setForeground(Color.WHITE);
    lq.setPreferredSize(labelWidth); lq.setHorizontalAlignment(SwingConstants.RIGHT);
    qRow.add(lq, gbc);
    // question field to the right, keep preferred size (1000x20)
    gbc.gridx = 1; gbc.gridy = 0; gbc.anchor = GridBagConstraints.WEST; gbc.fill = GridBagConstraints.NONE;
    qRow.add(qField, gbc);
    qRow.setAlignmentX(Component.LEFT_ALIGNMENT);
    uploadPanel.add(qRow);
    // enforce standard widths for form fields and the upload panel
    Dimension formWidth = new Dimension(950, 50);
    qField.setPreferredSize(formWidth);
    qField.setMaximumSize(formWidth);
    // keep the upload panel wide enough so the 1000px question field fits
    // reduce height so form components sit higher in the panel
    uploadPanel.setPreferredSize(new Dimension(1120, 420));
    uploadPanel.setMaximumSize(new Dimension(1300, 800));

    // options stacked vertically
    JTextField o1 = new JTextField();
    JTextField o2 = new JTextField();
    JTextField o3 = new JTextField();
    o1.setFont(formFont); o2.setFont(formFont); o3.setFont(formFont);
        Dimension optionSize = new Dimension(380, 30);
        o1.setPreferredSize(optionSize); o1.setMaximumSize(optionSize);
        o2.setPreferredSize(optionSize); o2.setMaximumSize(optionSize);
        o3.setPreferredSize(optionSize); o3.setMaximumSize(optionSize);
    // dark theme for option fields
    o1.setBackground(fieldBg); o1.setForeground(Color.WHITE); o1.setCaretColor(Color.WHITE);
    o2.setBackground(fieldBg); o2.setForeground(Color.WHITE); o2.setCaretColor(Color.WHITE);
    o3.setBackground(fieldBg); o3.setForeground(Color.WHITE); o3.setCaretColor(Color.WHITE);

    JPanel labeled1 = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 4)); labeled1.setOpaque(false);
    JLabel l1 = new JLabel("Option 1 :"); l1.setFont(formFont); l1.setForeground(Color.WHITE);
    // fixed label width for consistent alignment
    l1.setPreferredSize(labelWidth); l1.setHorizontalAlignment(SwingConstants.RIGHT);
    labeled1.add(l1);
    // ensure the field keeps the preferred size inside FlowLayout
    o1.setPreferredSize(optionSize);
    labeled1.add(o1);
    labeled1.setAlignmentX(Component.LEFT_ALIGNMENT);

    JPanel labeled2 = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 4)); labeled2.setOpaque(false);
    JLabel l2 = new JLabel("Option 2 :"); l2.setFont(formFont); l2.setForeground(Color.WHITE);
    l2.setPreferredSize(labelWidth); l2.setHorizontalAlignment(SwingConstants.RIGHT);
    labeled2.add(l2);
    o2.setPreferredSize(optionSize);
    labeled2.add(o2);
    labeled2.setAlignmentX(Component.LEFT_ALIGNMENT);

    JPanel labeled3 = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 4)); labeled3.setOpaque(false);
    JLabel l3 = new JLabel("Option 3 :"); l3.setFont(formFont); l3.setForeground(Color.WHITE);
    l3.setPreferredSize(labelWidth); l3.setHorizontalAlignment(SwingConstants.RIGHT);
    labeled3.add(l3);
    o3.setPreferredSize(optionSize);
    labeled3.add(o3);
    labeled3.setAlignmentX(Component.LEFT_ALIGNMENT);
        
    uploadPanel.add(labeled1);
    uploadPanel.add(Box.createRigidArea(new Dimension(0,1)));
    uploadPanel.add(labeled2);
    uploadPanel.add(Box.createRigidArea(new Dimension(0,1)));
    uploadPanel.add(labeled3);
    uploadPanel.add(Box.createRigidArea(new Dimension(0,4)));

    JPanel row4 = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 4)); row4.setOpaque(false);
    JLabel lc = new JLabel("Correct:"); lc.setFont(formFont); lc.setForeground(Color.WHITE);
    lc.setPreferredSize(labelWidth); lc.setHorizontalAlignment(SwingConstants.RIGHT);
    JComboBox<String> correct = new JComboBox<>(new String[]{"Option 1","Option 2","Option 3"});
    correct.setFont(formFont);
    correct.setBackground(fieldBg);
    correct.setForeground(Color.WHITE);
        Dimension comboSize = new Dimension(180, 28);
        correct.setPreferredSize(comboSize);
        correct.setMaximumSize(comboSize);
    row4.add(lc); row4.add(correct);
    row4.setAlignmentX(Component.LEFT_ALIGNMENT);
    uploadPanel.add(row4);

    uploadPanel.add(Box.createRigidArea(new Dimension(0,GAP)));
    JButton uploadQ = new JButton("Upload Question");
    uploadQ.setBackground(new Color(12, 43, 78));
    uploadQ.setForeground(Color.WHITE);
    uploadQ.setFont(formFont);
    uploadQ.setAlignmentX(Component.LEFT_ALIGNMENT);
    uploadPanel.add(uploadQ);
    // small bottom padding instead of glue so components don't get pushed too low
    uploadPanel.add(Box.createRigidArea(new Dimension(0,2)));

    // right side: exam panel holds the question area and controls
    JPanel examPanel = new JPanel(new BorderLayout());
    examPanel.setBackground(bg);
    // place Start Exam button on the Exam page (top-right)
    // place the Start Exam button centered at the top of the Exam page with padding
    JPanel examTop = new JPanel(new FlowLayout(FlowLayout.CENTER));
    examTop.setBackground(bg);
    examTop.setBorder(BorderFactory.createEmptyBorder(10, 0, 8, 0));
    examTop.add(startExamBtn);
    examPanel.add(examTop, BorderLayout.NORTH);
    examPanel.add(questionArea, BorderLayout.CENTER);
    examPanel.add(controls, BorderLayout.SOUTH);

    // pages: Upload (tab 0) and Exam (tab 1)
    final JTabbedPane tabs = new JTabbedPane();
    tabs.addTab("Upload Question", uploadPanel);
    tabs.addTab("Exam", examPanel);
    panel.add(tabs, BorderLayout.CENTER);

    loadQuestions();
    showQuestion(0);
        prev.addActionListener(e -> {
            saveCurrentAnswer();
            showQuestion(current-1);
        });
        next.addActionListener(e -> {
            saveCurrentAnswer();
            showQuestion(current+1);
        });
        submit.addActionListener(e -> finishQuiz());
        // upload question handler
        uploadQ.addActionListener(e -> {
            String qtxt = qField.getText().trim();
            String s1 = o1.getText().trim();
            String s2 = o2.getText().trim();
            String s3 = o3.getText().trim();
            if (qtxt.isEmpty() || s1.isEmpty() || s2.isEmpty() || s3.isEmpty()) { JOptionPane.showMessageDialog(panel, "Fill question and all three options"); return; }
            int idx = correct.getSelectedIndex();
            String answer = idx==0?s1: idx==1?s2: s3;
            String line = String.join("|", qtxt, s1+";;"+s2+";;"+s3, answer);
            Utils.appendLine(new File(Utils.DATA_FOLDER, "quiz_questions.txt"), line);
            JOptionPane.showMessageDialog(panel, "Question uploaded");
            // clear inputs and reload
            qField.setText(""); o1.setText(""); o2.setText(""); o3.setText(""); correct.setSelectedIndex(0);
            loadQuestions();
        });

        startExamBtn.addActionListener(e -> {
            startExam();
            // switch to Exam tab when starting
            try {
                tabs.setSelectedComponent(examPanel);
            } catch (Exception ignore) {}
        });
    }

    private void loadQuestions() {
        try {
            // prefer user-provided file in data folder
            File f = new File(Utils.DATA_FOLDER, "quiz_questions.txt");
            questions = new ArrayList<>();
            if (f.exists()) {
                java.util.List<String> lines = Utils.readAllLines(f);
                for (String l : lines) {
                    if (l == null || l.trim().isEmpty()) continue;
                    try {
                        String[] parts = l.split("\\|");
                        String qtxt = parts.length>0?parts[0]:"";
                        String[] opts = parts.length>1?parts[1].split(";;"): new String[]{"","",""};
                        String ans = parts.length>2?parts[2]:"";
                        questions.add(new QuizQuestion(qtxt, Arrays.asList(opts), ans));
                    } catch (Exception ex) { ex.printStackTrace(); }
                }
            }
            //if still empty, add sample fallback
            if (questions.isEmpty()) {
                questions.add(new QuizQuestion("2+2=?", Arrays.asList("3","4","5"), "4"));
                questions.add(new QuizQuestion("Capital of France?", Arrays.asList("Paris","Rome","London"), "Paris"));
            }
        } catch (Exception ex) { ex.printStackTrace(); questions = new ArrayList<>(); }
    }
    private void showQuestion(int idx) {
        if(idx < 0 || idx >= questions.size()) return;
        current = idx;
        questionArea.removeAll();
        QuizQuestion q = inExam ? examQuestions.get(idx) : questions.get(idx);
    // put question and options inside a titled box so the Exam page shows only them in this area
    JPanel qBox = new JPanel(new BorderLayout());
    // set exam question area to dark background for better contrast with the rest of the UI
    Color examBg = new Color(34, 34, 34);
    qBox.setBackground(examBg);
        // create a titled border and set its title color/font to be visible on dark bg
        javax.swing.border.TitledBorder tb = BorderFactory.createTitledBorder("Question");
        tb.setTitleColor(Color.WHITE);
        tb.setTitleFont(examFont);
        qBox.setBorder(tb);
        JLabel qlbl = new JLabel((idx+1) + ". " + q.getQuestion());
        // make exam question label larger when on exam and visible on dark bg
        qlbl.setFont(examFont);
        qlbl.setForeground(Color.WHITE);
        qBox.add(qlbl, BorderLayout.NORTH);
    JPanel opts = new JPanel(new GridLayout(q.getOptions().size(),1));
    opts.setBackground(examBg);
        grp = new ButtonGroup();
        // slightly larger option font and touch area for easier clicking
        Font optionFont = examFont.deriveFont(18f);
        for(String o : q.getOptions()) {
            JRadioButton r = new JRadioButton(o);
            r.setActionCommand(o);
            r.setOpaque(false);
            r.setForeground(Color.WHITE);
            r.setFont(optionFont); // larger option font
            r.setIconTextGap(12);
            r.setMargin(new Insets(6, 8, 6, 8));
            // prefer taller buttons so the click area is larger
            r.setPreferredSize(new Dimension(0, 40));
            // use a custom larger radio icon and hide the button's default border
            int iconSize = 20;
            CircleRadioIcon off = new CircleRadioIcon(iconSize, Color.WHITE, false);
            CircleRadioIcon on = new CircleRadioIcon(iconSize, Color.WHITE, true);
            r.setIcon(off);
            r.setSelectedIcon(on);
            r.setBorderPainted(false);
            r.setContentAreaFilled(false);
            r.setFocusPainted(false);
            grp.add(r); opts.add(r);
            // if exam mode and user already answered this index, pre-select
            if (inExam) {
                String prev = userAnswers.get(idx);
                if (prev != null && prev.equals(o)) {
                    r.setSelected(true);
                }
            }
        }
        qBox.add(opts, BorderLayout.CENTER);
        questionArea.add(qBox, BorderLayout.CENTER);
        questionArea.revalidate(); questionArea.repaint();
    }

    private void finishQuiz() {
        if (!inExam) {
            // non-exam submit: keep existing placeholder behavior
            String line = String.join(",", username, "0", new Date().toString());
            Utils.appendLine(new File(Utils.DATA_FOLDER, "results.csv"), line);
            JOptionPane.showMessageDialog(panel, "Quiz saved (score placeholder). Extend scoring logic per-question if needed.");
            return;
        }
        // exam submit: evaluate answers
        saveCurrentAnswer();
        int correct = 0;
        int total = examQuestions.size();
        for (int i = 0; i < total; i++) {
            String sel = userAnswers.get(i);
            String ans = examQuestions.get(i).getAnswer();
            if (sel != null && sel.equals(ans)) correct++;
        }
        String line = String.join(",", username, String.valueOf(correct), new Date().toString());
        Utils.appendLine(new File(Utils.DATA_FOLDER, "results.csv"), line);
        JOptionPane.showMessageDialog(panel, String.format("Exam finished: %d / %d correct", correct, total));
        // exit exam mode
        inExam = false; examQuestions = null; userAnswers.clear();
    }
    // Start Exam
    private void startExam() {
        if (questions == null || questions.isEmpty()) { JOptionPane.showMessageDialog(panel, "No questions available. Add some first."); return; }
        inExam = true;
        examQuestions = new ArrayList<>(questions);
        java.util.Collections.shuffle(examQuestions);
        userAnswers.clear();
        current = 0;
        showQuestion(current);
        JOptionPane.showMessageDialog(panel, "Exam started. Answer the questions and click Submit when done.");
    }

    private void saveCurrentAnswer() {
        if (!inExam || grp == null) return;
        ButtonModel bm = grp.getSelection();
        if (bm != null) {
            userAnswers.put(current, bm.getActionCommand());
        }
    }

    @Override
    public JPanel getPanel() { return panel; }

    // small custom radio icon to provide a larger, flat radio circle without default borders
    private static class CircleRadioIcon implements Icon {
        private final int size;
        private final Color color;
        private final boolean selected;

        CircleRadioIcon(int size, Color color, boolean selected) {
            this.size = size;
            this.color = color;
            this.selected = selected;
        }

        @Override
        public void paintIcon(Component c, Graphics g, int x, int y) {
            Graphics2D g2 = (Graphics2D) g.create();
            try {
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                // draw outer ring (subtle)
                // g2.setColor(new Color(200,200,200,150));
                g2.setColor(Color.white);
                g2.setStroke(new BasicStroke(2f));
                g2.drawOval(x+1, y+1, size-3, size-3);
                if (selected) {
                    // inner filled dot when selected
                    g2.setColor(color);
                    int dot = size/2;
                    int dx = x + (size - dot)/2;
                    int dy = y + (size - dot)/2;
                    g2.fillOval(dx, dy, dot, dot);
                }
            } finally {
                g2.dispose();
            }
        }

        @Override
        public int getIconWidth() { return size; }

        @Override
        public int getIconHeight() { return size; }
    }
}
