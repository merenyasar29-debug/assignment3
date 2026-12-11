import java.util.ArrayList;
import java.util.List;

public class CarModel {
    private ArrayList<Vehicle> cars = new ArrayList<>();
    private Collision collision;
    private List<PositionUpdater> positionUpdaters = new ArrayList<>();
    private VehicleFactory vehicleFactory;
    private static final int maxCars = 10;

    public CarModel(int maxX, int maxY, VehicleFactory vehicleFactory) {
        collision = new Collision(maxX, maxY);
        this.vehicleFactory = vehicleFactory;
    }

    public void addObserver(PositionUpdater observer){
        positionUpdaters.add(observer);
    }

    public void removeObserver(PositionUpdater observer) {
        positionUpdaters.remove(observer);
    }

    private void notifyObservers(Vehicle car, int x, int y) {
        for (PositionUpdater observer : positionUpdaters) {
            observer.updatePosition(car, x, y);
        }
    }

    public void timeStep() {
        for (Vehicle car : cars) {
            car.move();

            if (collision.checkCollision(car)){
                collision.handleCollision(car);
            }

            int x = (int) Math.round(car.getPositionX());
            int y = (int) Math.round(car.getPositionY());

            notifyObservers(car, x, y);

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

    public void addCar(Vehicle vehicle) {
        if (cars.size() < maxCars) {
            cars.add(vehicle);
            for (PositionUpdater observer : positionUpdaters) {
                observer.carAdded(vehicle);
            }
        }
    }

    public void addCar() {
        Vehicle vehicle = vehicleFactory.createVehicle();
        addCar(vehicle);
    }

    public void removeCar() {
        if (cars.size() >= 1) {
            Vehicle removedCar = cars.remove(cars.size() - 1);
            for (PositionUpdater observer : positionUpdaters) {
                observer.carRemoved(removedCar);
            }
        }
    }

}
