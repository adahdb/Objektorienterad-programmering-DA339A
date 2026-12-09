# U2: Party manager

A guest list for a party with a Swing window, written in Java and split into model, view and controller.

## What the assignment required

The window was handed out by the course and was not to be changed. The task was to write the classes behind it. A guest has a name, an age and an address with a country, and the guests are kept in an array of `Guest` objects. The user can add, change and delete guests in the window and see statistics on adults, children and the oldest and youngest guest. When the array is full it has to grow by ten places, and deleting a guest moves the ones after it one step forward, both done with plain loops. Bad input must not crash the program.

## What was built

The model classes `Address`, `Guest` and `GuestManager`, and the controller that connects them to the window. The program asks for the size of the list at start. Selecting a guest in the list fills in the fields so the guest can be changed or deleted, and the list and the total are updated after every action. Empty fields and invalid ages get default values.

## How it works

The code is in `src`. `partyModel` holds the data and the array handling, `partyView` is the window from the course, and `partyController` creates the window and the guest manager. A button press in the window calls the controller, which updates the model and sends the new list back to the window.

## Language and tools

Java with Swing, written in IntelliJ IDEA.
