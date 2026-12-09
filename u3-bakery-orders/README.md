# U3: Bakery orders

An ordering system for a bakery, written in Java with a Swing window. The customer picks cakes and drinks from a menu, places orders and looks at earlier orders. It was a group assignment about inheritance, interfaces and polymorphism.

## What the assignment required

The menu had to show cakes with their fillings and price, and items sold by the piece. A cake has a size and at least two fillings, and its price is calculated from a base price, the fillings and the size. The fillings had to be an enum with a price for each. The user adds items to an order, places it, and can then select it in an order history to see what it contained. The items had to share an interface or an abstract class so they could be handled the same way, and the model and the view were not allowed to know about each other. For the higher grade a separate window was needed for making a custom cake that is then added to the menu.

## What was built

A window with a cake menu and a drinks menu, a current order with a running total, and an order history. The menu has three cakes and three sodas. Orders are saved in a list and can be opened again from the history. A "Make Cake" window lets the user build a cake from two fillings, a size and a cake type, and the new cake is added to the cake menu.

## How it works

The code is in `src`. In `data`, the abstract class `Item` implements the `ItemManager` interface, and `Cake` and `Drinks` extend it, with `Soda` as a kind of drink. `Filling`, `Size` and `CakeType` are enums, and `Order` and `OrderList` keep the orders. `controller` creates the menus and handles the buttons, and `view` holds the windows. The view gets its text from the controller and only uses the data enums in the cake window.

## Language and tools

Java with Swing, written in IntelliJ IDEA.
