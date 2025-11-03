import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class FeedbackList extends JFrame {
    FeedbackDAO dao = new FeedbackDAO();

    public FeedbackList() {
        setTitle("All Feedbacks");
        setSize(700, 400);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        String[] columns = {"Name", "Email", "Service", "Rating", "Comments"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);

        List<Feedback> feedbacks = dao.getAllFeedbacks();
        for (Feedback f : feedbacks) {
            Object[] row = {f.getName(), f.getEmail(), f.getService(), f.getRating(), f.getComments()};
            model.addRow(row);
        }

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        setVisible(true);
    }
}
