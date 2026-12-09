package controller;

import data.*;
import view.CustomCakeFrame;
import view.MainFrame;
import view.ButtonType;

import java.util.ArrayList;
import java.util.Arrays;

/**
 * Klassen Controller hanterar logiken för applikationen och interaktionen mellan boundry och entity.
 */
public class Controller {
    private MainFrame mainFrame;
    private CustomCakeFrame newCakeType;
    private ButtonType currentLeftMenu = ButtonType.NoChoice;
    private double totalOrderCost;
    private ArrayList<String> combinedOrderArray = new ArrayList<>();
    private ArrayList<Soda> perItemOptionArray = new ArrayList<>();
    private ArrayList<Cake> cakeOptionArray = new ArrayList<>();
    private ArrayList<Cake> customCakeObject = new ArrayList<>();
    private ArrayList<Cake> selectedCakes = new ArrayList<>();
    private ArrayList<Soda> selectedSodas = new ArrayList<>();
    private ArrayList<Order> orders;
    private OrderList orderList;

    /**
     * Konstruktor som initierar Controller och laddar default alternativ.
     */
    public Controller() {
        this.orderList = new OrderList();
        mainFrame = new MainFrame(1400, 500, this);
        loadBaseOptions();
        mainFrame.enableAllButtons();
        mainFrame.disableAddMenuButton();
        mainFrame.disableViewSelectedOrderButton();
        mainFrame.disableOrderButton();
    }

    /**
     * Laddar default alternativ.
     */
    private void loadBaseOptions() {
        perItemOptionArray.add(new Soda("Coca Cola", 20, 330));
        perItemOptionArray.add(new Soda("Fanta", 20, 330));
        perItemOptionArray.add(new Soda("Sprite", 20, 330));

        cakeOptionArray.add(new Cake(Size.Small, CakeType.WEDDINGCAKE, Filling.Vanilla, Filling.Caramel));
        cakeOptionArray.add(new Cake(Size.Medium, CakeType.BIRTHDAYCAKE, Filling.Choclate, Filling.Strawberry));
        cakeOptionArray.add(new Cake(Size.Large, CakeType.REGULARCAKE, Filling.Lemon, Filling.Strawberry));
    }

    /**
     * Hanterar knapptryckningar från GUI.
     *
     * @param button Typen av knapp som trycktes.
     */
    public void buttonPressed(ButtonType button) {
        switch (button) {
            case Add:
                addItemToOrder(mainFrame.getSelectionLeftPanel());
                break;
            case Cake:
                setToCakeMenu();
                break;
            case PerUnitItem:
                setToPerUnitItemMenu();
                break;
            case MakeCake:
                addNewCake();
                break;
            case OrderHistory:
                setToOrderHistoryMenu();
                break;
            case Order:
                placeOrder();
                break;
            case ViewOrder:
                viewSelectedOrder(mainFrame.getSelectionLeftPanel());
                break;
        }
        disableOrderButtonIfEmpty();
    }

    /**
     * Lägger till en vald vara till aktuell beställning.
     *
     * @param selectionIndex Index för den valda varan.
     */
    public void addItemToOrder(int selectionIndex) {
        if (selectionIndex != -1) {
            switch (currentLeftMenu) {
                case Cake:
                    //Hämta tårtan vi valt från cakeOptionArray och lägg till i selectedCakes
                    selectedCakes.add(cakeOptionArray.get(selectionIndex));
                    //Hämta samma tårta och lägg till i combinedOrderArray också
                    combinedOrderArray.add(cakeOptionArray.get(selectionIndex).toString());
                    //Hämta samma tårta, hämta priset för den och lägg till i totalOrderCost
                    totalOrderCost += cakeOptionArray.get(selectionIndex).calculateTotalCost();
                    break;
                case PerUnitItem:
                    //Hämta drycken vi valt från perItemOptionArray och lägg till i selectedSodas
                    selectedSodas.add(perItemOptionArray.get(selectionIndex));
                    //Hämta samma dryck och lägg till i combinedOrderArray också
                    combinedOrderArray.add(perItemOptionArray.get(selectionIndex).toString());
                    //Hämta samma dryck, hämta priset för den och addera sedan priset i totalOrderCost
                    totalOrderCost += perItemOptionArray.get(selectionIndex).getPrice();
                    break;
            }
            mainFrame.populateRightPanel(combinedOrderArray.toArray(new String[0]));
            updateCostLabel(totalOrderCost);
        }
    }

    /**
     * Visar detaljer för en vald beställning.
     *
     * @param selectionIndex Index för den valda beställningen.
     */
    public void viewSelectedOrder(int selectionIndex) {
        orders = orderList.getOrders();
        if ((selectionIndex != -1) && currentLeftMenu == ButtonType.OrderHistory) {
            if (selectionIndex < orders.size()) {
                Order selectedOrder = orders.get(selectionIndex);
                String[] informationArray = selectedOrder.getOrderDetails();
                mainFrame.populateRightPanel(informationArray);
                double costCurrentOrder = selectedOrder.getTotalPrice();
                mainFrame.setTextCostLabelRightPanel("Total cost of order: " + String.format("%.2f", costCurrentOrder));
            }
        }
        combinedOrderArray.clear();
        totalOrderCost = 0;
    }

    /**
     * Sätter menyn till tårta-meny.
     */
    public void setToCakeMenu() {
        currentLeftMenu = ButtonType.Cake;
        String[] cakeMenuString = convertToStringArray(new ArrayList<>(cakeOptionArray));
        mainFrame.populateLeftPanel(cakeMenuString);
        mainFrame.populateRightPanel(combinedOrderArray.toArray(new String[0]));
        mainFrame.setTextCostLabelRightPanel("Total cost of order: " + totalOrderCost);
        mainFrame.enableAllButtons();
        mainFrame.disableCakeMenuButton();
        mainFrame.disableViewSelectedOrderButton();
        mainFrame.disableViewSelectedOrderButton();

    }

    /**
     * Sätter menyn till stycksaks-alternativ.
     */
    public void setToPerUnitItemMenu() {
        currentLeftMenu = ButtonType.PerUnitItem;
        String[] perUnitIteString = convertToStringArray(new ArrayList<>(perItemOptionArray));
        mainFrame.populateLeftPanel(perUnitIteString);
        mainFrame.populateRightPanel(combinedOrderArray.toArray(new String[0]));
        mainFrame.setTextCostLabelRightPanel("Total cost of order: " + totalOrderCost);
        mainFrame.enableAllButtons();
        mainFrame.disablePerUnitItemMenuButton();
        mainFrame.disableViewSelectedOrderButton();
        mainFrame.disableViewSelectedOrderButton();
    }

    /**
     * Sätter menyn till orderhistorik.
     */
    public void setToOrderHistoryMenu() {
        currentLeftMenu = ButtonType.OrderHistory;
        mainFrame.clearRightPanel();
        mainFrame.populateLeftPanel(orderList.getOrderDetails());
        mainFrame.clearRightPanel();
        mainFrame.enableAllButtons();
        mainFrame.disableAddMenuButton();
        mainFrame.disableOrderButton();
    }

    /**
     * Lägger till en ny tårta.
     */
    public void addNewCake() {
        newCakeType = new CustomCakeFrame(this, this.mainFrame);
        mainFrame.enableAllButtons();
        mainFrame.disableViewSelectedOrderButton();
        //mainFrame.disableCreateNewCakeTypeButton();
    }

    /**
     * Hanterar anpassade tårtattribut.
     *
     * @param customCakeAttributes Attribut för den anpassade tårtan.
     * @param selectedFirstFillingIndex Index för den valda fyllningen.
     * @param selectedSizeIndex Index för den valda storleken.
     * @param selectedCakeTypeIndex Index för den valda tårttypen.
     */
    public void handleCustomCakeType(String[] customCakeAttributes, int selectedFirstFillingIndex, int selectedSizeIndex, int selectedCakeTypeIndex) {
        Cake tempCake = new Cake();
        //Konvertera customCakeAttributes till en ArrayList och lägg till i combinedOrderArray
        combinedOrderArray.addAll(Arrays.asList(customCakeAttributes));

        combinedOrderArray.add("BasePrice: " + tempCake.getBasePrice());
        totalOrderCost += Filling.getPriceForCalculations(selectedFirstFillingIndex);
        totalOrderCost += Size.getPriceForCalculation(selectedSizeIndex);
        totalOrderCost += tempCake.getBasePrice();
        createCustomCakeObject(selectedFirstFillingIndex, selectedSizeIndex, selectedCakeTypeIndex);
        mainFrame.populateRightPanel(combinedOrderArray.toArray(new String[0]));
        updateCostLabel(totalOrderCost);
    }

    /**
     * Skapar ett anpassat tårtobjekt av det som angavs.
     *

     * @param selectedFirstFillingIndex Index för den valda fyllningen.
     * @param selectedSizeIndex Index för den valda storleken.
     * @param selectedCakeTypeIndex Index för den valda tårttypen.
     */
    public void createCustomCakeObject(int selectedFirstFillingIndex, int selectedSizeIndex, int selectedCakeTypeIndex) {
        Size size = Size.values()[selectedSizeIndex];
        CakeType cakeType = CakeType.values()[selectedCakeTypeIndex];
        Filling filling = Filling.values()[selectedFirstFillingIndex];
        customCakeObject.add(new Cake(size, cakeType, filling));

        mainFrame.enableOrderButton();
        mainFrame.enableCreateNewCakeTypeButton();
    }

    /**
     * Lägger en beställning.
     */
    public void placeOrder() {
        Order newOrder = new Order(orderList.getOrderCount() + 1, selectedCakes, customCakeObject, selectedSodas, totalOrderCost);
        orderList.addOrder(newOrder);

        totalOrderCost = 0;
        combinedOrderArray.clear();
        selectedCakes.clear();
        selectedSodas.clear();
        customCakeObject.clear();
        mainFrame.clearRightPanel();
        mainFrame.setTextCostLabelRightPanel("Total Cost: 0");
        mainFrame.enableAllButtons();
        mainFrame.disableAddMenuButton();
        mainFrame.disableViewSelectedOrderButton();
    }

    /**
     * Uppdaterar kostnads-labeln.
     *
     * @param totalOrderCost Den totala kostnaden för beställningen.
     */
    public void updateCostLabel(double totalOrderCost) {
        mainFrame.setTextCostLabelRightPanel("Total cost of order: " + totalOrderCost);
    }

    /**
     * Konverterar en lista av objekt till en array av strängar.
     *
     * @param list Listan som ska konverteras.
     * @return En array av strängar.
     */
    public String[] convertToStringArray(ArrayList<Item> list) {
        String[] array = new String[list.size()];
        for (int i = 0; i < list.size(); i++) {
            array[i] = list.get(i).toString();
        }
        return array;
    }

    public void disableOrderButtonIfEmpty() {
        if (combinedOrderArray.isEmpty()) {
            mainFrame.disableOrderButton();
        } else {
            mainFrame.enableOrderButton();
        }
    }
}