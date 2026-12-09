public class Collision {
    public int maxX = 700;
    public int maxY = 500;

    public Collision(int maxX, int maxY) {
        this.maxX = maxX;
        this.maxY = maxY;
    }

    public boolean checkCollision(Vehicle car) {
        double x = car.getPositionX();
        double y = car.getPositionY();
        return x < 0 || y < 0 || x > maxX || y > maxY;
    }

    public void handleCollision(Vehicle car) {
        double x = car.getPositionX();
        double y = car.getPositionY();

        if (x<0){
            car.setPositionX(0);
        }
        if (y<0){
            car.setPositionY(0);
        }
        if (x > maxX){
            car.setPositionX(maxX);
        }
        if (y > maxY){
            car.setPositionY(maxY);
        }
        car.stopEngine();
        car.turnRight();
        car.turnRight();
        car.startEngine();

    }
}
