import javax.swing.*;
import java.util.List;
import java.awt.event.*;
import java.awt.*;
import java.util.Collections;
import java.util.ArrayList;


class Question {
    String questionText;
    String[] options;
    char correctOption;

    public Question(String questionText, String[] options, char correctOption) {
        this.questionText = questionText;
        this.options = options;
        this.correctOption = correctOption;
    }

    public boolean isCorrect(char userAnswer) {
        return Character.toUpperCase(userAnswer) == Character.toUpperCase(correctOption);
    }
}

public class AptitudeTestGUI extends JFrame implements ActionListener {
    private List<Question> questions;
    private int currentQuestionIndex = 0;
    private int score = 0;

    private JLabel questionLabel;
    private JButton[] optionButtons = new JButton[4];
    private JLabel statusLabel;

    public AptitudeTestGUI() {
        setTitle("Aptitude Test");
        setSize(600, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center the window

        questions = getQuestions();
        Collections.shuffle(questions);

        setLayout(new BorderLayout());

        // Question display
        questionLabel = new JLabel("Question will appear here");
        questionLabel.setFont(new Font("Arial", Font.BOLD, 16));
        questionLabel.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));
        add(questionLabel, BorderLayout.NORTH);

        // Buttons for options
        JPanel optionsPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        for (int i = 0; i < 4; i++) {
            optionButtons[i] = new JButton();
            optionButtons[i].setFont(new Font("Arial", Font.PLAIN, 14));
            optionButtons[i].addActionListener(this);
            optionsPanel.add(optionButtons[i]);
        }
        optionsPanel.setBorder(BorderFactory.createEmptyBorder(0, 20, 20, 20));
        add(optionsPanel, BorderLayout.CENTER);

        // Status label
        statusLabel = new JLabel(" ", SwingConstants.CENTER);
        add(statusLabel, BorderLayout.SOUTH);

        showQuestion();
        setVisible(true);
    }

    private void showQuestion() {
        if (currentQuestionIndex >= questions.size()) {
            questionLabel.setText("Test Finished!");
            for (JButton btn : optionButtons) btn.setEnabled(false);
            statusLabel.setText("Your Score: " + score + "/" + questions.size());
            return;
        }

        Question q = questions.get(currentQuestionIndex);
        questionLabel.setText("Q" + (currentQuestionIndex + 1) + ": " + q.questionText);
        for (int i = 0; i < 4; i++) {
            optionButtons[i].setText((char) ('A' + i) + ") " + q.options[i]);
            optionButtons[i].setActionCommand(String.valueOf((char) ('A' + i)));
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Question current = questions.get(currentQuestionIndex);
        char selected = e.getActionCommand().charAt(0);
        if (current.isCorrect(selected)) {
            score++;
        }
        currentQuestionIndex++;
        showQuestion();
    }

    private List<Question> getQuestions() {
        List<Question> questions = new ArrayList<>();
        questions.add(new Question("What is 3 + 2 * 2?", new String[]{"7", "10", "8", "9"}, 'A'));
        questions.add(new Question("Opposite of 'optimistic'?", new String[]{"Hopeful", "Cheerful", "Pessimistic", "Joyful"}, 'C'));
        questions.add(new Question("Next in series: 2, 4, 8, 16, ?", new String[]{"18", "32", "20", "24"}, 'B'));
        questions.add(new Question("Find the odd one out: Dog, Cat, Cow, Car", new String[]{"Dog", "Cat", "Cow", "Car"}, 'D'));
        questions.add(new Question("Prime number among these?", new String[]{"4", "6", "9", "11"}, 'D'));
        return questions;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AptitudeTestGUI());
    }
}
