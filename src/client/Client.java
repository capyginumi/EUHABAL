package src.client;

import src.database.Database;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.net.URL;
import java.sql.Connection;
import java.sql.SQLException;

public class Client {
    private JPanel panelClient;
    private JTabbedPane tabPanelClient;
    private JRadioButton choicesButtonsCar;
    private JRadioButton choicesButtonMotorcycle;
    private JComboBox comboBox1;
    private JLabel logo;
    private JLabel iconMotorcyle;
    private JLabel iconCar;
    private JLabel iconAccountBalance;
    private JLabel iconCash;
    private JRadioButton choicesButtonCash;
    private JRadioButton choicesButtonAccountButton;
    private JLabel logoHistory;
    private JTable tableHistory;
    private JButton buttonSort;
    private JButton buttonDate;
    private JButton buttonOrder;
    private JButton buttonBook;

    static void main(String[] args) {

        JFrame frame = new JFrame("Client");
        Client client = new Client();
        frame.setSize(450, 600);
        frame.setContentPane(client.panelClient);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        // STARTING FROM HERE, SETS THE ICONS FOR CAR, MOTORSCYLE, CASH, AND ACCOUNT BALANCE
        client.logo.setIcon(new ImageIcon(client.getImage("/src/images/EURideLogo.png",150,150)));
        client.logo.setText("");
        client.logo.setOpaque(false);

        client.iconMotorcyle.setIcon(new ImageIcon(client.getImage("/src/images/Motor.png", 39,31)));
        client.iconMotorcyle.setText("");
        client.iconMotorcyle.setOpaque(false);

        client.iconCar.setIcon(new ImageIcon(client.getImage("/src/images/Car.png",39,31)));
        client.iconCar.setText("");
        client.iconCar.setOpaque(false);

        client.iconCash.setIcon(new ImageIcon(client.getImage("/src/images/cash.png", 39, 31)));
        client.iconCash.setText("");
        client.iconCash.setOpaque(false);

        client.iconAccountBalance.setIcon(new ImageIcon(client.getImage("/src/images/AccountBalance.png",39,31)));
        client.iconAccountBalance.setText("");
        client.iconAccountBalance.setOpaque(false);

        client.logoHistory.setIcon(new ImageIcon(client.getImage("/src/images/EURideLogo.png",150,150)));
        client.logoHistory.setText("");
        client.logoHistory.setOpaque(false);

        // ENDS HERE....

        // GROUPED THE CHOICES BUTTON, TO PREVENT MULTIPLE SELECTION ON GROUPED BUTTONS

        ButtonGroup vehicleGroup = new ButtonGroup();

        vehicleGroup.add(client.choicesButtonsCar);
        vehicleGroup.add(client.choicesButtonMotorcycle);

        ButtonGroup paymentMethod = new ButtonGroup();
        paymentMethod.add(client.choicesButtonCash);
        paymentMethod.add(client.choicesButtonAccountButton);

        // CREATES THE HISTORY TABLE
        DefaultTableModel model = new DefaultTableModel();

        model.addColumn("Rider");
        model.addColumn("Contact");
        model.addColumn("Vehicle");
        model.addColumn("Date");
        model.addColumn("Destination");
        model.addColumn("Total");

        model.addRow(new Object[]{
                "John Doe",
                "09123456789",
                "Motorcycle",
                "11/28/2026",
                "SM City Lucena",
                50.00
        });

        client.tableHistory.setModel(model);

        // SETS THE ICON FOR EACH TAB

        client.tabPanelClient.setIconAt(0, new ImageIcon(client.getImage("/src/images/Ride.png",24,24)));
        client.tabPanelClient.setTitleAt(0, "");

        client.tabPanelClient.setIconAt(1, new ImageIcon(client.getImage("/src/images/History.png",24,24)));
        client.tabPanelClient.setTitleAt(1, "");

        client.tabPanelClient.setIconAt(2, new ImageIcon(client.getImage("/src/images/Profile.png",24,24)));
        client.tabPanelClient.setTitleAt(2, "");

        client.tabPanelClient.setIconAt(3, new ImageIcon(client.getImage("/src/images/Setting.png",24,24)));
        client.tabPanelClient.setTitleAt(3, "");

        try {
            Connection connection = Database.getConnection();

            System.out.println("DATABASE CONNECTED!");

            connection.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    public Image getImage(String path, int width, int height) {
        URL location = Client.class.getResource(path);
        ImageIcon icon = new ImageIcon(location);
        Image image = icon.getImage().getScaledInstance(width,height, Image.SCALE_SMOOTH);
        return image;
    }








}
