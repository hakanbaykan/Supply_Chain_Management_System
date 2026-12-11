import javax.swing.*;
import java.awt.*;

public class RMPWindow extends JFrame {
    JButton edit,newpro,back;
    DefaultListModel<Producer> producerListModel;
    JList<Producer> producerList;
    public RMPWindow(){
        setTitle("Raw Material Producers");
        setSize(400,400);
setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout(FlowLayout.LEFT));
        JPanel lowpanel = new JPanel();
        lowpanel.setLayout(new BorderLayout());
        JPanel grouppanel = new JPanel();
        grouppanel.setLayout(new FlowLayout(FlowLayout.RIGHT));
        lowpanel.add(grouppanel, BorderLayout.EAST);
        JPanel toppanel = new JPanel();
        toppanel.setLayout(new BorderLayout());
        add(toppanel, BorderLayout.NORTH);
        add(panel);
        add(lowpanel,BorderLayout.SOUTH);
        edit = new JButton("Edit Producer");
        newpro = new JButton("Add New Producer");
        back = new JButton("Back");
        grouppanel.add(newpro);
        grouppanel.add(edit);
        toppanel.add(back, BorderLayout.EAST);

        RMPActionListener listener = new RMPActionListener(this);
        newpro.addActionListener(listener);
        back.addActionListener(listener);
        edit.addActionListener(listener);

        producerListModel = new DefaultListModel<>();
        producerList = new JList<>(producerListModel);
        for (Producer p : DataStore.producers) {
            producerListModel.addElement(p);
        }
            producerList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
            add(new JScrollPane(producerList), BorderLayout.CENTER);







        setVisible(true);



    }
    public DefaultListModel<Producer> getModel() {
        return producerListModel;
    }

    public JList<Producer> getList() {
        return producerList;
    }
}
