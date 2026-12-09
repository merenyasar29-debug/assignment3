import java.awt.*;

public abstract class Vehicle implements Movable {

    public int nrDoors; // Number of doors on the car
    public double enginePower; // Engine power of the car
    public double currentSpeed; // The current speed of the car
    public Color color; // Color of the car
    public String modelName;

    double x;
    double y;
    String direction = "UP";


    Vehicle(int nrDoors, double enginePower,Color color, String modelName){
        this.nrDoors = nrDoors;
        this.enginePower = enginePower;
        this.currentSpeed = currentSpeed;
        this.color = color;
        this.modelName = modelName;
    }

    public int getNrDoors() {
        return nrDoors;
    }
    public double getEnginePower() {
        return enginePower;
    }

    public double getCurrentSpeed() {
        return currentSpeed;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color clr) {
        color = clr;
    }

    public void startEngine() {
        currentSpeed = 0.1;
    }

    public void stopEngine() {
        currentSpeed = 0;
    }

    public void incrementSpeed(double amount) {
        currentSpeed = getCurrentSpeed() + speedFactor() * amount;
    }

    public void decrementSpeed(double amount) {
        currentSpeed = getCurrentSpeed() - speedFactor() * amount;
        if (currentSpeed < 0) {
            currentSpeed = 0;
        }
    }

    public void gas(double amount) {
        incrementSpeed(amount);
    }

    public void brake(double amount) {
        decrementSpeed(amount);
    }

    public double getPositionX() {
        return x;
    }
    public double getPositionY() {
        return y;
    }
    public double setPositionX(double x) {
        this.x = x;
        return x;
    }
    public double setPositionY(double y) {
        this.y = y;
        return y;
    }

    @Override
    public void move() {
        if (direction.equals("UP")) {
            y-= currentSpeed;
        }
        else if (direction.equals("DOWN")) {
            y+= currentSpeed;
        }
        else if (direction.equals("LEFT")) {
            x-= currentSpeed;
        }
        else if (direction.equals("RIGHT")) {
            x+= currentSpeed;
        }
    }

    @Override
    public void turnLeft() {
        if(direction.equals("UP")) {
            direction = "LEFT";
        }
        else if (direction.equals("LEFT")) {
            direction = "DOWN";
        }
        else if (direction.equals("DOWN")) {
            direction = "RIGHT";
        }
        else if (direction.equals("RIGHT")) {
            direction = "UP";
        }
    }

    @Override
    public void turnRight() {
        if(direction.equals("UP")) {
            direction = "RIGHT";
        }
        else if (direction.equals("RIGHT")) {
            direction = "DOWN";
        }
        else if (direction.equals("DOWN")) {
            direction = "LEFT";
        }
        else if (direction.equals("LEFT")) {
            direction = "UP";
        }
    }


    public abstract double speedFactor();


}
