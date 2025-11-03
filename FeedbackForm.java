import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class FeedbackForm extends JFrame implements ActionListener {
    JTextField nameField, emailField, serviceField;
    JComboBox<Integer> ratingBox;
    JTextArea commentsArea;
    JButton submitBtn, viewBtn;

    FeedbackDAO feedbackDAO = new FeedbackDAO();

    public FeedbackForm() {
        setTitle("Feedback Collection System");
        setSize(400, 420);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(7, 2, 5, 5));

        add(new JLabel("Name:"));
        nameField = new JTextField();
        add(nameField);

        add(new JLabel("Email:"));
        emailField = new JTextField();
        add(emailField);

        add(new JLabel("Service:"));
        serviceField = new JTextField();
        add(serviceField);

        add(new JLabel("Rating (1-5):"));
        ratingBox = new JComboBox<>(new Integer[]{1, 2, 3, 4, 5});
        add(ratingBox);

        add(new JLabel("Comments:"));
        commentsArea = new JTextArea();
        add(commentsArea);

        submitBtn = new JButton("Submit Feedback");
        submitBtn.addActionListener(this);
        add(submitBtn);

        viewBtn = new JButton("View Feedbacks");
        viewBtn.addActionListener(this);
        add(viewBtn);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == submitBtn) {
            try {
                String name = nameField.getText();
                String email = emailField.getText();
                String service = serviceField.getText();
                int rating = (Integer) ratingBox.getSelectedItem();
                String comments = commentsArea.getText();

                if (name.isEmpty() || email.isEmpty() || service.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "All fields are required!");
                    return;
                }

                Feedback feedback = new Feedback(name, email, service, rating, comments);
                boolean saved = feedbackDAO.saveFeedback(feedback);

                if (saved) {
                    JOptionPane.showMessageDialog(this, "Feedback submitted successfully!");
                    nameField.setText("");
                    emailField.setText("");
                    serviceField.setText("");
                    commentsArea.setText("");
                } else {
                    JOptionPane.showMessageDialog(this, "Error saving feedback!");
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        } else if (e.getSource() == viewBtn) {
            new FeedbackList();  // open the new window
        }
    }
}
