import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CarController {
    private CarModel model;


    private final int delay = 50;

    private Timer timer = new Timer(delay, new TimerListener());

    // The frame that represents this instance View of the MVC pattern

    public void startTimer() {
        this.timer.start();
    }

    public CarController(CarModel model) {
        this.model = model;
    }

    /* Each step, the TimerListener moves all cars in the list and tells the
     * view to update its images. TODO Change this method to your needs.
     */
    private class TimerListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {

            model.timeStep();

        }
    }

    void gas(int amount) {
        model.gas(amount);

    }
    void brake(int amount) {
        model.brake(amount);
    }

    void startEngine() {
        model.startEngine();
    }

    void stopEngine() {
        model.stopEngine();
    }

    void turnLeft() {
        model.turnLeft();
    }
    void turnRight() {
        model.turnRight();
    }
    void setTurboOn() {
        model.setTurboOn();
    }

    void setTurboOff() {
        model.setTurboOff();
    }

    void removeCar() {
        model.removeCar();
    }

    void addCar() {
        model.addCar();
    }
}
