package com.stockapp.ui;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;
import java.time.LocalDate;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import com.stockapp.model.Product;
import com.stockapp.service.StockService;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;

public class StockAppUI extends JFrame {

    private Integer selectedProductId = null;

    Vector<String> line = new Vector<>(List.of(
        "id","name","Brand","Category","price",
        "quantity","Unit","Barcode","Supplier",
        "Production_Date","expiration_Date"
    ));

    StockService service = new StockService();
  DefaultTableModel model = new DefaultTableModel(line, 0) {
    @Override
    public boolean isCellEditable(int row, int column) {
        return false;
    }
};
  public void fillTable(List<Product> list){
            model.setRowCount(0);

            for(Product p : list){ 
                Object[] o={String.valueOf(p.getId()),p.getName(),p.getBrand(),p.getCategory(),String.valueOf(p.getPrice()),String.valueOf(p.getQuantity()),
                    p.getUnit(),p.getBarcode(),p.getSupplier(),String.valueOf(p.getProductionDate()),String.valueOf(p.getExpirationDate())};
                model.addRow(o);
                }
        }

    public void refreshProductsTable() {
        model.setRowCount(0);
        for (Product p : service.listProducts()) {
            Object[] object = {
                String.valueOf(p.getId()),
                p.getName(),
                p.getBrand(),
                p.getCategory(),
                String.valueOf(p.getPrice()),
                String.valueOf(p.getQuantity()),
                p.getUnit(),
                p.getBarcode(),
                p.getSupplier(),
                String.valueOf(p.getProductionDate()),
                String.valueOf(p.getExpirationDate())
            };
            model.addRow(object);
        }
    }

    public Integer getSelectedProductId() {
        return selectedProductId;
    }

    public void setSelectedProductId(Integer selectedProductId) {
        this.selectedProductId = selectedProductId;
    }

    public StockAppUI() {
        setTitle("Stock APP");
        setSize(1500, 1000);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel prods = new JPanel();
        JPanel stock = new JPanel();
        JPanel reports = new JPanel();

        JTabbedPane tabs = new JTabbedPane();
        tabs.add("Products", prods);
        tabs.add("Stock", stock);
        tabs.add("Reports", reports);
        add(tabs);

        JTable table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);

        prods.setLayout(new BorderLayout());
        prods.add(scroll, BorderLayout.CENTER);

        JPanel topContainer = new JPanel(new GridLayout(3, 1));
        JPanel buttonsPanel = new JPanel();
        JPanel fieldsPanel = new JPanel();
        JPanel searchPanel = new JPanel();

        topContainer.add(buttonsPanel);
        topContainer.add(fieldsPanel);
        topContainer.add(searchPanel);
        prods.add(topContainer, BorderLayout.NORTH);

        JButton addproduct = new JButton("Add Product");
        JButton loadSelected = new JButton("Load Selected");
        JButton updateButton = new JButton("Update");
        JButton deleteButton = new JButton("Delete");
        JButton searchButton = new JButton("Search");
        JButton clearButton = new JButton("Clear");

        buttonsPanel.add(addproduct);
        buttonsPanel.add(loadSelected);
        buttonsPanel.add(updateButton);
        buttonsPanel.add(deleteButton);

        searchPanel.add(searchButton);
        searchPanel.add(clearButton);

        JTextField idField = new JTextField(5);
        JTextField nameField = new JTextField(8);
        JTextField brandField = new JTextField(8);
        JTextField categoryField = new JTextField(8);
        JTextField priceField = new JTextField(6);
        JTextField quantityField = new JTextField(5);
        JTextField unitField = new JTextField(6);
        JTextField barcodeField = new JTextField(10);
        JTextField supplierField = new JTextField(8);
        JTextField productionDateField = new JTextField(8);
        JTextField expirationDateField = new JTextField(8);

        fieldsPanel.add(new JLabel("ID"));
        fieldsPanel.add(idField);

        fieldsPanel.add(new JLabel("Name"));
        fieldsPanel.add(nameField);

        fieldsPanel.add(new JLabel("Brand"));
        fieldsPanel.add(brandField);

        fieldsPanel.add(new JLabel("Category"));
        fieldsPanel.add(categoryField);

        fieldsPanel.add(new JLabel("Price"));
        fieldsPanel.add(priceField);

        fieldsPanel.add(new JLabel("Qty"));
        fieldsPanel.add(quantityField);

        fieldsPanel.add(new JLabel("Unit"));
        fieldsPanel.add(unitField);

        fieldsPanel.add(new JLabel("Barcode"));
        fieldsPanel.add(barcodeField);

        fieldsPanel.add(new JLabel("Supplier"));
        fieldsPanel.add(supplierField);

        fieldsPanel.add(new JLabel("Prod Date"));
        fieldsPanel.add(productionDateField);

        fieldsPanel.add(new JLabel("Exp Date"));
        fieldsPanel.add(expirationDateField);

        addproduct.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText().trim());
                String name = nameField.getText().trim();
                String brand = brandField.getText().trim();
                String category = categoryField.getText().trim();
                double price = Double.parseDouble(priceField.getText().trim());
                int quantity = Integer.parseInt(quantityField.getText().trim());
                String unit = unitField.getText().trim();
                String barcode = barcodeField.getText().trim();
                String supplier = supplierField.getText().trim();
                LocalDate productionDate = LocalDate.parse(productionDateField.getText().trim());
                LocalDate expirationDate = LocalDate.parse(expirationDateField.getText().trim());

                Product p = new Product(
                    id, name, brand, category, price, quantity,
                    unit, barcode, supplier, productionDate, expirationDate
                );

                boolean added = service.addProduct(p);
                if (added) {
                    refreshProductsTable();
                } else {
                    JOptionPane.showMessageDialog(
                        this,
                        "Product not added (duplicate id or invalid values).",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                    );
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(
                    this,
                    "Invalid input! Date format: yyyy-MM-dd",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
                );
            }

            idField.setText("");
            nameField.setText("");
            brandField.setText("");
            categoryField.setText("");
            priceField.setText("");
            quantityField.setText("");
            unitField.setText("");
            barcodeField.setText("");
            supplierField.setText("");
            productionDateField.setText("");
            expirationDateField.setText("");

            selectedProductId = null;
            idField.setEditable(true);
        });

        deleteButton.addActionListener(e -> {
            int rowIndex = table.getSelectedRow();

            if (rowIndex == -1) {
                JOptionPane.showMessageDialog(
                    this,
                    "Please select a product to delete.",
                    "No Selection",
                    JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            Object objId = model.getValueAt(rowIndex, 0);
            int id = Integer.parseInt(objId.toString());

            boolean deleted = service.deleteProduct(id);

            if (deleted) {
                refreshProductsTable();
                JOptionPane.showMessageDialog(
                    this,
                    "Successfully deleted.",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
                );
            } else {
                JOptionPane.showMessageDialog(
                    this,
                    "Delete failed.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
                );
            }

            selectedProductId = null;
            idField.setEditable(true);
        });

        loadSelected.addActionListener(e -> {
            int rowIndex = table.getSelectedRow();
            if (rowIndex == -1) {
                JOptionPane.showMessageDialog(
                    this,
                    "Please select a product",
                    "No Selection",
                    JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            Object value = model.getValueAt(rowIndex, 0);
            idField.setText(value.toString());
            selectedProductId = Integer.parseInt(idField.getText().trim());

            value = model.getValueAt(rowIndex, 1);
            nameField.setText(value.toString());

            value = model.getValueAt(rowIndex, 2);
            brandField.setText(value.toString());

            value = model.getValueAt(rowIndex, 3);
            categoryField.setText(value.toString());

            value = model.getValueAt(rowIndex, 4);
            priceField.setText(value.toString());

            value = model.getValueAt(rowIndex, 5);
            quantityField.setText(value.toString());

            value = model.getValueAt(rowIndex, 6);
            unitField.setText(value.toString());

            value = model.getValueAt(rowIndex, 7);
            barcodeField.setText(value.toString());

            value = model.getValueAt(rowIndex, 8);
            supplierField.setText(value.toString());

            value = model.getValueAt(rowIndex, 9);
            productionDateField.setText(value.toString());

            value = model.getValueAt(rowIndex, 10);
            expirationDateField.setText(value.toString());

            idField.setEditable(false);
        });

        updateButton.addActionListener(e -> {
            if (selectedProductId == null) {
                JOptionPane.showMessageDialog(
                    this,
                    "Please click Load Selected first.",
                    "No Selection",
                    JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            try {
                String name = nameField.getText().trim();
                String brand = brandField.getText().trim();
                String category = categoryField.getText().trim();
                double price = Double.parseDouble(priceField.getText().trim());
                int quantity = Integer.parseInt(quantityField.getText().trim());
                String unit = unitField.getText().trim();
                String barcode = barcodeField.getText().trim();
                String supplier = supplierField.getText().trim();
                LocalDate productionDate = LocalDate.parse(productionDateField.getText().trim());
                LocalDate expirationDate = LocalDate.parse(expirationDateField.getText().trim());

                Product product = new Product(
                    selectedProductId, name, brand, category, price, quantity,
                    unit, barcode, supplier, productionDate, expirationDate
                );

                boolean updated = service.updateProduct(product);

                if (updated) {
                    refreshProductsTable();
                    JOptionPane.showMessageDialog(
                        this,
                        "Updated!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                    );
                    selectedProductId = null;
                    idField.setEditable(true);
                } else {
                    JOptionPane.showMessageDialog(
                        this,
                        "Update failed (id not found or invalid values).",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                    );
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(
                    this,
                    "Invalid input! Date format: yyyy-MM-dd",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        });
        JTextField searchField=new JTextField(10);
        searchPanel.add(searchField);
      
        searchButton.addActionListener(e->{
        try{ 
            ArrayList<Product> list = service.searchProduct(searchField.getText().trim());
            fillTable(list);
        }
        catch(Exception ex){
            JOptionPane.showMessageDialog(
                    this,
                    "Invalid input!",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
                );
        }
         
        });
        clearButton.addActionListener(e ->{
           searchField.setText("");
            refreshProductsTable();
        });
        
        JButton Sell=new JButton("Sell");
        JButton Increase=new JButton("Increase");
        JButton Decrease=new JButton("Decrease");
        JButton Adjust=new JButton("Adjust");
        JTextField idBox= new JTextField(10);
        JLabel idLabelS=new JLabel("Product ID");
        stock.setLayout(new GridLayout(2,1));
        JPanel inputPanel=new JPanel();
        inputPanel.add(idLabelS);
        JPanel buttonsPanelStock =new JPanel();
        stock.add(inputPanel);
        stock.add(buttonsPanelStock);
    inputPanel.setBackground(java.awt.Color.CYAN); 
    buttonsPanelStock.setBackground(java.awt.Color.ORANGE);
    buttonsPanelStock.add(Sell);
    buttonsPanelStock.add(Increase);
    buttonsPanelStock.add(Decrease);
    buttonsPanelStock.add(Adjust);
    inputPanel.add(idBox);
    
    JLabel qtyLabels=new JLabel("Quantity");
    JTextField qtyBox= new JTextField(10);
    inputPanel.add(qtyLabels);
    inputPanel.add(qtyBox);
     JLabel statusLabel=new JLabel();
    stock.add(statusLabel); 
  Sell.addActionListener(e -> {
    try {
        String idText = idBox.getText().trim();
        String qtyText = qtyBox.getText().trim();
        int id = Integer.parseInt(idText);
        int qty = Integer.parseInt(qtyText);

        Product p = service.findProduct(id);
        if (p == null) {
            JOptionPane.showMessageDialog(
                this,
                "Product not found",
                "Fail",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        int oldQty = p.getQuantity();

        boolean ok = service.sell(id, qty);

        if (ok) {
            int newQty = p.getQuantity();
            statusLabel.setText("Sold: " + p.getName() + " | " + oldQty + " -> " + newQty);

            refreshProductsTable();
            qtyBox.setText("");
            JOptionPane.showMessageDialog(
                this,
                "Sold successfully.",
                "Success",
                JOptionPane.INFORMATION_MESSAGE
            );
        } else {
            JOptionPane.showMessageDialog(
                this,
                "Sell failed (check product id, quantity, stock, or expiration).",
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(
            this,
            "Enter valid input. ID and Qty must be numbers.",
            "Error",
            JOptionPane.ERROR_MESSAGE
        );
    }
});

Increase.addActionListener(e -> {
    try {
        String idText = idBox.getText().trim();
        String qtyText = qtyBox.getText().trim();

        int id = Integer.parseInt(idText);
        int qty = Integer.parseInt(qtyText);
  Product p = service.findProduct(id);
        if (p == null) {
            JOptionPane.showMessageDialog(
                this,
                "Product not found",
                "Fail",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        int oldQty = p.getQuantity();
        boolean ok = service.increaseStock(id, qty);
        if (ok) {
            int newQty = p.getQuantity();
            statusLabel.setText("Increased: " + p.getName() + " | " + oldQty + " -> " + newQty);
            refreshProductsTable();
            qtyBox.setText("");
            JOptionPane.showMessageDialog(
                this,
                "Increased successfully.",
                "Success",
                JOptionPane.INFORMATION_MESSAGE
            );
        } else {
            JOptionPane.showMessageDialog(
                this,
                "Increase    failed (check product id, quantity, stock, or expiration).",
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(
            this,
            "Enter valid input. ID and Qty must be numbers.",
            "Error",
            JOptionPane.ERROR_MESSAGE
            
        );
    }
}); 
Decrease.addActionListener(e -> {
    try {
        String idText = idBox.getText().trim();
        String qtyText = qtyBox.getText().trim();

        int id = Integer.parseInt(idText);
        int qty = Integer.parseInt(qtyText);
  Product p = service.findProduct(id);
        if (p == null) {
            JOptionPane.showMessageDialog(
                this,
                "Product not found",
                "Fail",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        int oldQty = p.getQuantity();
        boolean ok = service.decreaseStock(id, qty);

        if (ok) {
            int newQty = p.getQuantity();
            statusLabel.setText("Decreased: " + p.getName() + " | " + oldQty + " -> " + newQty);
            refreshProductsTable();
            qtyBox.setText("");
            JOptionPane.showMessageDialog(
                this,
                "Decreased successfully.",
                "Success",
                JOptionPane.INFORMATION_MESSAGE
            );
        } else {
            JOptionPane.showMessageDialog(
                this,
                "Decrease failed (check product id, quantity, stock).",
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(
            this,
            "Enter valid input. ID and Qty must be numbers.",
            "Error",
            JOptionPane.ERROR_MESSAGE
        );
    }
    });
Adjust.addActionListener(e -> {
    try {
        String idText = idBox.getText().trim();
        String qtyText = qtyBox.getText().trim();

        int id = Integer.parseInt(idText);
        int qty = Integer.parseInt(qtyText);
  Product p = service.findProduct(id);
        if (p == null) {
            JOptionPane.showMessageDialog(
                this,
                "Product not found",
                "Fail",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }
        int oldQty = p.getQuantity();
        boolean ok = service.adjustStock(id, qty);
        if (ok) {
            int newQty = p.getQuantity();
            statusLabel.setText("Adjusted: " + p.getName() + " | " + oldQty + " -> " + newQty);
            refreshProductsTable();
            qtyBox.setText("");
            JOptionPane.showMessageDialog(
                this,
                "Adjusted successfully.",
                "Success",
                JOptionPane.INFORMATION_MESSAGE
            );
        } else {
            JOptionPane.showMessageDialog(
                this,
                "Adjust failed (check product id, quantity, stock, or expiration).",
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(
            this,
            "Enter valid input. ID and Qty must be numbers.",
            "Error",
            JOptionPane.ERROR_MESSAGE
        );
    }
    });
reports.setLayout(new BorderLayout());

JPanel reportsTopPanel = new JPanel();
reportsTopPanel.setLayout(new GridLayout(2, 1)); 

JPanel row1 = new JPanel(new FlowLayout(FlowLayout.LEFT));
row1.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); 

JButton totalValue = new JButton("Total");
JLabel total = new JLabel("Total Value ->");

row1.add(totalValue);
row1.add(total);


JPanel row2 = new JPanel(new FlowLayout(FlowLayout.LEFT));
row2.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));

JLabel thresHold = new JLabel("Eşik Değeri:");
JTextField thresHoldBox = new JTextField("5", 5); 
JButton lowStock = new JButton("Low Stock");

row2.add(thresHold);
row2.add(thresHoldBox);
row2.add(lowStock);

reportsTopPanel.add(row1);
reportsTopPanel.add(row2);

DefaultTableModel reportModel = new DefaultTableModel(line, 0);
JTable reportTable = new JTable(reportModel);
JScrollPane reportScroll = new JScrollPane(reportTable);
reports.add(reportsTopPanel, BorderLayout.NORTH);
reports.add(reportScroll, BorderLayout.CENTER);

totalValue.addActionListener(e -> {
    Double totalVal = service.calculateTotalInventoryValue();
    total.setText("Total Value -> " + String.valueOf(totalVal) + " TL");
});

lowStock.addActionListener(e -> {
    try {
        String s = thresHoldBox.getText().trim();
        if (s.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Threshold required", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int i = Integer.parseInt(s);
        List<Product> list = service.getLowStockProducts(i);

        reportModel.setRowCount(0); 

        for (Product p : list) {
            Object[] row = {
                p.getId(), p.getName(), p.getBrand(), p.getCategory(),
                p.getPrice(), p.getQuantity(), p.getUnit(), p.getBarcode(),
                p.getSupplier(), p.getProductionDate(), p.getExpirationDate()
            };
            reportModel.addRow(row);
        }
        
        if (list.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Kritik seviyede ürün bulunamadı.");
        }

    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(this, "Threshold must be a number", "Error", JOptionPane.ERROR_MESSAGE);
    }
});
JButton btnExpired=new JButton("Remove Expired");
row2.add(btnExpired);
btnExpired.addActionListener(e -> {
   try{
    Boolean expire= service.removeExpiredProducts();
    if(expire){
         JOptionPane.showMessageDialog(
                this,
                "Expired",
                "Succes",
                JOptionPane.INFORMATION_MESSAGE
            );
            refreshProductsTable();
               reportModel.setRowCount(0); 
              for (Product p : service.listProducts()) {
        Object[] row = { 
            p.getId(), p.getName(), p.getBrand(), p.getCategory(), 
            p.getPrice(), p.getQuantity(), p.getUnit(), p.getBarcode(), 
            p.getSupplier(), p.getProductionDate(), p.getExpirationDate() 
        };
        reportModel.addRow(row);
    }
            
    }
}
catch(Exception ex){
     JOptionPane.showMessageDialog(
                this,
                "Error",
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
}
});
refreshProductsTable();
setVisible(true);
    }}