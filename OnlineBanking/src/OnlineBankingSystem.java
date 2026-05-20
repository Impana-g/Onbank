import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class OnlineBankingSystem {

    private JFrame splashFrame, loginFrame, dashboardFrame;
    private JTextField accountNoField;
    private JPasswordField passwordField;
    private Connection conn;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                OnlineBankingSystem system = new OnlineBankingSystem();
                system.splashFrame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public OnlineBankingSystem() throws SQLException {
        initializeSplash();
        initializeLogin();
        connectDatabase();
    }

    @SuppressWarnings("serial")
    private void initializeSplash() {
        // Load the image
        ImageIcon backgroundIcon = new ImageIcon("C:\\Users\\anush\\Downloads\\PROJECT IMAGES\\Login Image.jpeg");
        Image backgroundImage = backgroundIcon.getImage();
        int imageWidth = backgroundIcon.getIconWidth();
        int imageHeight = backgroundIcon.getIconHeight();

        // Set the frame size to match the image dimensions
        splashFrame = new JFrame("Welcome to REVA Bank");
        splashFrame.setBounds(100, 100, imageWidth, imageHeight);
        splashFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        splashFrame.setLayout(null);

        // Create and add background label
        JLabel background = new JLabel(new ImageIcon(backgroundImage));
        background.setBounds(0, 0, imageWidth, imageHeight);
        splashFrame.add(background);

        // Create the login button
        JButton loginButton = new JButton("Login") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30); // Rounded corners
                super.paintComponent(g2);
                g2.dispose();
            }

            @Override
            public void setContentAreaFilled(boolean b) {}
        };

        // Position login button at the center of the frame
        int buttonWidth = 200;
        int buttonHeight = 50;
        loginButton.setBounds((imageWidth - buttonWidth) / 2, (imageHeight - buttonHeight) / 2 + 200, buttonWidth, buttonHeight);
        loginButton.setBackground(new Color(255, 105, 180));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFont(new Font("Arial", Font.BOLD, 18));
        loginButton.setFocusPainted(false);
        loginButton.setBorder(BorderFactory.createEmptyBorder());

        // Hover effect
        loginButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                loginButton.setBackground(new Color(255, 20, 147));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                loginButton.setBackground(new Color(255, 105, 180));
            }
        });

        // Navigate to login screen
        loginButton.addActionListener(e -> {
            splashFrame.setVisible(false);
            loginFrame.setVisible(true);
        });

        // Add login button to background
        background.add(loginButton);

        // Make the frame visible
        splashFrame.setVisible(true);
    }

    private void initializeLogin() {
        loginFrame = new JFrame("Online Banking System - Login");
        loginFrame.setBounds(100, 100, 800, 600);
        loginFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        loginFrame.setLayout(null);

        JLabel background = new JLabel(new ImageIcon("C:\\Users\\anush\\Downloads\\PROJECT IMAGES\\credentials.jpeg")); // Replace with your image path
        background.setBounds(0, 0, 800, 600);
        loginFrame.add(background);

        JButton accountNoButton = createStyledButton1("Account No", 200, 200, 150, 40);
        JButton passwordButton = createStyledButton1("Password", 200, 250, 150, 40);
        background.add(accountNoButton);
        background.add(passwordButton);

        accountNoField = new JTextField();
        accountNoField.setBounds(400, 200, 200, 40);
        accountNoField.setFont(new Font("Arial", Font.PLAIN, 16));
        accountNoField.setBackground(Color.WHITE);
        background.add(accountNoField);

        passwordField = new JPasswordField();
        passwordField.setBounds(400, 250, 200, 40);
        passwordField.setFont(new Font("Arial", Font.PLAIN, 16));
        passwordField.setBackground(Color.WHITE);
        background.add(passwordField);

        JButton loginButton = createStyledButton1("Login", 300, 350, 200, 50);
        loginButton.addActionListener(e -> login());
        background.add(loginButton);
    }

    private JButton createStyledButton1(String text, int x, int y, int width, int height) {
		JButton button = new JButton(text) {
            /**
			 * 
			 */
			private static final long serialVersionUID = -7842345905562870962L;

			@Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
                super.paintComponent(g2);
                g2.dispose();
            }

            @Override
            public void setContentAreaFilled(boolean b) {
                // Do nothing here to allow custom painting
            }
        };
        button.setBounds(x, y, width, height);
        button.setBackground(new Color(139, 0, 0)); // Dark red color
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 18));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder());

        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(new Color(178, 34, 34));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(new Color(139, 0, 0));
            }
        });

        return button;
    }

    private void connectDatabase() {
        final String URL = "jdbc:mysql://localhost:3306/bank?useSSL=false&allowPublicKeyRetrieval=true";
        final String USER = "root";
        final String PASSWORD = "Anuraga@123";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Database connected successfully!");
        } catch (ClassNotFoundException | SQLException e) {
            JOptionPane.showMessageDialog(loginFrame, "Database connection error: " + e.getMessage());
        }
    }

    private void login() {
        String accountNo = accountNoField.getText();
        String password = new String(passwordField.getPassword());

        try {
            String query = "SELECT * FROM users WHERE account_no = ? AND password = ?";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, accountNo);
            stmt.setString(2, password);

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                String username = rs.getString("username");
                double balance = rs.getDouble("balance");
                int userId = rs.getInt("id");

                JOptionPane.showMessageDialog(loginFrame, "Login successful! Welcome, " + username);
                openDashboard(userId, username, balance, accountNo);
            } else {
                JOptionPane.showMessageDialog(loginFrame, "Invalid account number or password!");
            }

            rs.close();
            stmt.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(loginFrame, "Error during login: " + e.getMessage());
        }
    }


    private void openDashboard(int userId, String username, double balance, String accountNumber) {
        dashboardFrame = new JFrame("Dashboard - " + username);
        dashboardFrame.setBounds(100, 100, 800, 600);
        dashboardFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        dashboardFrame.setLayout(null);

        // Add the logo image
        JLabel logoLabel = new JLabel(new ImageIcon("C:\\Users\\anush\\Downloads\\PROJECT IMAGES\\LOGO.png")); // Replace with your actual path
        logoLabel.setBounds(0, 0, 800, 600); // Adjust size and position
        dashboardFrame.add(logoLabel);

        // Add a balance display field
        JTextField balanceField = new JTextField("Balance: ₹" + balance);
        balanceField.setBounds(200, 50, 400, 50);
        balanceField.setEditable(false);
        balanceField.setFont(new Font("Arial", Font.BOLD, 16));
        balanceField.setHorizontalAlignment(JTextField.CENTER);
        balanceField.setBackground(new Color(245, 245, 245)); // Light gray background
        balanceField.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        dashboardFrame.getContentPane().add(balanceField);

        // Create buttons with rounded corners and golden-bluish color
        JButton btnDeposit = createStyledButton1("Deposit", 220, 150, 150, 50);
        JButton btnWithdraw = createStyledButton1("Withdraw", 420, 150, 150, 50);
        JButton btnMiniStatement = createStyledButton1("Mini Statement", 300, 250, 200, 50);

        dashboardFrame.getContentPane().add(btnDeposit);
        dashboardFrame.getContentPane().add(btnWithdraw);
        dashboardFrame.getContentPane().add(btnMiniStatement);

        // Button Actions
        btnDeposit.addActionListener(e -> {
            String amount = JOptionPane.showInputDialog(dashboardFrame, "Enter deposit amount:");
            if (amount != null) {
                updateBalance(userId, Double.parseDouble(amount), "deposit", balanceField, accountNumber, username);
            }
        });

        btnWithdraw.addActionListener(e -> {
            String amount = JOptionPane.showInputDialog(dashboardFrame, "Enter withdrawal amount:");
            if (amount != null) {
                updateBalance(userId, Double.parseDouble(amount), "withdraw", balanceField, accountNumber, username);
            }
        });

        btnMiniStatement.addActionListener(e -> {
            viewMiniStatement(userId, accountNumber, username, accountNumber);
        });

        dashboardFrame.setVisible(true);
    }

    @SuppressWarnings("serial")
    private void viewMiniStatement(int userId, String accountNumber, String username, String accountNo) {
        JFrame miniStatementFrame1 = new JFrame("MiniStatement");
        miniStatementFrame1.setBounds(100, 100, 700, 500);
        miniStatementFrame1.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        miniStatementFrame1.getContentPane().setLayout(null);

        // Add Background Image
        JLabel background = new JLabel(new ImageIcon("C:\\Users\\anush\\Downloads\\PROJECT IMAGES\\MINISTATEMENT.jpeg")); // Using the uploaded image
        background.setBounds(0, 0, 700, 500); // Match the frame size
        miniStatementFrame1.setContentPane(background);
        background.setLayout(null); // Allows adding components over the background

        // Bank Name and Welcome Message
        JLabel lblBankName = new JLabel("REVA BANK");
        lblBankName.setFont(new Font("Comic Sans MS", Font.BOLD, 26));
        lblBankName.setBounds(20, 10, 200, 25);
        background.add(lblBankName);

        JLabel lblWelcome = new JLabel("Welcome, " + username);
        lblWelcome.setFont(new Font("Arial", Font.PLAIN, 14));
        lblWelcome.setBounds(20, 50, 200, 25);
        background.add(lblWelcome);

        JLabel lblAccount = new JLabel("Account No: " + accountNumber);
        lblAccount.setFont(new Font("Arial", Font.PLAIN, 14));
        lblAccount.setBounds(20, 80, 300, 25);
        background.add(lblAccount);

        JLabel lblDate = new JLabel("Date: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss")));
        lblDate.setFont(new Font("Arial", Font.PLAIN, 14));
        lblDate.setBounds(20, 110, 300, 25);
        background.add(lblDate);

        // Table for Transactions
        JTable table = new JTable();
        DefaultTableModel model = new DefaultTableModel();
        model.setColumnIdentifiers(new String[]{"Transaction ID", "Particulars", "Deposit", "Withdraw", "Balance", "Date & Time"});
        table.setModel(model);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(20, 150, 650, 300);
        background.add(scrollPane);

        // Fetch transactions from the database
        String query = "SELECT transaction_id, particulars, deposit, withdraw, balance, transaction_date " +
                       "FROM transactions WHERE user_id = ? ORDER BY transaction_date DESC";

        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                double balance = rs.getDouble("balance");
                model.addRow(new Object[]{
                    rs.getInt("transaction_id"),
                    rs.getString("particulars"),
                    rs.getDouble("deposit"),
                    rs.getDouble("withdraw"),
                    balance,
                    rs.getTimestamp("transaction_date")
                });
            }
            rs.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(miniStatementFrame1, "Error fetching transactions: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }

        // Set the custom renderer for the "Remaining Balance" column to make it bold
        table.getColumnModel().getColumn(4).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                label.setFont(label.getFont().deriveFont(Font.BOLD));  // Set bold font for the remaining balance column
                return label;
            }
        });

        table.getTableHeader().setFont(new Font("Aerial", Font.BOLD, 14));

        miniStatementFrame1.setVisible(true);
    }

    private void updateBalance(int userId, double amount, String type, JTextField balanceField, String accountNumber, String username) {
        try {
            double currentBalance = 0.0;

            String selectQuery = "SELECT balance FROM users WHERE id = ?";
            PreparedStatement selectStmt = conn.prepareStatement(selectQuery);
            selectStmt.setInt(1, userId);
            ResultSet rs = selectStmt.executeQuery();
            if (rs.next()) {
                currentBalance = rs.getDouble("balance");
            }
            rs.close();
            selectStmt.close();

            if (type.equals("withdraw") && currentBalance < amount) {
                JOptionPane.showMessageDialog(loginFrame, "Insufficient funds for withdrawal.");
                return;
            }

            double newBalance = type.equals("deposit") ? currentBalance + amount : currentBalance - amount;

            String updateQuery = "UPDATE users SET balance = ? WHERE id = ?";
            PreparedStatement updateStmt = conn.prepareStatement(updateQuery);
            updateStmt.setDouble(1, newBalance);
            updateStmt.setInt(2, userId);
            updateStmt.executeUpdate();
            balanceField.setText("Balance: ₹" + newBalance);
            updateStmt.close();

            String particulars = type.equals("deposit") ? "Deposited" : "Withdrew";
            String insertQuery = "INSERT INTO transactions (user_id, account_no, particulars, deposit, withdraw, balance, transaction_date) " +
                                 "VALUES (?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement insertStmt = conn.prepareStatement(insertQuery);
            insertStmt.setInt(1, userId);
            insertStmt.setString(2, accountNumber);
            insertStmt.setString(3, particulars);
            insertStmt.setDouble(4, type.equals("deposit") ? amount : 0.0);
            insertStmt.setDouble(5, type.equals("withdraw") ? amount : 0.0);
            insertStmt.setDouble(6, newBalance);
            insertStmt.setTimestamp(7, java.sql.Timestamp.valueOf(LocalDateTime.now()));
            insertStmt.executeUpdate();
            insertStmt.close();

            if (type.equals("deposit")) {
                JOptionPane.showMessageDialog(loginFrame, "Deposit Successful!");
            } else if (type.equals("withdraw")) {
                JOptionPane.showMessageDialog(loginFrame, "Withdrawal Successful!");
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(loginFrame, "Error updating balance: " + e.getMessage());
            e.printStackTrace();
        }
    }
}