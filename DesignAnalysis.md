# Task 2 - Dependency Analysis

## Necessary Dependencies

### CarController - Vehicle
CarController controls the movement of cars.
To do this, it needs access to the cars
through the Vehicle class.

### CarView - DrawPanel
CarView creates the application window,
buttons and general user interface.
DrawPanel draws the images of the cars
and updates their displayed positions.
CarView needs DrawPanel to display the cars.

### Saab95 and Volvo240 - Vehicle
Both classes inherit common attributes
from Vehicle, such as the number of doors,
color and engine power.
They also inherit common methods for
controlling the cars.

### Vehicle - Movable
Movable is an interface that defines
the movement methods that Vehicle
must implement.


## Unnecessary Dependencies

### CarController - Saab95
If we add new cars with turbo functionality,
we will have to modify CarController to
support their turbo features.
This increases coupling.

### TimerListener - Saab95 and Volvo240
TimerListener updates the position of each
car on the screen, but it depends on
specific car types.
If we add new cars, we have to change
the existing code or add more code.
This increases coupling.


## Strong Dependencies

### CarController - CarView
CarController has direct access to DrawPanel,
which is inside CarView.
Changes in CarView may affect CarController.
This creates tight coupling.


## Design Principle Violations

### Dependency Inversion Principle (DIP)
If turbo functionality is defined through
a separate interface, we do not need to
modify CarController when adding new
turbo-capable cars.


# Task 3 - Responsibilities

## Separation of Concerns (SoC)

### CarController and TimerListener
- Too many different responsibilities.
- Vehicle control, timer, collision detection
  and position updates.
- Separating these responsibilities makes
  the code cleaner and easier to maintain.

### CarView and DrawPanel
- CarView: window, buttons and user interface.
- DrawPanel: drawing cars on the screen.
- Different responsibilities, so keeping
  them separate is more appropriate.

### Vehicle, Saab95 and Volvo240
- Vehicle contains common car features.
- Saab95 and Volvo240 have different
  specific features.
- They should remain separate.


## Single Responsibility Principle (SRP)

### CarController and TimerListener
- Multiple reasons to change.
- Vehicle controls, collision rules,
  timer and display updates.
- Responsibilities should be separated.

### DrawPanel
- Loading and drawing car images.
- These responsibilities are related.
- They can remain in the same class.

### CarApplication
- Creating objects and starting the application.
- All responsibilities are related to
  application initialization.
- No separation is needed.

# Task 4 - New Design

## Design Improvements

### Turbo Interface
- Reduces dependency on the Saab95 class.
- Supports new cars with turbo functionality.
- Dependency Inversion Principle (DIP).
- Open/Closed Principle (OCP).

### Collision Class
- Separates collision detection and handling
  from TimerListener.
- Makes the code cleaner and easier to maintain.
- Single Responsibility Principle (SRP).
- Separation of Concerns (SoC).

### DrawPanel Improvements
- Uses Maps to store car images and positions.
- Uses a common updatePosition method.
- Reduces dependency on specific car types.
- Low Coupling and Open/Closed Principle.

### PositionUpdater Interface
- Reduces direct dependency on the GUI.
- Separates simulation logic from drawing.
- Dependency Inversion Principle (DIP).
- Low Coupling.