import javax.swing.*;
import java.awt.*;

public class InvoiceFrame extends JFrame {
    // title + address
    private JTextField txtTitle = new JTextField(20);
    private JTextField txtName = new JTextField(18);
    private JTextField txtStreet = new JTextField(18);
    private JTextField txtCity = new JTextField(10);
    private JTextField txtState = new JTextField(4);
    private JTextField txtZip = new JTextField(6);

    // line item
    private JTextField txtProd = new JTextField(12);
    private JTextField txtPrice = new JTextField(6);
    private JTextField txtQty = new JTextField(4);

    private JButton btnAdd = new JButton("Add");
    private JButton btnPreview = new JButton("Preview");
    private JButton btnNew = new JButton("New");
    private JButton btnQuit = new JButton("Quit");

    private JTextArea area = new JTextArea(18, 46);

    private Invoice invoice; // current

    public InvoiceFrame() {
        setTitle("Invoice");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(5,5));

        // top panel: title + address (simple vertical)
        JPanel top = new JPanel();
        top.setLayout(new GridLayout(0,1,4,4));
        top.add(labelRow("Invoice Title:", txtTitle));
        top.add(labelRow("Name:",  txtName));
        top.add(labelRow("Street:",txtStreet));
        top.add(labelRow("City:",  txtCity));
        top.add(labelRow("State:", txtState));
        top.add(labelRow("Zip:",   txtZip));
        add(top, BorderLayout.NORTH);

        // center: line item entry + text area
        JPanel center = new JPanel(new BorderLayout(5,5));
        JPanel entry = new JPanel(new FlowLayout(FlowLayout.LEFT,6,4));
        entry.add(new JLabel("Product:")); entry.add(txtProd);
        entry.add(new JLabel("Unit Price:")); entry.add(txtPrice);
        entry.add(new JLabel("Qty:")); entry.add(txtQty);
        entry.add(btnAdd);
        center.add(entry, BorderLayout.NORTH);

        area.setEditable(false);
        area.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        center.add(new JScrollPane(area), BorderLayout.CENTER);
        add(center, BorderLayout.CENTER);

        // bottom: buttons
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT,6,4));
        bottom.add(btnPreview);
        bottom.add(btnNew);
        bottom.add(btnQuit);
        add(bottom, BorderLayout.SOUTH);

        // actions
        btnAdd.addActionListener(e -> addLine());
        btnPreview.addActionListener(e -> preview());
        btnNew.addActionListener(e -> clearAll());
        btnQuit.addActionListener(e -> System.exit(0));

        pack();
        setLocationRelativeTo(null);
    }

    private JPanel labelRow(String label, JComponent field) {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT,6,2));
        p.add(new JLabel(label)); p.add(field);
        return p;
    }

    private boolean ensureInvoice() {
        if (invoice != null) return true;
        String title = txtTitle.getText().trim();
        String name = txtName.getText().trim();
        String street = txtStreet.getText().trim();
        String city = txtCity.getText().trim();
        String state = txtState.getText().trim();
        String zip = txtZip.getText().trim();
        if (title.isEmpty() || name.isEmpty() || street.isEmpty()
                || city.isEmpty() || state.isEmpty() || zip.isEmpty()) {
            JOptionPane.showMessageDialog(this,"Fill in title and full address first.");
            return false;
        }
        invoice = new Invoice(title, new CustomerAddress(name,street,city,state,zip));
        area.append("Started: " + title + "\n\n");
        return true;
    }

    private void addLine() {
        if (!ensureInvoice()) return;

        String prod = txtProd.getText().trim();
        String priceText = txtPrice.getText().trim();
        String qtyText = txtQty.getText().trim();
        if (prod.isEmpty() || priceText.isEmpty() || qtyText.isEmpty()) {
            JOptionPane.showMessageDialog(this,"Enter product, price, and qty.");
            return;
        }
        double price; int qty;
        try {
            price = Double.parseDouble(priceText);
            qty = Integer.parseInt(qtyText);
            if (price < 0 || qty <= 0) throw new NumberFormatException();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,"Price must be >= 0 and qty > 0.");
            return;
        }

        LineItem li = new LineItem(new Product(prod, price), qty);
        invoice.addItem(li);
        area.append(String.format("Added: %-18s x%3d = %.2f\n", prod, qty, li.getLineTotal()));

        txtProd.setText(""); txtPrice.setText(""); txtQty.setText("");
        txtProd.requestFocus();
    }

    private void preview() {
        if (!ensureInvoice()) return;
        area.append("\n" + invoice.format());
    }

    private void clearAll() {
        txtTitle.setText("");
        txtName.setText(""); txtStreet.setText("");
        txtCity.setText(""); txtState.setText(""); txtZip.setText("");
        txtProd.setText(""); txtPrice.setText(""); txtQty.setText("");
        area.setText("");
        invoice = null;
        txtTitle.requestFocus();
    }
}
