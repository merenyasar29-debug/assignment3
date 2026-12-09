import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

/*
 * This class represents the Controller part in the MVC pattern.
 * Its responsibilities are to listen to the View and responds in a appropriate manner by
 * modifying the model state and the updating the view.
 */

public class CarController {
    private final Collision collision = new Collision(700,500);

    private PositionUpdater positionUpdater;

    public void setPositionUpdater(PositionUpdater positionUpdater) {
        this.positionUpdater = positionUpdater;
    }

    private final int delay = 50;

    private Timer timer = new Timer(delay, new TimerListener());

    // The frame that represents this instance View of the MVC pattern
    CarView frame;
    // TODO A list of cars, modify if needed
    ArrayList<Vehicle> cars = new ArrayList<>();

    public void startTimer() {
        this.timer.start();
    }

    /* Each step, the TimerListener moves all cars in the list and tells the
     * view to update its images. TODO Change this method to your needs.
     */
    private class TimerListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {

            for (Vehicle car : cars) {
                car.move();

                if (collision.checkCollision(car)){
                    collision.handleCollision(car);
                }

                int x = (int) Math.round(car.getPositionX());
                int y = (int) Math.round(car.getPositionY());

                positionUpdater.updatePosition(car, x, y);

            }

        }
    }

    void gas(int amount) {
        double gas = ((double) amount) / 100;
        for (Vehicle car : cars) {
            car.gas(gas);
        }

    }
    void brake(int amount) {
        double gas = ((double) amount) / 100;
        for (Vehicle car : cars) {
            car.brake(gas);
        }
    }

    void startEngine() {
        for (Vehicle car : cars) {
            car.startEngine();
        }
    }

    void stopEngine() {
        for (Vehicle car : cars) {
            car.stopEngine();
        }
    }

    void turnLeft() {
        for (Vehicle car : cars) {
            car.turnLeft();
        }
    }
    void turnRight() {
        for (Vehicle car : cars) {
            car.turnRight();
        }
    }
    void setTurboOn() {
        for (Vehicle car : cars) {
            if (car instanceof Turbo) {
                ((Turbo) car).setTurboOn();
            }
        }
    }

    void setTurboOff() {
        for (Vehicle car : cars) {
            if (car instanceof Turbo) {
                ((Turbo) car).setTurboOff();
            }
        }
    }







}
