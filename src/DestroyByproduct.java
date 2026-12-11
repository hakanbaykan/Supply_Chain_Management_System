import javax.swing.*;
import java.awt.*;

public class DestroyByproduct extends JFrame {
    JTextField amount;
    JComboBox<Byproduct> bybox;
    JLabel stock;
    JButton back, destroy;
    EditFactoryWindow window;

    public DestroyByproduct(EditFactoryWindow window){
        this.window = window;
        setSize(400,400);
        setTitle("Destroy ByProduct");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        back = new JButton("Back");
        topPanel.add(back);
        add(topPanel,BorderLayout.NORTH);

        JPanel mainPanel = new JPanel(new GridLayout(3,2,5,10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30,30,30,30));
        mainPanel.add(new JLabel("Select Byproduct"));
        bybox = new JComboBox<>();
        for (Byproduct byproduct : window.factory.byproducts){
            bybox.addItem(byproduct);
        }
        mainPanel.add(bybox);

        mainPanel.add(new JLabel("In Stock:"));
        stock = new JLabel();
        mainPanel.add(stock);

        mainPanel.add(new JLabel("Amount:"));
        amount = new JTextField();
        amount.setPreferredSize(new Dimension(150,25));
        JPanel amountPanel = new JPanel(new GridBagLayout());
        amountPanel.add(amount);
        mainPanel.add(amountPanel);
        add(mainPanel,BorderLayout.CENTER);

        destroy = new JButton("Destroy");
        JPanel bottompanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        destroy.setPreferredSize(new Dimension(150,25));
        bottompanel.add(destroy);
        add(bottompanel,BorderLayout.SOUTH);

        bybox.addActionListener(e -> updateStock());
        updateStock();

        DestroyByListener listener = new DestroyByListener(this);
        back.addActionListener(listener);
        destroy.addActionListener(listener);

        setVisible(true);
    }

    void updateStock(){
        Byproduct selected = (Byproduct) bybox.getSelectedItem();
        stock.setText(selected == null ? "-" : selected.amount + " (cost " + selected.cost + " each)");
    }
}
