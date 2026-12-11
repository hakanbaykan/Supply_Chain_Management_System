import javax.swing.*;
import java.awt.*;

public class AddProducerWindow extends JFrame {
    JTextField name,cost,sellingPrice,capacity,initialfund;
    JButton OK,Cancel;

    public AddProducerWindow(RMPWindow parent){
        setSize(200,200);
        setTitle("Add New Producer");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        JPanel lowpanel = new JPanel();
        lowpanel.setLayout(new FlowLayout(FlowLayout.RIGHT));


        JPanel formPanel = new JPanel(new GridLayout(5, 2,5,5));
        add(formPanel,BorderLayout.CENTER);
        add(lowpanel, BorderLayout.SOUTH);

        OK = new JButton("OK");
        Cancel = new JButton("Cancel");
        lowpanel.add(Cancel);
        lowpanel.add(OK);

        name = new JTextField();
        formPanel.add(new JLabel("Name:"));
        formPanel.add(name);

        cost = new JTextField();
        formPanel.add(new JLabel("Cost:"));
        formPanel.add(cost);

        sellingPrice = new JTextField();
        formPanel.add(new JLabel("Selling Price:"));
        formPanel.add(sellingPrice);

        capacity = new JTextField();
        formPanel.add(new JLabel("Capacity"));
        formPanel.add(capacity);

        initialfund = new JTextField();
        formPanel.add(new JLabel("Initial Fund:"));
        formPanel.add(initialfund);




ProducerAction listenerp = new ProducerAction(this,parent);
        Cancel.addActionListener(listenerp);
OK.addActionListener(listenerp);







        setVisible(true);
    }
}
