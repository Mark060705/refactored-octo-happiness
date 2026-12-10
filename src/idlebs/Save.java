package idlebs;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;
public class Save {
    private double point;
    private double pointStat;
    private int pointGetters;
    private double getterPower;
    private double getterPowerPower;
    public void save(double point, double pointStat, int pointGetters, double getterPower, double getterPowerPower) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("save.txt"))) {
            writer.write(String.valueOf(point));
            writer.newLine();
            writer.write(String.valueOf(pointStat));
            writer.newLine();
            writer.write(String.valueOf(pointGetters));
            writer.newLine();
            writer.write(String.valueOf(getterPower));
            writer.newLine();
            writer.write(String.valueOf(getterPowerPower));
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Error in saving game");
        }
    }  
    public int load() {
        File file = new File("save.txt");
        if (!file.exists()) {
            return 1;
        }
        try (Scanner scanner = new Scanner(file)) {
            point = Double.parseDouble(scanner.nextLine());
            pointStat = Double.parseDouble(scanner.nextLine());
            pointGetters = Integer.parseInt(scanner.nextLine());
            getterPower = Double.parseDouble(scanner.nextLine());
            getterPowerPower = Double.parseDouble(scanner.nextLine());
            return 0;
        } catch (IOException e) {
            return 1;
        }
    }
    public double getPoint() {
        return point;
    }
    public double getPointStat() {
        return pointStat;
    }
    public int getPointGetters() {
        return pointGetters;
    }
    public double getGetterPower() {
        return getterPower;
    }
    public double getGetterPowerPower() {
        return getterPowerPower;
    }
}
