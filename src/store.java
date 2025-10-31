/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import java.util.Vector;
import javax.swing.table.DefaultTableModel;
import java.awt.Color;
import java.awt.Font;
import javax.swing.GroupLayout;
import javax.swing.BorderFactory;
import javax.swing.JTable;
import javax.swing.UIManager;

/**
 *
 * @author acer
 */
public class store extends javax.swing.JFrame {
        
    public static String product_name = "";
    public static String price = "";
    public static String quantity = "";
    public static String totalPrice = "";
    public static String creditDate = "";
    
    private JTable productTable;
    private DefaultTableModel tableModel;
    
    /**
     * Creates new form store
     */
    public store() {
        initComponents();
        creditBTN.setVisible(false);
        cashBTN.setVisible(false);
        changeBTN.setVisible(false);
        
        InventoryBTN.setOpaque(false);
        InventoryBTN.setContentAreaFilled(false);
        InventoryBTN.setBorderPainted(false);
        
        initSearchProductTable();
        connect();
    }
    public static Connection myConn = null;
    public static PreparedStatement myPStmt = null;
    public static ResultSet myRs = null;
    public static DefaultTableModel tmodel = new DefaultTableModel();
    
    void connect(){
        try{
            Class.forName("com.mysql.jdbc.Driver");
            myConn = DriverManager.getConnection("jdbc:mysql://localhost:3306/store_db", "root", "");
        }catch(ClassNotFoundException | SQLException e){
            JOptionPane.showMessageDialog(null, "Database Connection Error." + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    private void updateSubtotal() {
    DefaultTableModel model = (DefaultTableModel) displayTable.getModel();
    double subtotal = 0.0;

    try {
        for (int i = 0; i < model.getRowCount(); i++) {
            // Convert the price and quantity safely
            double price = Double.parseDouble(model.getValueAt(i, 1).toString()); // Use Double.parseDouble for float values
            int quantity = Integer.parseInt(model.getValueAt(i, 2).toString());
            
            subtotal += price * quantity;
        }
        // Display the subtotal
        subtotalTFD.setText(String.format("%.2f", subtotal));
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Error reading subtotal: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
}
    
    private void initSearchProductTable() {
    // Set table model with "Category Name" in column 0 and "Product Name" in column 1
    searchProductTable.setModel(new DefaultTableModel(
        new Object[][]{},
        new String[]{"Category Name", "Product Name"}
    ));

    // Add MouseListener to capture row selection
    searchProductTable.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseClicked(java.awt.event.MouseEvent evt) {
            int selectedRow = searchProductTable.getSelectedRow(); // Get the selected row index
            if (selectedRow >= 0) {
                // Get "Product Name" from column 1
                String productName = searchProductTable.getValueAt(selectedRow, 1).toString();
                productnameTFD.setText(productName); // Set the product name in the text field
            }
        }
    });

    // Additional MouseListener for displayTable (if needed)
    displayTable.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseClicked(java.awt.event.MouseEvent evt) {
            int selectedRow = displayTable.getSelectedRow();
            if (selectedRow >= 0) {
                String productName = displayTable.getValueAt(selectedRow, 0).toString();
                productnameTFD.setText(productName);
            }
        }
    });
}
    private void setupTableMouseListeners() {
    java.awt.event.MouseAdapter tableListener = new java.awt.event.MouseAdapter() {
        @Override
        public void mouseClicked(java.awt.event.MouseEvent evt) {
            JTable table = (JTable) evt.getSource();
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                String productName = table.getValueAt(selectedRow, 0).toString();
                productnameTFD.setText(productName);
            }
        }
    };
    searchProductTable.addMouseListener(tableListener);
    displayTable.addMouseListener(tableListener);
}

    

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        changeTFD = new javax.swing.JTextField();
        subtotalTFD = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        totalTFD = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        cashTFD = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        nextBTN = new javax.swing.JButton();
        resetallBTN = new javax.swing.JButton();
        creditBTN = new javax.swing.JButton();
        cashBTN = new javax.swing.JButton();
        changeBTN = new javax.swing.JButton();
        clearBTN = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        HomepageBTN = new javax.swing.JButton();
        StoreBTN = new javax.swing.JButton();
        DebtBTN = new javax.swing.JButton();
        ProductBTN = new javax.swing.JButton();
        InventoryBTN = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        deleteBTN = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        displayTable = new javax.swing.JTable();
        jLabel10 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        productnameTFD = new javax.swing.JTextField();
        quantityTFD = new javax.swing.JTextField();
        addBTN = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        searchProductTable = new javax.swing.JTable();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(null);

        jPanel1.setLayout(null);

        jPanel3.setLayout(null);

        jLabel1.setText("Change:");
        jPanel3.add(jLabel1);
        jLabel1.setBounds(40, 440, 70, 16);
        jPanel3.add(changeTFD);
        changeTFD.setBounds(130, 420, 230, 50);

        subtotalTFD.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                subtotalTFDActionPerformed(evt);
            }
        });
        jPanel3.add(subtotalTFD);
        subtotalTFD.setBounds(130, 40, 230, 50);

        jLabel3.setText("Subtotal:");
        jPanel3.add(jLabel3);
        jLabel3.setBounds(40, 60, 70, 16);
        jPanel3.add(totalTFD);
        totalTFD.setBounds(130, 170, 230, 50);

        jLabel4.setText("Total:");
        jPanel3.add(jLabel4);
        jLabel4.setBounds(40, 190, 70, 16);

        cashTFD.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cashTFDActionPerformed(evt);
            }
        });
        jPanel3.add(cashTFD);
        cashTFD.setBounds(130, 300, 230, 50);

        jLabel5.setText("Cash:");
        jPanel3.add(jLabel5);
        jLabel5.setBounds(40, 320, 70, 16);

        nextBTN.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/nxtBTN.png"))); // NOI18N
        nextBTN.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nextBTNActionPerformed(evt);
            }
        });
        jPanel3.add(nextBTN);
        nextBTN.setBounds(250, 110, 90, 30);

        resetallBTN.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/resetBTN.png"))); // NOI18N
        resetallBTN.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                resetallBTNActionPerformed(evt);
            }
        });
        jPanel3.add(resetallBTN);
        resetallBTN.setBounds(150, 110, 90, 30);

        creditBTN.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/creditBTN.png"))); // NOI18N
        creditBTN.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                creditBTNActionPerformed(evt);
            }
        });
        jPanel3.add(creditBTN);
        creditBTN.setBounds(151, 240, 90, 33);

        cashBTN.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/cashBTN.png"))); // NOI18N
        cashBTN.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cashBTNActionPerformed(evt);
            }
        });
        jPanel3.add(cashBTN);
        cashBTN.setBounds(250, 240, 90, 33);

        changeBTN.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/changeBTN.png"))); // NOI18N
        changeBTN.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                changeBTNActionPerformed(evt);
            }
        });
        jPanel3.add(changeBTN);
        changeBTN.setBounds(190, 370, 90, 33);

        clearBTN.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/proceedBTN.png"))); // NOI18N
        clearBTN.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clearBTNActionPerformed(evt);
            }
        });
        jPanel3.add(clearBTN);
        clearBTN.setBounds(260, 520, 100, 30);

        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/420x590 panel.png"))); // NOI18N
        jLabel9.setText("jLabel9");
        jPanel3.add(jLabel9);
        jLabel9.setBounds(0, 0, 420, 590);

        jPanel1.add(jPanel3);
        jPanel3.setBounds(890, 100, 420, 590);

        jPanel2.setBackground(new java.awt.Color(204, 204, 255));
        jPanel2.setToolTipText("");
        jPanel2.setLayout(null);

        HomepageBTN.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        HomepageBTN.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/homepageBTN.png"))); // NOI18N
        HomepageBTN.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createCompoundBorder(), javax.swing.BorderFactory.createCompoundBorder()));
        HomepageBTN.setBorderPainted(false);
        HomepageBTN.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        HomepageBTN.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                HomepageBTNActionPerformed(evt);
            }
        });
        jPanel2.add(HomepageBTN);
        HomepageBTN.setBounds(670, 10, 120, 40);

        StoreBTN.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        StoreBTN.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/storeBTN.png"))); // NOI18N
        StoreBTN.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createCompoundBorder(), javax.swing.BorderFactory.createCompoundBorder()));
        StoreBTN.setBorderPainted(false);
        StoreBTN.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                StoreBTNActionPerformed(evt);
            }
        });
        jPanel2.add(StoreBTN);
        StoreBTN.setBounds(820, 10, 100, 40);

        DebtBTN.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        DebtBTN.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/debtBTN.png"))); // NOI18N
        DebtBTN.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createCompoundBorder(), javax.swing.BorderFactory.createCompoundBorder()));
        DebtBTN.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DebtBTNActionPerformed(evt);
            }
        });
        jPanel2.add(DebtBTN);
        DebtBTN.setBounds(950, 10, 120, 40);

        ProductBTN.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        ProductBTN.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/productsBTN.png"))); // NOI18N
        ProductBTN.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createCompoundBorder(), javax.swing.BorderFactory.createCompoundBorder()));
        ProductBTN.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ProductBTNActionPerformed(evt);
            }
        });
        jPanel2.add(ProductBTN);
        ProductBTN.setBounds(1100, 10, 120, 40);

        InventoryBTN.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        InventoryBTN.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/I BTN.png"))); // NOI18N
        InventoryBTN.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createCompoundBorder(), javax.swing.BorderFactory.createCompoundBorder()));
        InventoryBTN.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                InventoryBTNActionPerformed(evt);
            }
        });
        jPanel2.add(InventoryBTN);
        InventoryBTN.setBounds(1240, 0, 70, 60);

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/1330x60 panel.png"))); // NOI18N
        jPanel2.add(jLabel6);
        jLabel6.setBounds(1, 0, 1330, 60);

        jPanel1.add(jPanel2);
        jPanel2.setBounds(0, 0, 1330, 60);

        jPanel5.setLayout(null);

        deleteBTN.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/delete.png"))); // NOI18N
        deleteBTN.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteBTNActionPerformed(evt);
            }
        });
        jPanel5.add(deleteBTN);
        deleteBTN.setBounds(140, 520, 120, 40);

        displayTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Product Name", "Price", "Quantity"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.Integer.class, java.lang.Integer.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane2.setViewportView(displayTable);
        if (displayTable.getColumnModel().getColumnCount() > 0) {
            displayTable.getColumnModel().getColumn(0).setResizable(false);
            displayTable.getColumnModel().getColumn(1).setResizable(false);
            displayTable.getColumnModel().getColumn(2).setResizable(false);
        }

        jPanel5.add(jScrollPane2);
        jScrollPane2.setBounds(10, 10, 370, 510);

        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/panel#1.png"))); // NOI18N
        jPanel5.add(jLabel10);
        jLabel10.setBounds(0, 0, 390, 590);

        jPanel1.add(jPanel5);
        jPanel5.setBounds(460, 100, 390, 590);

        jPanel4.setLayout(null);

        productnameTFD.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                productnameTFDActionPerformed(evt);
            }
        });
        jPanel4.add(productnameTFD);
        productnameTFD.setBounds(20, 40, 350, 60);
        jPanel4.add(quantityTFD);
        quantityTFD.setBounds(20, 450, 350, 50);

        addBTN.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/additemBTN.png"))); // NOI18N
        addBTN.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addBTNActionPerformed(evt);
            }
        });
        jPanel4.add(addBTN);
        addBTN.setBounds(140, 520, 120, 40);

        searchProductTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Category Name", "Product Name"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        searchProductTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                searchProductTableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(searchProductTable);
        if (searchProductTable.getColumnModel().getColumnCount() > 0) {
            searchProductTable.getColumnModel().getColumn(0).setResizable(false);
            searchProductTable.getColumnModel().getColumn(1).setResizable(false);
        }

        jPanel4.add(jScrollPane1);
        jScrollPane1.setBounds(20, 110, 350, 290);

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/panel#1.png"))); // NOI18N
        jPanel4.add(jLabel7);
        jLabel7.setBounds(0, 0, 390, 590);

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/panel#1.png"))); // NOI18N
        jPanel4.add(jLabel8);
        jLabel8.setBounds(0, 0, 390, 590);

        jPanel1.add(jPanel4);
        jPanel4.setBounds(30, 100, 390, 590);

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/background.png"))); // NOI18N
        jPanel1.add(jLabel2);
        jLabel2.setBounds(0, 0, 1330, 760);

        getContentPane().add(jPanel1);
        jPanel1.setBounds(0, 0, 1330, 760);

        setSize(new java.awt.Dimension(1348, 807));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void nextBTNActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nextBTNActionPerformed
        // TODO add your handling code here:
        creditBTN.setVisible(true);
    cashBTN.setVisible(true);

    String subtotalText = subtotalTFD.getText();
    if (subtotalText.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Subtotal is empty. Please add products before proceeding.");
        return;
    }

    try {
        double subtotal = Double.parseDouble(subtotalText);
        totalTFD.setText(String.format("%.2f", subtotal));

        // Deduct quantities from the database for each row in the table
        DefaultTableModel tableModel = (DefaultTableModel) displayTable.getModel();
        for (int i = 0; i < tableModel.getRowCount(); i++) {
            String productName = tableModel.getValueAt(i, 0).toString();
            int quantity = Integer.parseInt(tableModel.getValueAt(i, 2).toString()); // Corrected to column index 2

            // Fetch current stock and update it
            String sql = "SELECT quantity FROM category_detail WHERE product_name = ?";
            PreparedStatement fetchPStmt = myConn.prepareStatement(sql);
            fetchPStmt.setString(1, productName);
            ResultSet rs = fetchPStmt.executeQuery();

            if (rs.next()) {
                int currentStock = rs.getInt("quantity");
                int newStock = currentStock - quantity;

                if (newStock < 0) {
                    JOptionPane.showMessageDialog(this, "Not enough stock for " + productName + ". Available: " + currentStock);
                    continue; // Skip updating if stock is insufficient
                }

                // Update the stock in the database
                String updateSql = "UPDATE category_detail SET quantity = ? WHERE product_name = ?";
                PreparedStatement updatePStmt = myConn.prepareStatement(updateSql);
                updatePStmt.setInt(1, newStock);
                updatePStmt.setString(2, productName);
                updatePStmt.executeUpdate();
                updatePStmt.close();
            }

            rs.close();
            fetchPStmt.close();
        }

        JOptionPane.showMessageDialog(this, "Proceed with payment.");
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Error updating stock: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Error reading subtotal or quantity: " + e.getMessage(), "Format Error", JOptionPane.ERROR_MESSAGE);
    }
    }//GEN-LAST:event_nextBTNActionPerformed

    private void resetallBTNActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_resetallBTNActionPerformed
        // TODO add your handling code here:
        DefaultTableModel tableModel = (DefaultTableModel) displayTable.getModel();
    tableModel.setRowCount(0); // Clear all rows from the table

    subtotalTFD.setText("0.00");

    JOptionPane.showMessageDialog(this, "All items and subtotal have been reset.");
    }//GEN-LAST:event_resetallBTNActionPerformed

    private void creditBTNActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_creditBTNActionPerformed
        // TODO add your handling code here:
        DefaultTableModel tableModel = (DefaultTableModel) displayTable.getModel();

    if (tableModel.getRowCount() == 0 || totalTFD.getText().isEmpty()) {
        JOptionPane.showMessageDialog(this, "No purchase details found. Please add items before proceeding.");
        return;
    }

    // Clear previous data
    product_name = "";
    price = "";
    quantity = "";
    
    // Retrieve purchase details from the JTable
    for (int i = 0; i < tableModel.getRowCount(); i++) {
        product_name += tableModel.getValueAt(i, 0).toString() + "\n";
        price += tableModel.getValueAt(i, 1).toString() + "\n";
        quantity += tableModel.getValueAt(i, 2).toString() + "\n";
    }

    // Store the total price
    totalPrice = totalTFD.getText();

    // Get and store the current date
    creditDate = java.time.LocalDate.now().toString();

    // Navigate to debt panel
    debt debtPanel = new debt(); // Ensure 'debt' class extends JFrame or JPanel
    this.dispose();  // Close the current window
    debtPanel.setVisible(true);
    
    // Retrieve total price
    String totalPriceText = totalTFD.getText();
    if (totalPriceText.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Total amount is empty.");
        return;
    }

    try {
        double totalPrice = Double.parseDouble(totalPriceText);

        // Insert transaction into `invoice_detail`
        String sql = "INSERT INTO invoice_detail (payment_status, total_price, timestamp) VALUES (?, ?, ?)";
        PreparedStatement pstmt = myConn.prepareStatement(sql);
        pstmt.setString(1, "credit");
        pstmt.setDouble(2, totalPrice);
        pstmt.setTimestamp(3, new java.sql.Timestamp(System.currentTimeMillis()));

        int rowsInserted = pstmt.executeUpdate();
        if (rowsInserted > 0) {
            JOptionPane.showMessageDialog(this, "Transaction recorded as credit.");
        }

        pstmt.close();

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Error recording transaction: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Invalid total amount format.", "Error", JOptionPane.ERROR_MESSAGE);
    }
    }//GEN-LAST:event_creditBTNActionPerformed

    private void cashBTNActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cashBTNActionPerformed
        // TODO add your handling code here:
        changeBTN.setVisible(true);

    // Check for empty table or total field
    DefaultTableModel tableModel = (DefaultTableModel) displayTable.getModel();
    if (tableModel.getRowCount() == 0 || totalTFD.getText().isEmpty()) {
        JOptionPane.showMessageDialog(this, "No purchase details found. Please add items before proceeding.");
        return;
    }

    // Retrieve the total price
    String totalPriceText = totalTFD.getText();
    if (totalPriceText.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Total amount is empty.");
        return;
    }

    try {
        // Parse total price
        double totalPrice = Double.parseDouble(totalPriceText);

        // Get current timestamp
        java.sql.Timestamp currentTimestamp = new java.sql.Timestamp(System.currentTimeMillis());

        // Insert into `invoice_detail`
        String invoiceSQL = "INSERT INTO invoice_detail (payment_status, total_price, timestamp) VALUES (?, ?, ?)";
        PreparedStatement pstmtInvoice = myConn.prepareStatement(invoiceSQL);
        pstmtInvoice.setString(1, "cash");
        pstmtInvoice.setDouble(2, totalPrice);
        pstmtInvoice.setTimestamp(3, currentTimestamp);

        int invoiceRowsInserted = pstmtInvoice.executeUpdate();
        pstmtInvoice.close();

        // Insert into `sale_summary`
        String salesSQL = "INSERT INTO sale_summary (timestamp, total_gross) VALUES (?, ?)";
        PreparedStatement pstmtSales = myConn.prepareStatement(salesSQL);
        pstmtSales.setTimestamp(1, currentTimestamp);
        pstmtSales.setDouble(2, totalPrice);

        int salesRowsInserted = pstmtSales.executeUpdate();
        pstmtSales.close();

        if (invoiceRowsInserted > 0 && salesRowsInserted > 0) {
            JOptionPane.showMessageDialog(this, "Transaction recorded as cash and saved to sale summary.");
        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Error recording transaction: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Invalid total amount format.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_cashBTNActionPerformed

    private void changeBTNActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_changeBTNActionPerformed
        // TODO add your handling code here:
        // Validate that the total and cash amount are not empty
    String totalText = totalTFD.getText();
    String cashText = cashTFD.getText();

    if (totalText.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Total amount is empty. Please proceed to the next step first.");
        return;
    }

    if (cashText.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please enter the cash amount.");
        return;
    }

    try {
        // Parse the total and cash amount
        double totalAmount = Double.parseDouble(totalText);
        double cashAmount = Double.parseDouble(cashText);

        // Ensure the cash amount is sufficient
        if (cashAmount < totalAmount) {
            JOptionPane.showMessageDialog(this, "Insufficient cash amount. Please enter a valid amount.");
            return;
        }

        // Calculate the change
        double change = cashAmount - totalAmount;

        // Display the change in changeTFD
        changeTFD.setText(String.format("%.2f", change));

        // Generate and display a receipt
        String receipt = generateReceipt(totalAmount, cashAmount, change);
        JOptionPane.showMessageDialog(this, receipt, "Purchase Receipt", JOptionPane.INFORMATION_MESSAGE);

    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Invalid input. Please enter valid numbers for total and cash.");
    }
}

// Helper method to generate receipt from JTable
private String generateReceipt(double totalAmount, double cashAmount, double change) {
    StringBuilder receipt = new StringBuilder();
    receipt.append("********** Purchase Receipt **********\n");
    receipt.append(String.format("| %-15s | %-8s | %-10s |\n", "Product Name", "Quantity", "Price"));
    receipt.append("---------------------------------------------\n");

    // Retrieve data from the JTable and append to the receipt
    DefaultTableModel tableModel = (DefaultTableModel) displayTable.getModel();
    for (int i = 0; i < tableModel.getRowCount(); i++) {
        String productName = tableModel.getValueAt(i, 0).toString();
        String quantity = tableModel.getValueAt(i, 1).toString();
        String price = tableModel.getValueAt(i, 2).toString();
        receipt.append(String.format("| %-15s | %-8s | %-10s |\n", productName, quantity, price));
    }

    receipt.append("---------------------------------------------\n");
    receipt.append(String.format("Subtotal: %34.2f\n", totalAmount));
    receipt.append(String.format("Cash: %37.2f\n", cashAmount));
    receipt.append(String.format("Change: %35.2f\n", change));
    receipt.append("********************************************");
    
    return receipt.toString();
    }//GEN-LAST:event_changeBTNActionPerformed

    private void addBTNActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addBTNActionPerformed
        // TODO add your handling code here:
        String productName = productnameTFD.getText();
    String quantityText = quantityTFD.getText();

    if (productName.isEmpty() || quantityText.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please enter both product name and quantity.");
        return;
    }

    int quantity;
    try {
        quantity = Integer.parseInt(quantityText);
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Quantity must be a valid number.");
        return;
    }

    try {
        String sql = "SELECT product_name, price, quantity FROM category_detail WHERE product_name = ?";
        try (PreparedStatement fetchPStmt = myConn.prepareStatement(sql)) {
            fetchPStmt.setString(1, productName);
            ResultSet rs = fetchPStmt.executeQuery();

            if (rs.next()) {
                int stock = rs.getInt("quantity");
                if (quantity > stock) {
                    JOptionPane.showMessageDialog(this, "Insufficient stock. Available: " + stock);
                    return;
                }

                double price = rs.getDouble("price");
                ((DefaultTableModel) displayTable.getModel()).addRow(new Object[]{productName, price, quantity});
                updateSubtotal();
            } else {
                JOptionPane.showMessageDialog(this, "Product not found.");
            }
        }
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
    }
    }//GEN-LAST:event_addBTNActionPerformed

    private void deleteBTNActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteBTNActionPerformed
        // TODO add your handling code here:
        tableModel.setRowCount(0);
    subtotalTFD.setText("0.00");

    JOptionPane.showMessageDialog(this, "All items and subtotal have been reset.");
    }//GEN-LAST:event_deleteBTNActionPerformed

    private void clearBTNActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearBTNActionPerformed
        // TODO add your handling code here:
        try {
        DefaultTableModel tableModel = (DefaultTableModel) displayTable.getModel();
        String insertSQL = "INSERT INTO sales_details (category_name, product_name, price, quantity, total_price, timestamp) VALUES (?, ?, ?, ?, ?, ?)";

        // Loop through each row in the display table
        for (int i = 0; i < tableModel.getRowCount(); i++) {
            String productName = tableModel.getValueAt(i, 0).toString();
            double price = Double.parseDouble(tableModel.getValueAt(i, 1).toString());
            int quantity = Integer.parseInt(tableModel.getValueAt(i, 2).toString());
            double totalPrice = price * quantity;

            // Fetch category_name based on product_name (if necessary)
            String categoryName = "";
            String fetchCategorySQL = "SELECT category_name FROM category_detail WHERE product_name = ?";
            try (PreparedStatement fetchStmt = myConn.prepareStatement(fetchCategorySQL)) {
                fetchStmt.setString(1, productName);
                ResultSet rs = fetchStmt.executeQuery();
                if (rs.next()) {
                    categoryName = rs.getString("category_name");
                }
                rs.close();
            }

            // Insert into sales_details
            try (PreparedStatement insertStmt = myConn.prepareStatement(insertSQL)) {
                insertStmt.setString(1, categoryName);
                insertStmt.setString(2, productName);
                insertStmt.setDouble(3, price);
                insertStmt.setInt(4, quantity);
                insertStmt.setDouble(5, totalPrice);
                insertStmt.setDate(6, new java.sql.Date(System.currentTimeMillis())); // Current timestamp
                insertStmt.executeUpdate();
            }
        }

        JOptionPane.showMessageDialog(this, "Transaction details saved successfully.");

    } catch (SQLException | NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Error saving transaction details: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }

    // Clear all input fields and reset the table
    productnameTFD.setText("");
    quantityTFD.setText("");
    subtotalTFD.setText("");
    totalTFD.setText("");
    cashTFD.setText("");
    changeTFD.setText("");

    // Clear all rows from the JTable
    DefaultTableModel tableModel = (DefaultTableModel) displayTable.getModel();
    tableModel.setRowCount(0); // This clears all rows

    JOptionPane.showMessageDialog(this, "The transaction is complete and the table has been cleared.", "Transaction Complete", JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_clearBTNActionPerformed

    private void productnameTFDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_productnameTFDActionPerformed
        // TODO add your handling code here:
        String searchText = productnameTFD.getText().trim();

    if (!searchText.isEmpty()) {
        try {
            String sql = "SELECT product_name, category_name, price, quantity FROM category_detail WHERE product_name LIKE ? OR category_name LIKE ?";
            myPStmt = myConn.prepareStatement(sql);
            myPStmt.setString(1, "%" + searchText + "%");
            myPStmt.setString(2, "%" + searchText + "%");

            myRs = myPStmt.executeQuery();

            // Clear previous results
            DefaultTableModel searchModel = (DefaultTableModel) searchProductTable.getModel();
            searchModel.setRowCount(0);

            // Populate table with search results
            while (myRs.next()) {
                String categoryName = myRs.getString("category_name");
                String productName = myRs.getString("product_name");
                double price = myRs.getDouble("price");
                int quantity = myRs.getInt("quantity");

                searchModel.addRow(new Object[]{categoryName, productName, price, quantity});
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error fetching search results: " + e.getMessage());
        } finally {
            try {
                if (myRs != null) myRs.close();
                if (myPStmt != null) myPStmt.close();
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error closing resources: " + e.getMessage());
            }
        }
    }
    }//GEN-LAST:event_productnameTFDActionPerformed

    private void subtotalTFDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_subtotalTFDActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_subtotalTFDActionPerformed

    private void cashTFDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cashTFDActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cashTFDActionPerformed

    private void searchProductTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_searchProductTableMouseClicked
        // TODO add your handling code here:
        
        
    }//GEN-LAST:event_searchProductTableMouseClicked

    private void HomepageBTNActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_HomepageBTNActionPerformed
        // TODO add your handling code here:
        homepage homepage = new homepage();
        this.dispose();
        homepage.setVisible(true);
    }//GEN-LAST:event_HomepageBTNActionPerformed

    private void StoreBTNActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_StoreBTNActionPerformed
        // TODO add your handling code here:
        store store = new store();
        this.dispose();
        store.setVisible(true);
    }//GEN-LAST:event_StoreBTNActionPerformed

    private void DebtBTNActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DebtBTNActionPerformed
        // TODO add your handling code here:
        debt debt = new debt();
        this.dispose();
        debt.setVisible(true);
    }//GEN-LAST:event_DebtBTNActionPerformed

    private void ProductBTNActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ProductBTNActionPerformed
        // TODO add your handling code here:
        productlist productlist = new productlist();
        this.dispose();
        productlist.setVisible(true);
    }//GEN-LAST:event_ProductBTNActionPerformed

    private void InventoryBTNActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_InventoryBTNActionPerformed
        // TODO add your handling code here:
        inventory_1 inventory_1 = new inventory_1();
        this.dispose();
        inventory_1.setVisible(true);
    }//GEN-LAST:event_InventoryBTNActionPerformed
    
    
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(store.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(store.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(store.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(store.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new store().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton DebtBTN;
    private javax.swing.JButton HomepageBTN;
    private javax.swing.JButton InventoryBTN;
    private javax.swing.JButton ProductBTN;
    private javax.swing.JButton StoreBTN;
    private javax.swing.JButton addBTN;
    private javax.swing.JButton cashBTN;
    private javax.swing.JTextField cashTFD;
    private javax.swing.JButton changeBTN;
    private javax.swing.JTextField changeTFD;
    private javax.swing.JButton clearBTN;
    private javax.swing.JButton creditBTN;
    private javax.swing.JButton deleteBTN;
    private javax.swing.JTable displayTable;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JButton nextBTN;
    private javax.swing.JTextField productnameTFD;
    private javax.swing.JTextField quantityTFD;
    private javax.swing.JButton resetallBTN;
    private javax.swing.JTable searchProductTable;
    private javax.swing.JTextField subtotalTFD;
    private javax.swing.JTextField totalTFD;
    // End of variables declaration//GEN-END:variables
}
