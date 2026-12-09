package view;

import controller.Controller;
import data.Filling;
import data.Size;
import data.CakeType;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Klassen CustomCakeFrame hanterar GUI för att skapa en anpassad tårta.
 */
public class CustomCakeFrame extends JFrame implements ActionListener {
    private MainFrame mainFrame;
    private JPanel mainPanel;
    private JComboBox<String> fillingsComboBox;
    private JComboBox<String> sizeComboBox;
    private JComboBox<String> CakeTypeComboBox;
    private JButton saveButton;
    private Controller controller;
    private String[] customCakeAttributes = new String[3];

    /**
     * Konstruktor som initierar CustomCakeFrame med en controller och huvudfönster.
     *
     * @param controller Controller för att hantera logik.
     * @param mainFrame Huvudfönstret för applikationen.
     */
    public CustomCakeFrame(Controller controller, MainFrame mainFrame) {
        mainPanel = new JPanel(new GridLayout(5, 2));
        this.mainFrame = mainFrame;
        setSize(600, 400);
        this.setContentPane(mainPanel);
        this.controller = controller;
        setupPanel();
        this.setTitle("Skapa din egen tårta!");
        this.setVisible(true);
        this.setResizable(true);
    }

    /**
     * Metod för att ställa in panelen med komponenter.
     */
    public void setupPanel() {
        String[] fillings = Filling.getFillingsName();
        fillingsComboBox = new JComboBox<>(fillings);
        mainPanel.add(fillingsComboBox);

        String[] sizes = Size.getSizeName();
        sizeComboBox = new JComboBox<>(sizes);
        mainPanel.add(sizeComboBox);

        String[] cakeTypes = CakeType.getCakeTypeNames();
        CakeTypeComboBox = new JComboBox<>(cakeTypes);
        mainPanel.add(CakeTypeComboBox);

        saveButton = new JButton("Spara tårta");
        saveButton.addActionListener(this);
        mainPanel.add(saveButton);
    }

    /**
     * Hämtar det valda indexet för fyllningskomboboxen.
     *
     * @return Det valda indexet.
     */
    public int getSelectedIndex() {
        return fillingsComboBox.getSelectedIndex();
    }

    /**
     * Sätter det valda indexet för fyllningskomboboxen.
     *
     * @param index Det index som ska väljas.
     */
    public void setSelectedIndex(int index) {
        fillingsComboBox.setSelectedIndex(index);
    }

    /**
     * Sätter det valda indexet för storlekskomboboxen.
     *
     * @param index Det index som ska väljas.
     */
    public void setSelectedSizeIndex(int index) {
        sizeComboBox.setSelectedIndex(index);
    }

    /**
     * Hanterar knapptryckningar för att spara tårtan.
     *
     * @param e ActionEvent som aktiveras vid knapptryckning.
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == saveButton) {
            customCakeAttributes[0] = (String) CakeTypeComboBox.getSelectedItem();
            int selectedCakeTypeIndex = CakeTypeComboBox.getSelectedIndex();
            customCakeAttributes[1] = (String) fillingsComboBox.getSelectedItem();
            int selectedFillingIndex = fillingsComboBox.getSelectedIndex();
            customCakeAttributes[2] = (String) sizeComboBox.getSelectedItem();
            int selectedSizeIndex = sizeComboBox.getSelectedIndex();
            controller.handleCustomCakeType(customCakeAttributes, selectedFillingIndex, selectedSizeIndex, selectedCakeTypeIndex);
        }
    }
}