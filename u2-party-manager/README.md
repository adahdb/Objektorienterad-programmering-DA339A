# U2: Party manager

A guest list for a party with a Swing window, written in Java and split into model, view and controller.

## What the assignment required

The window was handed out by the course and was not to be changed. The task was to write the classes behind it, following the comments in the code skeleton. A `Guest` has a first and last name, an age and an `Address` object with street, postcode, city and a country from an enum, so a guest is built from other objects. `GuestManager` keeps the guests in an array of `Guest` objects that is filled from the start with no gaps, and the controller connects the model to the window.

In the window the user can add, change and delete guests and see statistics on adults, children and the oldest and youngest guest. When the array is full it has to grow by ten places, and deleting a guest moves the ones after it one step forward. Both had to be done with plain loops, without `Arrays` or `ArrayList`. Bad input must not crash the program, and missing values get default values instead. The hand-in also included a UML class diagram and a written report, which are not part of this repository.

## What was built

The model classes `Address`, `Guest` and `GuestManager`, and the controller. The program asks for the size of the list at start. Selecting a guest in the list fills in the fields so the guest can be changed or deleted, and the list and the total are updated after every action. Empty fields become "Empty", a missing country becomes the enum's default value and an invalid age becomes 0. The statistics are calculated from the array each time they are asked for.

## How it works

The code is in `src`. `partyModel` holds the data and the array handling, `partyView` is the window from the course, and `partyController` creates the window and the guest manager. A button press in the window calls the controller, which reads the fields, updates the model and sends the new list back to the window as text.

## Language and tools

Java with Swing, written in IntelliJ IDEA.
