# U3: Bakery orders

An ordering system for a bakery, written in Java with a Swing window. The customer picks cakes and drinks from a menu, places orders and looks at earlier orders. It was a group assignment about inheritance, interfaces and polymorphism.

## What the assignment required

The menu had to show cakes with their fillings and price, and items sold by the piece. A cake has a size given in slices and at least two fillings. Its price is not stored but calculated when needed, from a base price, the fillings and the size. The fillings had to be an enum where each value has its own price, with at least five fillings at three different prices.

The user adds items to an order one at a time, places it, and can then select it in an order history to see its items and total. The orderable items had to share an interface or an abstract class, so that cakes and other items could be handled the same way through polymorphism. The code had to follow MVC strictly, where the model and the view are not allowed to import each other, with private fields and Javadoc on the controller and model classes. For the higher grade, a separate window was needed where the user puts together a new cake that is then added to the menu. The hand-in also included a class diagram, a sequence diagram and a written report, which are not part of this repository.

## What was built

A window with a cake menu and a drinks menu, a current order with a running total, and an order history. The menu starts with three cakes and three sodas. Orders are saved in a list in the controller and can be opened again from the history. A "Make Cake" window lets the user build a cake from two fillings, a size and a cake type, and the new cake is added to the cake menu.

## How it works

The code is in `src`. In `data`, the abstract class `Item` implements the `ItemManager` interface, and `Cake` and `Drinks` extend it, with `Soda` as a kind of drink. `Filling`, `Size` and `CakeType` are enums with their own prices or names, and `Order` and `OrderList` keep the orders. `controller` creates the menus and handles the buttons, and `view` holds the windows. The view gets its text from the controller and only uses the data enums in the cake window.

## Language and tools

Java with Swing, written in IntelliJ IDEA.
