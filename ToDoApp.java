import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ToDoApp {

    public static void main(String[] args) {

        // Create Frame
        JFrame frame = new JFrame("To-Do List App");
        frame.setSize(400, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Panel
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        // Text Field
        JTextField taskField = new JTextField();

        // Buttons
        JButton addButton = new JButton("Add Task");
        JButton deleteButton = new JButton("Delete Task");

        // List Model
        DefaultListModel<String> listModel = new DefaultListModel<>();
        JList<String> taskList = new JList<>(listModel);

        JScrollPane scrollPane = new JScrollPane(taskList);

        // Top Panel (Input + Add Button)
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BorderLayout());
        topPanel.add(taskField, BorderLayout.CENTER);
        topPanel.add(addButton, BorderLayout.EAST);

        // Bottom Panel (Delete Button)
        JPanel bottomPanel = new JPanel();
        bottomPanel.add(deleteButton);

        // Add components to main panel
        panel.add(topPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        // Add Task Action
        addButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String task = taskField.getText();
                if (!task.isEmpty()) {
                    listModel.addElement(task);
                    taskField.setText("");
                }
            }
        });

        // Delete Task Action
        deleteButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int selected = taskList.getSelectedIndex();
                if (selected != -1) {
                    listModel.remove(selected);
                }
            }
        });

        frame.add(panel);
        frame.setVisible(true);
    }
}