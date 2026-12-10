package idlebs;
import java.util.Locale;
import java.text.NumberFormat;
import javax.swing.JButton;
public class View extends javax.swing.JFrame {
    private final String DEFTEXT = "Points: ";
    private final String DEFTEXTCOST = "Cost: ";
    private final String DEFTEXTGETTERS = "Point getters: ";
    private final String DEFTEXTGETTERPOWER = "Getter lvl: ";
    private final String DEFTEXTPPS = "Pps: ";
    private final String DEFTEXTTPE = "Total points earned: ";
    private final String DEFTEXTUU = "Getter upgrades lvl: ";
    private final NumberFormat numberFormat = NumberFormat.getInstance(Locale.GERMANY);
    public View() {
        initComponents();     
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pointsDisplay = new javax.swing.JLabel();
        pointGetters = new javax.swing.JLabel();
        buy = new javax.swing.JButton();
        cost = new javax.swing.JLabel();
        upgradeGetters = new javax.swing.JButton();
        upgradeCost = new javax.swing.JLabel();
        getterLvl = new javax.swing.JLabel();
        ppsDisplay = new javax.swing.JLabel();
        tpe = new javax.swing.JLabel();
        uulvl = new javax.swing.JLabel();
        upgradeU = new javax.swing.JButton();
        uuCost = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("World's Worst Idle Game");

        pointsDisplay.setText("Points: ");

        pointGetters.setText("Point getters: ");

        buy.setText("Get getters");

        cost.setText("Cost: ");

        upgradeGetters.setText("Upgrade getters");

        upgradeCost.setText("Cost: ");

        getterLvl.setText("Getter lvl: ");

        ppsDisplay.setText("Pps: ");

        tpe.setText("Total points earned: ");

        uulvl.setText("Getter upgrades lvl: ");

        upgradeU.setText("Upgrade upgrades");

        uuCost.setText("Cost: ");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pointsDisplay)
                    .addComponent(pointGetters)
                    .addComponent(getterLvl)
                    .addComponent(ppsDisplay)
                    .addComponent(uulvl)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(upgradeU)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(uuCost))
                    .addComponent(tpe)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                            .addComponent(buy)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cost))
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                            .addComponent(upgradeGetters)
                            .addGap(18, 18, 18)
                            .addComponent(upgradeCost))))
                .addContainerGap(231, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pointsDisplay)
                .addGap(18, 18, 18)
                .addComponent(pointGetters)
                .addGap(18, 18, 18)
                .addComponent(getterLvl)
                .addGap(18, 18, 18)
                .addComponent(uulvl)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(buy)
                    .addComponent(cost))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(upgradeGetters)
                    .addComponent(upgradeCost))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(upgradeU)
                    .addComponent(uuCost))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 51, Short.MAX_VALUE)
                .addComponent(ppsDisplay)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(tpe)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public JButton getUpgradeGetters() {
        return upgradeGetters;
    }
    public JButton getBuy() {
        return buy;
    }
    public JButton getUpgradeU() {
        return upgradeU;
    }
    public void tpeDisplay(double tpenum) {
        String txt = String.format("%.3f", tpenum);
        tpe.setText(DEFTEXTTPE + numberFormat.format(tpenum));
    }

    public void ppsDisplay(double pps) {
        ppsDisplay.setText(DEFTEXTPPS + numberFormat.format(pps));
    }

    public void gotGetters(int text, int text2) {
        pointGetters.setText(DEFTEXTGETTERS + numberFormat.format(text));
        cost.setText(DEFTEXTCOST + numberFormat.format(text2));
    }

    public void pointsAdd(int points) {
        pointsDisplay.setText(DEFTEXT + numberFormat.format(points));
    }

    public void gotGetterUpgrades(int text, int text2) {
        getterLvl.setText(DEFTEXTGETTERPOWER + numberFormat.format(text));
        upgradeCost.setText(DEFTEXTCOST + numberFormat.format(text2));
    }

    public void gotGetterUpgradeUpgrades(int text, int text2) {
        uulvl.setText(DEFTEXTUU + numberFormat.format(text) + "/20");
        uuCost.setText(DEFTEXTCOST + numberFormat.format(text2));
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton buy;
    private javax.swing.JLabel cost;
    private javax.swing.JLabel getterLvl;
    private javax.swing.JLabel pointGetters;
    private javax.swing.JLabel pointsDisplay;
    private javax.swing.JLabel ppsDisplay;
    private javax.swing.JLabel tpe;
    private javax.swing.JLabel upgradeCost;
    private javax.swing.JButton upgradeGetters;
    private javax.swing.JButton upgradeU;
    private javax.swing.JLabel uuCost;
    private javax.swing.JLabel uulvl;
    // End of variables declaration//GEN-END:variables
}