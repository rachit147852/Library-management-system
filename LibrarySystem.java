import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

class Book {
    int id;
    String title, author;

    Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
    }

    public String toString() {
        return "ID: " + id + " | Title: " + title + " | Author: " + author;
    }
}

public class LibrarySystem extends JFrame implements ActionListener {
    private JTextField idField, titleField, authorField, searchField;
    private JTextArea displayArea;
    private ArrayList<Book> books = new ArrayList<>();

    public LibrarySystem() {
        setTitle("Library Management System");
        setSize(500, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Input Panel
        JPanel inputPanel = new JPanel(new GridLayout(4, 2));
        inputPanel.add(new JLabel("Book ID:"));
        idField = new JTextField();
        inputPanel.add(idField);

        inputPanel.add(new JLabel("Title:"));
        titleField = new JTextField();
        inputPanel.add(titleField);

        inputPanel.add(new JLabel("Author:"));
        authorField = new JTextField();
        inputPanel.add(authorField);

        inputPanel.add(new JLabel("Search Title:"));
        searchField = new JTextField();
        inputPanel.add(searchField);

        add(inputPanel, BorderLayout.NORTH);

        // Buttons
        JPanel buttonPanel = new JPanel(new GridLayout(1, 4));
        String[] btnLabels = {"Add", "View All", "Search", "Delete"};
        for (String label : btnLabels) {
            JButton btn = new JButton(label);
            btn.addActionListener(this);
            buttonPanel.add(btn);
        }
        add(buttonPanel, BorderLayout.CENTER);

        // Display Area
        displayArea = new JTextArea();
        displayArea.setEditable(false);
        displayArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        add(new JScrollPane(displayArea), BorderLayout.SOUTH);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();

        switch (cmd) {
            case "Add":
                try {
                    int id = Integer.parseInt(idField.getText());
                    String title = titleField.getText();
                    String author = authorField.getText();
                    books.add(new Book(id, title, author));
                    displayArea.setText("Book added successfully.\n");
                } catch (NumberFormatException ex) {
                    displayArea.setText("Invalid ID format.\n");
                }
                break;

            case "View All":
                displayArea.setText("All Books:\n");
                for (Book b : books) {
                    displayArea.append(b + "\n");
                }
                break;

            case "Search":
                String query = searchField.getText().toLowerCase();
                displayArea.setText("Search Results:\n");
                for (Book b : books) {
                    if (b.title.toLowerCase().contains(query)) {
                        displayArea.append(b + "\n");
                    }
                }
                break;

            case "Delete":
                try {
                    int idToDelete = Integer.parseInt(idField.getText());
                    books.removeIf(b -> b.id == idToDelete);
                    displayArea.setText("Book deleted if ID matched.\n");
                } catch (NumberFormatException ex) {
                    displayArea.setText("Invalid ID format.\n");
                }
                break;
        }
    }

    public static void main(String[] args) {
        new LibrarySystem();
    }
}
