import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CustomerWindow extends JFrame {
    JButton add, edit, delete, back;
    DefaultListModel<Customer> customerListModel;
    JList<Customer> customerList;

    public CustomerWindow(){
        setSize(400,400);
        setTitle("Customer List");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        back = new JButton("Back");
        topPanel.add(back);
        add(topPanel,BorderLayout.NORTH);
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                new BaseWindow();
            }
        });

        JPanel lowPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        add = new JButton("Add New Customer");
        edit = new JButton("Edit Customer");
        delete = new JButton("Delete Customer");
        add(lowPanel,BorderLayout.SOUTH);
        lowPanel.add(add);
        lowPanel.add(edit);
        lowPanel.add(delete);

        customerListModel = new DefaultListModel<>();
        customerList = new JList<>(customerListModel);
        customerList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(customerList),BorderLayout.CENTER);

        for (Customer customer : DataStore.customers){
            customerListModel.addElement(customer);
        }

        CustomerListener listener = new CustomerListener(this);
        add.addActionListener(listener);
        edit.addActionListener(listener);
        delete.addActionListener(listener);

        setVisible(true);
    }
}
