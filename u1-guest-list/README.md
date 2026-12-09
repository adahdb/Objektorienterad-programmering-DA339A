# U1: Guest list

A menu-driven console program in Java that keeps a guest list for an event. It was the first assignment in the course and covers variables, selection, loops, methods and arrays.

## What the assignment required

The guest list is a two-dimensional `String` array where each row holds a name and an age, and an empty row means a free place. The code had to use the array's `length` everywhere, so the size of the list can be changed in one place. From a menu the user can print the guests, show statistics, add a guest to a free place, change a guest's name or age, move a guest to another place and remove a guest. The statistics are the total number of guests, the number of adults and children, where 13 or younger counts as a child, and the oldest and youngest guest with name and age.

Wrong input had to give an error message instead of crashing, for example a menu choice that does not exist, letters where a number is expected, adding to a full list, or changing or removing at an empty place. All of this had to be done without try-catch and without `Arrays` or `ArrayList`, using the methods in the course's code skeleton. The hand-in also included a UML activity diagram and a written report, which are not part of this repository.

## What was built

All the menu choices, with the methods from the skeleton filled in. Reading and checking the input is done in separate helper methods that return the checked value, so the methods for each menu choice only work with valid data. Numbers are read with `hasNextInt()` before `nextInt()`, which is how letters are caught without exceptions. A place outside the list is asked for again, and an empty place gives an error message. The statistics show the number of guests, adults and children, and the name and age of the oldest and youngest guest.

## How it works

Everything is in `DA339A_U1.java`. `main` runs the menu loop and passes the input to one method per menu choice.

## Language and tools

Java with `Scanner` for console input.
