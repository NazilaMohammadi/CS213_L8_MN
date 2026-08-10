// Nazila Mohammadi - Lab 8

import javax.swing.*;
import java.awt.*;

public class PizzaBuilder {

    public static void main(String[] args) {

        JFrame frmPizzaBuilder = new JFrame("Build a Pizza by Nazila's Pizza");
        frmPizzaBuilder.setSize(1200, 700);
        frmPizzaBuilder.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frmPizzaBuilder.setLayout(new BorderLayout());
        Color backgroundColor = new Color(245, 230, 190);
        Font font = new Font("Arial", Font.PLAIN, 14);
        JPanel pnlChoices = new JPanel();
        JPanel pnlPizza = new JPanel();
        JPanel pnlCart = new JPanel();
        pnlChoices.setPreferredSize(new Dimension(550, 650));
        pnlCart.setPreferredSize(new Dimension(300, 650));
        pnlChoices.setBackground(backgroundColor);
        pnlPizza.setBackground(backgroundColor);
        pnlCart.setBackground(backgroundColor);
        pnlChoices.setLayout(new GridLayout(0, 5, 5, 5));
        pnlPizza.setLayout(new BorderLayout());
        pnlCart.setLayout(new BorderLayout());
        JLabel lblSize = new JLabel("Size");
        JRadioButton rdoSmall = new JRadioButton("Small $8");
        JRadioButton rdoMedium = new JRadioButton("Medium $10");
        JRadioButton rdoLarge = new JRadioButton("Large $12");
        ButtonGroup grpSize = new ButtonGroup();
        grpSize.add(rdoSmall);
        grpSize.add(rdoMedium);
        grpSize.add(rdoLarge);
        rdoSmall.setSelected(true);
        JLabel lblCrust = new JLabel("Crust");
        JRadioButton rdoThin = new JRadioButton("Thin $0");
        JRadioButton rdoRegular = new JRadioButton("Regular $1");
        JRadioButton rdoThick = new JRadioButton("Thick $2");
        ButtonGroup grpCrust = new ButtonGroup();
        grpCrust.add(rdoThin);
        grpCrust.add(rdoRegular);
        grpCrust.add(rdoThick);
        rdoThin.setSelected(true);
        JLabel lblToppings = new JLabel("Toppings");
        JLabel lblPepperoni = new JLabel("Pepperoni");
        JLabel lblMushrooms = new JLabel("Mushrooms");
        JLabel lblOnions = new JLabel("Onions");
        JLabel lblGreenPeppers = new JLabel("Green Peppers");
        JRadioButton rdoPepNone = new JRadioButton("None");
        JRadioButton rdoPepWhole = new JRadioButton("Whole");
        JRadioButton rdoPepLeft = new JRadioButton("Left");
        JRadioButton rdoPepRight = new JRadioButton("Right");
        ButtonGroup grpPepperoni = new ButtonGroup();
        grpPepperoni.add(rdoPepNone);
        grpPepperoni.add(rdoPepWhole);
        grpPepperoni.add(rdoPepLeft);
        grpPepperoni.add(rdoPepRight);
        rdoPepNone.setSelected(true);
        JRadioButton rdoMushNone = new JRadioButton("None");
        JRadioButton rdoMushWhole = new JRadioButton("Whole");
        JRadioButton rdoMushLeft = new JRadioButton("Left");
        JRadioButton rdoMushRight = new JRadioButton("Right");
        ButtonGroup grpMushrooms = new ButtonGroup();
        grpMushrooms.add(rdoMushNone);
        grpMushrooms.add(rdoMushWhole);
        grpMushrooms.add(rdoMushLeft);
        grpMushrooms.add(rdoMushRight);
        rdoMushNone.setSelected(true);
        JRadioButton rdoOnionNone = new JRadioButton("None");
        JRadioButton rdoOnionWhole = new JRadioButton("Whole");
        JRadioButton rdoOnionLeft = new JRadioButton("Left");
        JRadioButton rdoOnionRight = new JRadioButton("Right");
        ButtonGroup grpOnions = new ButtonGroup();
        grpOnions.add(rdoOnionNone);
        grpOnions.add(rdoOnionWhole);
        grpOnions.add(rdoOnionLeft);
        grpOnions.add(rdoOnionRight);
        rdoOnionNone.setSelected(true);
        JRadioButton rdoGreenNone = new JRadioButton("None");
        JRadioButton rdoGreenWhole = new JRadioButton("Whole");
        JRadioButton rdoGreenLeft = new JRadioButton("Left");
        JRadioButton rdoGreenRight = new JRadioButton("Right");
        ButtonGroup grpGreenPeppers = new ButtonGroup();
        grpGreenPeppers.add(rdoGreenNone);
        grpGreenPeppers.add(rdoGreenWhole);
        grpGreenPeppers.add(rdoGreenLeft);
        grpGreenPeppers.add(rdoGreenRight);
        rdoGreenNone.setSelected(true);
        rdoSmall.setBackground(backgroundColor);
        rdoMedium.setBackground(backgroundColor);
        rdoLarge.setBackground(backgroundColor);
        rdoThin.setBackground(backgroundColor);
        rdoRegular.setBackground(backgroundColor);
        rdoThick.setBackground(backgroundColor);
        rdoPepNone.setBackground(backgroundColor);
        rdoPepWhole.setBackground(backgroundColor);
        rdoPepLeft.setBackground(backgroundColor);
        rdoPepRight.setBackground(backgroundColor);
        rdoMushNone.setBackground(backgroundColor);
        rdoMushWhole.setBackground(backgroundColor);
        rdoMushLeft.setBackground(backgroundColor);
        rdoMushRight.setBackground(backgroundColor);
        rdoOnionNone.setBackground(backgroundColor);
        rdoOnionWhole.setBackground(backgroundColor);
        rdoOnionLeft.setBackground(backgroundColor);
        rdoOnionRight.setBackground(backgroundColor);
        rdoGreenNone.setBackground(backgroundColor);
        rdoGreenWhole.setBackground(backgroundColor);
        rdoGreenLeft.setBackground(backgroundColor);
        rdoGreenRight.setBackground(backgroundColor);
        pnlChoices.add(lblSize);
        pnlChoices.add(rdoSmall);
        pnlChoices.add(rdoMedium);
        pnlChoices.add(rdoLarge);
        pnlChoices.add(new JLabel(""));
        pnlChoices.add(lblCrust);
        pnlChoices.add(rdoThin);
        pnlChoices.add(rdoRegular);
        pnlChoices.add(rdoThick);
        pnlChoices.add(new JLabel(""));
        pnlChoices.add(lblToppings);
        pnlChoices.add(new JLabel("None"));
        pnlChoices.add(new JLabel("Whole $2"));
        pnlChoices.add(new JLabel("Left $1"));
        pnlChoices.add(new JLabel("Right $1"));
        pnlChoices.add(lblPepperoni);
        pnlChoices.add(rdoPepNone);
        pnlChoices.add(rdoPepWhole);
        pnlChoices.add(rdoPepLeft);
        pnlChoices.add(rdoPepRight);
        pnlChoices.add(lblMushrooms);
        pnlChoices.add(rdoMushNone);
        pnlChoices.add(rdoMushWhole);
        pnlChoices.add(rdoMushLeft);
        pnlChoices.add(rdoMushRight);
        pnlChoices.add(lblOnions);
        pnlChoices.add(rdoOnionNone);
        pnlChoices.add(rdoOnionWhole);
        pnlChoices.add(rdoOnionLeft);
        pnlChoices.add(rdoOnionRight);
        pnlChoices.add(lblGreenPeppers);
        pnlChoices.add(rdoGreenNone);
        pnlChoices.add(rdoGreenWhole);
        pnlChoices.add(rdoGreenLeft);
        pnlChoices.add(rdoGreenRight);
        JLayeredPane pizzaLayers = new JLayeredPane();
        pizzaLayers.setPreferredSize(new Dimension(300, 300));
        ImageIcon crustIcon = new ImageIcon("images/crust.png");
        Image crustImage = crustIcon.getImage();
        crustImage = crustImage.getScaledInstance(300, 300, Image.SCALE_SMOOTH);
        crustIcon = new ImageIcon(crustImage);
        JLabel lblPizza = new JLabel(crustIcon);
        lblPizza.setBounds(0, 0, 300, 300);
        pizzaLayers.add(lblPizza, Integer.valueOf(0));
        ImageIcon pepperoniIcon = new ImageIcon("images/pepperoni.png");
        Image pepperoniImage = pepperoniIcon.getImage();
        pepperoniImage = pepperoniImage.getScaledInstance(
                300, 300, Image.SCALE_SMOOTH);
        pepperoniIcon = new ImageIcon(pepperoniImage);
        JLabel lblPepWholeImage = new JLabel(pepperoniIcon);
        lblPepWholeImage.setBounds(0, 0, 300, 300);
        lblPepWholeImage.setVisible(false);
        JLabel lblPepLeftImage = new JLabel(pepperoniIcon);
        lblPepLeftImage.setBounds(0, 0, 150, 300);
        lblPepLeftImage.setHorizontalAlignment(SwingConstants.LEFT);
        lblPepLeftImage.setVisible(false);
        JLabel lblPepRightImage = new JLabel(pepperoniIcon);
        lblPepRightImage.setBounds(150, 0, 150, 300);
        lblPepRightImage.setHorizontalAlignment(SwingConstants.RIGHT);
        lblPepRightImage.setVisible(false);
        pizzaLayers.add(lblPepWholeImage, Integer.valueOf(1));
        pizzaLayers.add(lblPepLeftImage, Integer.valueOf(2));
        pizzaLayers.add(lblPepRightImage, Integer.valueOf(2));
        ImageIcon mushroomIcon = new ImageIcon("images/mushroom.png");
        Image mushroomImage = mushroomIcon.getImage();
        mushroomImage = mushroomImage.getScaledInstance(
                300, 300, Image.SCALE_SMOOTH);
        mushroomIcon = new ImageIcon(mushroomImage);
        JLabel lblMushWholeImage = new JLabel(mushroomIcon);
        lblMushWholeImage.setBounds(0, 0, 300, 300);
        lblMushWholeImage.setVisible(false);
        JLabel lblMushLeftImage = new JLabel(mushroomIcon);
        lblMushLeftImage.setBounds(0, 0, 150, 300);
        lblMushLeftImage.setHorizontalAlignment(SwingConstants.LEFT);
        lblMushLeftImage.setVisible(false);
        JLabel lblMushRightImage = new JLabel(mushroomIcon);
        lblMushRightImage.setBounds(150, 0, 150, 300);
        lblMushRightImage.setHorizontalAlignment(SwingConstants.RIGHT);
        lblMushRightImage.setVisible(false);
        pizzaLayers.add(lblMushWholeImage, Integer.valueOf(3));
        pizzaLayers.add(lblMushLeftImage, Integer.valueOf(4));
        pizzaLayers.add(lblMushRightImage, Integer.valueOf(4));
        ImageIcon onionIcon = new ImageIcon("images/onion.png");
        Image onionImage = onionIcon.getImage();
        onionImage = onionImage.getScaledInstance(
                300, 300, Image.SCALE_SMOOTH);
        onionIcon = new ImageIcon(onionImage);
        JLabel lblOnionWholeImage = new JLabel(onionIcon);
        lblOnionWholeImage.setBounds(0, 0, 300, 300);
        lblOnionWholeImage.setVisible(false);
        JLabel lblOnionLeftImage = new JLabel(onionIcon);
        lblOnionLeftImage.setBounds(0, 0, 150, 300);
        lblOnionLeftImage.setHorizontalAlignment(SwingConstants.LEFT);
        lblOnionLeftImage.setVisible(false);
        JLabel lblOnionRightImage = new JLabel(onionIcon);
        lblOnionRightImage.setBounds(150, 0, 150, 300);
        lblOnionRightImage.setHorizontalAlignment(SwingConstants.RIGHT);
        lblOnionRightImage.setVisible(false);
        pizzaLayers.add(lblOnionWholeImage, Integer.valueOf(5));
        pizzaLayers.add(lblOnionLeftImage, Integer.valueOf(6));
        pizzaLayers.add(lblOnionRightImage, Integer.valueOf(6));
        ImageIcon greenIcon = new ImageIcon("images/greenpepper.png");
        Image greenImage = greenIcon.getImage();
        greenImage = greenImage.getScaledInstance(
                300, 300, Image.SCALE_SMOOTH);
        greenIcon = new ImageIcon(greenImage);
        JLabel lblGreenWholeImage = new JLabel(greenIcon);
        lblGreenWholeImage.setBounds(0, 0, 300, 300);
        lblGreenWholeImage.setVisible(false);
        JLabel lblGreenLeftImage = new JLabel(greenIcon);
        lblGreenLeftImage.setBounds(0, 0, 150, 300);
        lblGreenLeftImage.setHorizontalAlignment(SwingConstants.LEFT);
        lblGreenLeftImage.setVisible(false);
        JLabel lblGreenRightImage = new JLabel(greenIcon);
        lblGreenRightImage.setBounds(150, 0, 150, 300);
        lblGreenRightImage.setHorizontalAlignment(SwingConstants.RIGHT);
        lblGreenRightImage.setVisible(false);
        pizzaLayers.add(lblGreenWholeImage, Integer.valueOf(7));
        pizzaLayers.add(lblGreenLeftImage, Integer.valueOf(8));
        pizzaLayers.add(lblGreenRightImage, Integer.valueOf(8));
        rdoPepWhole.addActionListener(e -> {
            lblPepWholeImage.setVisible(true);
            lblPepLeftImage.setVisible(false);
            lblPepRightImage.setVisible(false);
        });
        rdoPepLeft.addActionListener(e -> {
            lblPepWholeImage.setVisible(false);
            lblPepLeftImage.setVisible(true);
            lblPepRightImage.setVisible(false);
        });
        rdoPepRight.addActionListener(e -> {
            lblPepWholeImage.setVisible(false);
            lblPepLeftImage.setVisible(false);
            lblPepRightImage.setVisible(true);
        });
        rdoPepNone.addActionListener(e -> {
            lblPepWholeImage.setVisible(false);
            lblPepLeftImage.setVisible(false);
            lblPepRightImage.setVisible(false);
        });
        rdoMushWhole.addActionListener(e -> {
            lblMushWholeImage.setVisible(true);
            lblMushLeftImage.setVisible(false);
            lblMushRightImage.setVisible(false);
        });
        rdoMushLeft.addActionListener(e -> {
            lblMushWholeImage.setVisible(false);
            lblMushLeftImage.setVisible(true);
            lblMushRightImage.setVisible(false);
        });
        rdoMushRight.addActionListener(e -> {
            lblMushWholeImage.setVisible(false);
            lblMushLeftImage.setVisible(false);
            lblMushRightImage.setVisible(true);
        });
        rdoMushNone.addActionListener(e -> {
            lblMushWholeImage.setVisible(false);
            lblMushLeftImage.setVisible(false);
            lblMushRightImage.setVisible(false);
        });
        rdoOnionWhole.addActionListener(e -> {
            lblOnionWholeImage.setVisible(true);
            lblOnionLeftImage.setVisible(false);
            lblOnionRightImage.setVisible(false);
        });
        rdoOnionLeft.addActionListener(e -> {
            lblOnionWholeImage.setVisible(false);
            lblOnionLeftImage.setVisible(true);
            lblOnionRightImage.setVisible(false);
        });
        rdoOnionRight.addActionListener(e -> {
            lblOnionWholeImage.setVisible(false);
            lblOnionLeftImage.setVisible(false);
            lblOnionRightImage.setVisible(true);
        });
        rdoOnionNone.addActionListener(e -> {
            lblOnionWholeImage.setVisible(false);
            lblOnionLeftImage.setVisible(false);
            lblOnionRightImage.setVisible(false);
        });
        rdoGreenWhole.addActionListener(e -> {
            lblGreenWholeImage.setVisible(true);
            lblGreenLeftImage.setVisible(false);
            lblGreenRightImage.setVisible(false);
        });
        rdoGreenLeft.addActionListener(e -> {
            lblGreenWholeImage.setVisible(false);
            lblGreenLeftImage.setVisible(true);
            lblGreenRightImage.setVisible(false);
        });
        rdoGreenRight.addActionListener(e -> {
            lblGreenWholeImage.setVisible(false);
            lblGreenLeftImage.setVisible(false);
            lblGreenRightImage.setVisible(true);
        });
        rdoGreenNone.addActionListener(e -> {
            lblGreenWholeImage.setVisible(false);
            lblGreenLeftImage.setVisible(false);
            lblGreenRightImage.setVisible(false);
        });
        JLabel lblBuildPizza = new JLabel("Build Your Pizza");
        lblBuildPizza.setFont(new Font("Arial", Font.BOLD, 22));
        lblBuildPizza.setHorizontalAlignment(SwingConstants.CENTER);
        pnlPizza.add(lblBuildPizza, BorderLayout.NORTH);
        JPanel pnlPizzaCenter = new JPanel();
        pnlPizzaCenter.setBackground(backgroundColor);
        pnlPizzaCenter.add(pizzaLayers);
        pnlPizza.add(pnlPizzaCenter, BorderLayout.CENTER);
        JButton btnAddCart = new JButton("Add to Cart");
        JButton btnExit = new JButton("Exit");
        JPanel pnlButtons = new JPanel();
        pnlButtons.setBackground(backgroundColor);
        pnlButtons.add(btnAddCart);
        pnlButtons.add(btnExit);
        pnlPizza.add(pnlButtons, BorderLayout.SOUTH);
        JLabel lblCart = new JLabel("Items in Cart");
        lblCart.setFont(new Font("Arial", Font.BOLD, 18));
        lblCart.setHorizontalAlignment(SwingConstants.CENTER);
        JTextArea txtCart = new JTextArea();
        txtCart.setEditable(false);
        txtCart.setFont(new Font("Monospaced", Font.PLAIN, 13));
        JScrollPane scrCart = new JScrollPane(txtCart);
        pnlCart.add(lblCart, BorderLayout.NORTH);
        pnlCart.add(scrCart, BorderLayout.CENTER);
        btnAddCart.addActionListener(e -> {
            double total = 0;
            String cart = "";
            cart += String.format("%-22s %7s%n", "Item", "Price");
            cart += "------------------------------\n";
            if (rdoSmall.isSelected()) {
                cart += String.format("%-22s $%5.2f%n",
                        "Small Pizza", 8.00);
                total += 8.00;
            }
            if (rdoMedium.isSelected()) {
                cart += String.format("%-22s $%5.2f%n",
                        "Medium Pizza", 10.00);
                total += 10.00;
            }
            if (rdoLarge.isSelected()) {
                cart += String.format("%-22s $%5.2f%n",
                        "Large Pizza", 12.00);
                total += 12.00;
            }
            if (rdoThin.isSelected()) {
                cart += String.format("%-22s $%5.2f%n",
                        "Thin Crust", 0.00);
            }
            if (rdoRegular.isSelected()) {
                cart += String.format("%-22s $%5.2f%n",
                        "Regular Crust", 1.00);
                total += 1.00;
            }
            if (rdoThick.isSelected()) {
                cart += String.format("%-22s $%5.2f%n",
                        "Thick Crust", 2.00);
                total += 2.00;
            }
            if (rdoPepWhole.isSelected()) {
                cart += String.format("%-22s $%5.2f%n",
                        "Pepperoni Whole", 2.00);
                total += 2.00;
            }
            if (rdoPepLeft.isSelected()) {
                cart += String.format("%-22s $%5.2f%n",
                        "Pepperoni Left", 1.00);
                total += 1.00;
            }
            if (rdoPepRight.isSelected()) {
                cart += String.format("%-22s $%5.2f%n",
                        "Pepperoni Right", 1.00);
                total += 1.00;
            }
            if (rdoMushWhole.isSelected()) {
                cart += String.format("%-22s $%5.2f%n",
                        "Mushrooms Whole", 2.00);
                total += 2.00;
            }
            if (rdoMushLeft.isSelected()) {
                cart += String.format("%-22s $%5.2f%n",
                        "Mushrooms Left", 1.00);
                total += 1.00;
            }
            if (rdoMushRight.isSelected()) {
                cart += String.format("%-22s $%5.2f%n",
                        "Mushrooms Right", 1.00);
                total += 1.00;
            }
            if (rdoOnionWhole.isSelected()) {
                cart += String.format("%-22s $%5.2f%n",
                        "Onions Whole", 2.00);
                total += 2.00;
            }
            if (rdoOnionLeft.isSelected()) {
                cart += String.format("%-22s $%5.2f%n",
                        "Onions Left", 1.00);
                total += 1.00;
            }
            if (rdoOnionRight.isSelected()) {
                cart += String.format("%-22s $%5.2f%n",
                        "Onions Right", 1.00);
                total += 1.00;
            }
            if (rdoGreenWhole.isSelected()) {
                cart += String.format("%-22s $%5.2f%n",
                        "Green Peppers Whole", 2.00);
                total += 2.00;
            }
            if (rdoGreenLeft.isSelected()) {
                cart += String.format("%-22s $%5.2f%n",
                        "Green Peppers Left", 1.00);
                total += 1.00;
            }
            if (rdoGreenRight.isSelected()) {
                cart += String.format("%-22s $%5.2f%n",
                        "Green Peppers Right", 1.00);
                total += 1.00;
            }
            cart += "------------------------------\n";

            cart += String.format("%-22s $%5.2f%n",
                    "Grand Total", total);
            txtCart.setText(cart);
        });
        btnExit.addActionListener(e -> System.exit(0));
        frmPizzaBuilder.add(pnlChoices, BorderLayout.WEST);
        frmPizzaBuilder.add(pnlPizza, BorderLayout.CENTER);
        frmPizzaBuilder.add(pnlCart, BorderLayout.EAST);
        frmPizzaBuilder.setLocationRelativeTo(null);
        frmPizzaBuilder.setVisible(true);
    }
}