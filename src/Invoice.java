import java.util.ArrayList;

public class Invoice {
    private String title;
    private CustomerAddress customer;
    private ArrayList<LineItem> items = new ArrayList<>();

    public Invoice(String title, CustomerAddress customer) {
        this.title = title;
        this.customer = customer;
    }
    public void addItem(LineItem li) { items.add(li); }

    public double getTotal() {
        double t = 0;
        for (LineItem li : items) t += li.getLineTotal();
        return t;
    }

    public String format() {
        StringBuilder s = new StringBuilder();
        s.append("====================================\n");
        s.append(title).append("\n");
        s.append("====================================\n\n");
        s.append("Customer:\n").append(customer.toBlock()).append("\n\n");
        s.append("------------------------------------\n");
        s.append(String.format("%-20s %5s %10s\n","Product","Qty","Total"));
        s.append("------------------------------------\n");
        for (LineItem li : items) {
            s.append(String.format("%-20s %5d %10.2f\n",
                    li.getProduct().getName(),
                    li.getQuantity(),
                    li.getLineTotal()));
        }
        s.append("------------------------------------\n");
        s.append(String.format("%-20s %5s %10.2f\n","Amount Due","",getTotal()));
        s.append("====================================\n");
        return s.toString();
    }
}
