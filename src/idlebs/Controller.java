package idlebs;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.util.logging.Level;
import java.util.logging.Logger;
public class Controller {
    private View view;
    private Model model;
    private Save save;
    public Controller() {
        model = new Model();
        save = new Save();
        int saveFound = save.load();
        switch (saveFound) {
            case 0 -> model.init(save.getPoint(), save.getPointStat(), save.getPointGetters(), save.getGetterPower(), save.getGetterPowerPower());
            case 1 -> {
            }
            default -> throw new AssertionError();
        }
        java.awt.EventQueue.invokeLater(() -> {
            view = new View();
            view.setVisible(true);
            
            view.getBuy().addActionListener(e -> {
                buyersPlus();
            });
            view.getUpgradeGetters().addActionListener(e -> {
                upgradesPlus();
            });
            view.getUpgradeU().addActionListener(e -> {
                uuPlus();
            });
            view.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosing(WindowEvent e) {
                    save.save(model.getPoint(), model.getPointStat(), model.getPointGetters(), model.getGetterPower(), model.getGetterPowerPower());
                }
            });
            updateCounts();
        });
        Thread gameLoop = new Thread(() -> {
            while (true) {
                try {
                    model.pointsAdd();
                    Thread.sleep(1000);
                } catch (InterruptedException ex) {
                    Logger.getLogger(Controller.class.getName()).log(Level.SEVERE, null, ex);
                }

                java.awt.EventQueue.invokeLater(this::updateCounts);
            }
        });
        gameLoop.start();
    }
    private void buyersPlus() {
        model.increaseBuyers();
        updateCounts();
    }
    private void upgradesPlus() {
        model.powerIncrease();
        updateCounts();
    }
    private void uuPlus() {
        model.powerPowerIncrease();
        updateCounts();
    }
    private void updateCounts() {
        view.pointsAdd((int) model.getPoint());
        view.gotGetters(model.getPointGetters(), (int) model.getCost());
        view.gotGetterUpgrades((int) model.getGetterPower(), (int) model.getGetterPowerCost());
        view.gotGetterUpgradeUpgrades((int) model.getGetterPowerPower(), (int) model.getGetterPowerPowerCost());
        view.ppsDisplay(model.getPps());
        view.tpeDisplay(model.getPointStat());
    }
}