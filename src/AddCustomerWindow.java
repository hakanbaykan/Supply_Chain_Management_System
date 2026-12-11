import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AddCustomerWindow extends JFrame {
    JButton ok,cancel;
    JTextField name,balance;

    AddCustomerWindow(CustomerWindow window){
        setSize(200,200);
        setTitle("Add New Customer");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel lowPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        add(lowPanel,BorderLayout.SOUTH);
        ok = new JButton("OK");
        cancel = new JButton("Back");
        lowPanel.add(cancel);
        lowPanel.add(ok);

        JPanel mainPanel = new JPanel(new GridLayout(2,2,5,10));
        name = new JTextField();
        mainPanel.add(new JLabel("Customer Name:"));
        mainPanel.add(name);

        mainPanel.add(new JLabel("Initial Balance:"));
        balance = new JTextField();
        mainPanel.add(balance);
        add(mainPanel,BorderLayout.CENTER);

        cancel.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

    AddCustomerAction listener = new AddCustomerAction(window,this);
    ok.addActionListener(listener);







        setVisible(true);
    }






}
