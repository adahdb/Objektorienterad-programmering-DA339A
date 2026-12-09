# U1: Guest list

A menu-driven console program in Java that keeps a guest list for an event. It was the first assignment in the course and covers variables, selection, loops, methods and arrays.

## What the assignment required

The guest list is a two-dimensional `String` array with a name and an age for each guest, where an empty slot means a free place. From a menu the user can print the list, show statistics, add a guest, change a guest's name or age, move a guest to another place and remove a guest. Wrong input such as a menu choice that does not exist, a full list or an empty place has to give an error message instead of crashing. The methods in the course's code skeleton had to be kept, and neither try-catch nor `ArrayList` was allowed.

## What was built

All the menu choices, with the methods from the skeleton filled in. Separate helper methods read and check the input, so a place outside the list is asked for again and an empty place gives an error message. The statistics show the number of guests, adults and children, and the name and age of the oldest and youngest guest.

## How it works

Everything is in `DA339A_U1.java`. `main` runs the menu loop and passes the input to one method per menu choice.

## Language and tools

Java with `Scanner` for console input.
