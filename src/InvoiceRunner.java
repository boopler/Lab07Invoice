import javax.swing.SwingUtilities;

public class InvoiceRunner {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override public void run() {
                new InvoiceFrame().setVisible(true);
            }
        });
    }
}
