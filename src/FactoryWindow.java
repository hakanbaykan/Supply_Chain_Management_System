import javax.swing.*;
import java.awt.*;

public class FactoryWindow extends JFrame {
JButton back, addf,editf ;
DefaultListModel<Factory> factoryListModel;
JList<Factory> factoryList;



    public FactoryWindow(){
        setTitle("Factory List");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400,400);

        JPanel topPanel = new JPanel();
        topPanel.setLayout(new FlowLayout(FlowLayout.RIGHT));
        back = new JButton("Back");
        add(topPanel,BorderLayout.NORTH);
        topPanel.add(back);

        JPanel lowPanel = new JPanel();
        lowPanel.setLayout(new FlowLayout(FlowLayout.RIGHT));
        addf = new JButton("Add New Factory");
        editf = new JButton("Edit Factory");
        add(lowPanel,BorderLayout.SOUTH);
        lowPanel.add(addf);
        lowPanel.add(editf);


        factoryListModel = new DefaultListModel<>();
        factoryList = new JList<>(factoryListModel);

        factoryList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(factoryList),BorderLayout.CENTER);

        for (Factory f : DataStore.factories){
            factoryListModel.addElement(f);
        }


        FactoryListener listener = new FactoryListener(this);
        back.addActionListener(listener);
        addf.addActionListener(listener);
        editf.addActionListener(listener);







        setVisible(true);


    }



}
