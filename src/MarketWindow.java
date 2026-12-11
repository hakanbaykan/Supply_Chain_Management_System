import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MarketWindow extends JFrame {
    JButton back,addMarket,editMarket;
    DefaultListModel<Market> marketListModel;
    JList<Market> marketList;

    public MarketWindow(){
    setSize(400,400);
    setTitle("Market List");
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
    back = new JButton("Back");
    add(topPanel,BorderLayout.NORTH);
    topPanel.add(back);

    JPanel lowPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
    addMarket = new JButton("Add New Market");
    editMarket = new JButton("Edit Market");
    add(lowPanel,BorderLayout.SOUTH);
    lowPanel.add(addMarket);
    lowPanel.add(editMarket);

    marketListModel = new DefaultListModel<>();
    marketList = new JList<>(marketListModel);
    marketList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    add(new JScrollPane(marketList),BorderLayout.CENTER);

    for (Market market : DataStore.markets){
        marketListModel.addElement(market);
    }
    back.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() instanceof JButton button){
                String s = button.getText();
                if (s.equals("Back")){
                    dispose();
                BaseWindow baseWindow = new BaseWindow();
                }}}});
MarketListener listener = new MarketListener(this);
addMarket.addActionListener(listener);
editMarket.addActionListener(listener);


setVisible(true);

    }










}
